package dd2;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;
import gl.n4;
import ht4.e0;
import ht4.i0;
import java.util.Map;
import java.util.Set;
import md2.j4;
import md2.k4;

/* loaded from: classes3.dex */
public final class w extends y52.i {

    /* renamed from: e, reason: collision with root package name */
    public final i0 f210272e;

    /* renamed from: f, reason: collision with root package name */
    public final u2 f210273f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(i0 db6) {
        super(db6, z52.m.f441982p, "FinderLiveVideoDefinitionInfo", n4.f251165g);
        kotlin.jvm.internal.o.g(db6, "db");
        e0 e0Var = z52.m.f441982p;
        this.f210272e = db6;
        this.f210273f = new u2(j4.f304079a.E() ? 5 : 100);
    }

    @Override // y52.i
    public int G0(long j16) {
        u2 u2Var = this.f210273f;
        Integer num = (Integer) u2Var.get(Long.valueOf(j16));
        int iIntValue = num == null ? -1 : num.intValue();
        k4.f304092a.M2("FinderLiveVideoDefinitionStorage", "selectDefinition liveId:" + j16 + ",level:" + iIntValue + ",cache size:" + u2Var.size());
        return iIntValue;
    }

    @Override // y52.i
    public void O0(long j16, int i16) {
        u2 u2Var = this.f210273f;
        u2Var.put(Long.valueOf(j16), Integer.valueOf(i16));
        k4.f304092a.M2("FinderLiveVideoDefinitionStorage", "updateDefinition liveId:" + j16 + ",level:" + i16 + ",cache size:" + u2Var.size());
    }

    @Override // y52.i
    public void x0() {
        z52.m mVar;
        boolean z16;
        boolean z17;
        u2 u2Var = this.f210273f;
        Set<Map.Entry> setP = u2Var.p();
        kotlin.jvm.internal.o.f(setP, "entrySet(...)");
        for (Map.Entry entry : setP) {
            Object key = entry.getKey();
            kotlin.jvm.internal.o.f(key, "<get-key>(...)");
            long jLongValue = ((Number) key).longValue();
            Object value = entry.getValue();
            kotlin.jvm.internal.o.f(value, "<get-value>(...)");
            int iIntValue = ((Number) value).intValue();
            String strConcat = "SELECT * FROM FinderLiveVideoDefinitionInfo where FinderLiveVideoDefinitionInfo.liveId=".concat(ah0.v.t(jLongValue));
            i0 i0Var = this.f210272e;
            Cursor cursorA = i0Var.a(strConcat, null, 2);
            boolean zReplace = true;
            if (cursorA.moveToNext()) {
                mVar = new z52.m();
                mVar.convertFrom(cursorA);
                z17 = mVar.field_definition != iIntValue;
                mVar.field_definition = iIntValue;
                z16 = false;
            } else {
                z52.m mVar2 = new z52.m();
                mVar2.field_liveId = jLongValue;
                mVar2.field_definition = iIntValue;
                m2.j("FinderLiveVideoDefinitionStorage", "create new video definition info:" + mVar2, null);
                mVar = mVar2;
                z16 = true;
                z17 = false;
            }
            cursorA.close();
            if (z17) {
                zReplace = replace(mVar);
            } else if (!z16 || i0Var.c("FinderLiveVideoDefinitionInfo", "liveId", mVar.convertTo()) <= 0) {
                zReplace = false;
            }
            m2.j("FinderLiveVideoDefinitionStorage", "saveCache " + mVar.field_liveId + ',' + mVar.field_definition + ",needReplay:" + z17 + ", needInsert:" + z16 + ", result:" + zReplace, null);
        }
        m2.j("FinderLiveVideoDefinitionStorage", "saveDefinition finish size:" + u2Var.size() + '!', null);
    }
}
