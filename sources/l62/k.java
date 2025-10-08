package l62;

import bv4.n0;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import di5.r;
import md2.k4;
import oh5.n;
import wq4.dy3;
import wq4.u52;

/* loaded from: classes3.dex */
public final class k implements e {

    /* renamed from: a */
    public final long f296152a;

    /* renamed from: b */
    public final int f296153b;

    /* renamed from: c */
    public final int f296154c;

    /* renamed from: d */
    public d f296155d;

    /* renamed from: e */
    public e4 f296156e;

    /* renamed from: f */
    public u52 f296157f;

    /* renamed from: g */
    public dy3 f296158g;

    /* renamed from: h */
    public int f296159h;

    /* renamed from: i */
    public boolean f296160i;

    /* renamed from: j */
    public final oh5.g f296161j;

    /* renamed from: k */
    public final oh5.g f296162k;

    public k(int i16, long j16, int i17, int i18, int i19, kotlin.jvm.internal.i iVar) {
        i17 = (i19 & 4) != 0 ? 5 : i17;
        i18 = (i19 & 8) != 0 ? 30 : i18;
        this.f296152a = j16;
        this.f296153b = i17;
        this.f296154c = i18;
        this.f296161j = oh5.h.a(new j(this));
        this.f296162k = oh5.h.a(new h(this));
    }

    public final void b(u52 u52Var) {
        String str;
        if (u52Var == null) {
            str = "FinderLiveUrlOption:NULL!";
        } else {
            str = "FinderLiveUrlOption:[" + u52Var.getInteger(1) + ',' + u52Var.getInteger(3) + ']';
        }
        m2.j("LiveFreeTimeManager", String.valueOf(str), null);
        this.f296157f = u52Var;
    }

    public void c(u52 u52Var) {
        d dVar;
        this.f296158g = (dy3) ((r) ((n) this.f296161j).getValue()).E("startTask", 1, Long.valueOf(this.f296152a), u52Var);
        b(u52Var);
        dy3 dy3Var = this.f296158g;
        int integer = dy3Var != null ? dy3Var.getInteger(2) : 0;
        dy3 dy3Var2 = this.f296158g;
        this.f296159h = integer - (dy3Var2 != null ? dy3Var2.getInteger(1) : 0);
        dy3 dy3Var3 = this.f296158g;
        if (dy3Var3 != null && (dVar = this.f296155d) != null) {
            dVar.a(dy3Var3);
        }
        e4 e4Var = this.f296156e;
        if (e4Var != null) {
            e4Var.d();
        }
        e4 e4Var2 = new e4("LiveFreeTimeManager" + hashCode(), (d4) ((n) this.f296162k).getValue(), true);
        this.f296156e = e4Var2;
        e4Var2.setLogging(false);
        e4 e4Var3 = this.f296156e;
        if (e4Var3 != null) {
            e4Var3.c(1000L, 1000L);
        }
        this.f296160i = true;
    }

    public void d(long j16, boolean z16, boolean z17) {
        e4 e4Var = this.f296156e;
        if (e4Var != null) {
            e4Var.d();
        }
        this.f296160i = false;
        StringBuilder sb6 = new StringBuilder("stopTask remote liveId:");
        sb6.append(j16);
        sb6.append(",local liveId:");
        long j17 = this.f296152a;
        sb6.append(j17);
        sb6.append(", updateInfo:");
        sb6.append(z16);
        sb6.append(", taskOver:");
        sb6.append(z17);
        m2.j("LiveFreeTimeManager", sb6.toString(), null);
        if (z16 && j16 == j17) {
            f(z17);
        }
    }

    public boolean e() {
        e4 e4Var = this.f296156e;
        return (e4Var == null || e4Var.e()) ? false : true;
    }

    public final void f(boolean z16) {
        if (z16) {
            return;
        }
        y52.b bVarVc = ((v4) n0.c(v4.class)).Vc();
        long j16 = this.f296152a;
        int i16 = this.f296159h;
        dd2.c cVar = (dd2.c) bVarVc;
        if (!cVar.f210244f) {
            cVar.G0();
        }
        dd2.b bVar = (dd2.b) cVar.f210245g.get(Long.valueOf(j16));
        if (bVar != null) {
            bVar.f210239b = i16;
        }
        k4.f304092a.M2("FinderLiveChargeInfoStorage", "updateLiveChargeInfo " + cVar.f210245g.get(Long.valueOf(j16)));
    }
}
