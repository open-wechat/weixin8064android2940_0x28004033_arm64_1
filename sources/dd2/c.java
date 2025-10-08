package dd2;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;
import gl.f4;
import ht4.e0;
import ht4.i0;
import java.util.Map;
import java.util.Set;
import md2.j4;
import md2.k4;
import nt0.w1;

/* loaded from: classes3.dex */
public final class c extends y52.b {

    /* renamed from: e, reason: collision with root package name */
    public final i0 f210243e;

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f210244f;

    /* renamed from: g, reason: collision with root package name */
    public final u2 f210245g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(i0 db6) {
        super(db6, z52.b.f441970v, "FinderLiveChargeInfo", f4.f249375m);
        kotlin.jvm.internal.o.g(db6, "db");
        e0 e0Var = z52.b.f441970v;
        this.f210243e = db6;
        this.f210245g = new u2(j4.f304079a.E() ? 5 : 600);
    }

    @Override // y52.b
    public void G0() {
        boolean zIsEmpty = this.f210245g.p().isEmpty();
        if (zIsEmpty) {
            Cursor cursorA = this.f210243e.a("SELECT * FROM FinderLiveChargeInfo", null, 2);
            while (cursorA.moveToNext()) {
                z52.b bVar = new z52.b();
                bVar.convertFrom(cursorA);
                long j16 = bVar.field_liveId;
                b bVar2 = new b(j16, bVar.field_freeTimeForLive, bVar.field_freeTimeForReplay, bVar.field_payForLive, bVar.field_invalid);
                this.f210245g.put(Long.valueOf(j16), bVar2);
                k4.f304092a.M2("FinderLiveChargeInfoStorage", "initChargeInfo " + bVar2);
            }
            cursorA.close();
        }
        this.f210244f = true;
        m2.j("FinderLiveChargeInfoStorage", "initChargeInfo: " + w1.s() + ", isEmpty:" + zIsEmpty + ", cache size:" + this.f210245g.size(), null);
    }

    @Override // y52.b
    public boolean O0(long j16) {
        if (!this.f210244f) {
            G0();
        }
        b bVar = (b) this.f210245g.get(Long.valueOf(j16));
        return bVar != null && bVar.f210242e == 1;
    }

    @Override // y52.b
    public void R0() {
        u2 u2Var = this.f210245g;
        Set<Map.Entry> setP = u2Var.p();
        kotlin.jvm.internal.o.f(setP, "entrySet(...)");
        for (Map.Entry entry : setP) {
            Object key = entry.getKey();
            kotlin.jvm.internal.o.f(key, "<get-key>(...)");
            long jLongValue = ((Number) key).longValue();
            Object value = entry.getValue();
            kotlin.jvm.internal.o.f(value, "<get-value>(...)");
            d1(jLongValue, (b) value);
        }
        m2.j("FinderLiveChargeInfoStorage", "saveChargeInfo finish size:" + u2Var.size() + '!', null);
    }

    @Override // y52.b
    public void S0(long j16) {
        if (!this.f210244f) {
            G0();
        }
        b bVar = (b) this.f210245g.get(Long.valueOf(j16));
        if (bVar == null) {
        } else if (bVar.f210241d != 1) {
            bVar.f210242e = 1;
        }
        Object obj = this.f210245g.get(Long.valueOf(j16));
        kotlin.jvm.internal.o.f(obj, "get(...)");
        d1(j16, (b) obj);
        m2.j("FinderLiveChargeInfoStorage", "setInvalid liveId:" + j16 + ",cache size:" + this.f210245g.size(), null);
    }

    public final void d1(long j16, b bVar) {
        z52.b bVar2;
        boolean z16;
        boolean z17;
        String strConcat = "SELECT * FROM FinderLiveChargeInfo where FinderLiveChargeInfo.liveId=".concat(ah0.v.t(j16));
        i0 i0Var = this.f210243e;
        Cursor cursorA = i0Var.a(strConcat, null, 2);
        boolean zReplace = true;
        if (cursorA.moveToNext()) {
            bVar2 = new z52.b();
            bVar2.convertFrom(cursorA);
            int i16 = bVar2.field_freeTimeForLive;
            int i17 = bVar.f210239b;
            z17 = (i16 == i17 && bVar2.field_freeTimeForReplay == bVar.f210240c && bVar2.field_payForLive == bVar.f210241d && bVar2.field_invalid == bVar.f210242e) ? false : true;
            bVar2.field_freeTimeForLive = i17;
            bVar2.field_freeTimeForReplay = bVar.f210240c;
            bVar2.field_payForLive = bVar.f210241d;
            bVar2.field_invalid = bVar.f210242e;
            z16 = false;
        } else {
            z52.b bVar3 = new z52.b();
            bVar3.field_liveId = j16;
            bVar3.field_freeTimeForLive = bVar.f210239b;
            bVar3.field_freeTimeForReplay = bVar.f210240c;
            bVar3.field_payForLive = bVar.f210241d;
            bVar3.field_invalid = bVar.f210242e;
            m2.j("FinderLiveChargeInfoStorage", "create new charge info:" + bVar3, null);
            bVar2 = bVar3;
            z16 = true;
            z17 = false;
        }
        cursorA.close();
        if (z17) {
            zReplace = replace(bVar2);
        } else if (!z16 || i0Var.c("FinderLiveChargeInfo", "liveId", bVar2.convertTo()) <= 0) {
            zReplace = false;
        }
        m2.j("FinderLiveChargeInfoStorage", "saveCache " + bVar2.field_liveId + ",liveTime:" + bVar2.field_freeTimeForLive + ",replay:" + bVar2.field_freeTimeForReplay + ",payForLive:" + bVar2.field_payForLive + ",invalid:" + bVar2.field_invalid + ", needReplace:" + z17 + ",needInsert:" + z16 + ",result:" + zReplace, null);
    }

    @Override // y52.b
    public boolean x0(long j16) {
        if (!this.f210244f) {
            G0();
        }
        b bVar = (b) this.f210245g.get(Long.valueOf(j16));
        return bVar != null && bVar.f210241d == 1;
    }
}
