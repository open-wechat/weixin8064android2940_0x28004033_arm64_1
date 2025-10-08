package cy3;

import androidx.lifecycle.c1;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import gl.aa;
import ht4.i0;
import kotlin.jvm.internal.o;
import lt4.d0;
import pw3.x0;
import rg0.j1;
import ug0.h;
import ug0.i;
import ug0.k;

/* loaded from: classes4.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public static final g f206851a = new g();

    public final i0 a() {
        c1 c1VarA;
        SnsMethodCalculate.markStartTimeMs("getInitDB", "com.tencent.mm.plugin.sns.storage.star.SnsStarTeachStorage");
        i iVar = k.f372754h;
        i0 i0VarL2 = ((f) iVar.a(f.class)).L2();
        if (i0VarL2 != null) {
            SnsMethodCalculate.markEndTimeMs("getInitDB", "com.tencent.mm.plugin.sns.storage.star.SnsStarTeachStorage");
            return i0VarL2;
        }
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.storage.star.SnsStarTeachStorage");
        String str = j1.u().h() + "sns_show_teach.db";
        synchronized (k.f372755i) {
            j1.b().c();
            if (!k.class.isAssignableFrom(f.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(j1.b().f345549g, new h()).a(f.class);
        }
        m2.j("MicroMsg.SnsStarTeachStorage", "init >> " + str + ' ' + ((f) c1VarA).B3(str), null);
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.storage.star.SnsStarTeachStorage");
        i0 i0VarL22 = ((f) iVar.a(f.class)).L2();
        o.d(i0VarL22);
        SnsMethodCalculate.markEndTimeMs("getInitDB", "com.tencent.mm.plugin.sns.storage.star.SnsStarTeachStorage");
        return i0VarL22;
    }

    public final boolean b(long j16, int i16) {
        SnsMethodCalculate.markStartTimeMs("selectIsShow", "com.tencent.mm.plugin.sns.storage.star.SnsStarTeachStorage");
        i0 i0VarA = a();
        d0 d0VarI = aa.f248280f.i();
        d0VarI.f300465d = aa.f248281g.i(Long.valueOf(j16)).d(aa.f248282h.i(Integer.valueOf(i16)));
        aa aaVar = (aa) d0VarI.a().o(i0VarA, aa.class);
        m2.j("MicroMsg.SnsStarTeachStorage", "selectIsShow >> " + aaVar + ", " + x0.t0(j16), null);
        boolean z16 = aaVar != null;
        SnsMethodCalculate.markEndTimeMs("selectIsShow", "com.tencent.mm.plugin.sns.storage.star.SnsStarTeachStorage");
        return z16;
    }
}
