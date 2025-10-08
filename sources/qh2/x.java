package qh2;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import bv4.n0;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.autogen.mmdata.rpt.NearbyStayandSwitchTabStruct;
import com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import d05.z;
import dz0.w6;
import fk2.f3;
import fk2.r4;
import iw1.f0;
import nt0.kc;
import pp2.f5;

/* loaded from: classes9.dex */
public final class x {

    /* renamed from: a */
    public static final x f337126a = new x();

    /* renamed from: b */
    public static String f337127b = ((w6) ((f5) n0.c(f5.class))).lc(12, 1, 94);

    /* renamed from: c */
    public static long f337128c = kc.c();

    /* renamed from: d */
    public static long f337129d = kc.c();

    /* renamed from: e */
    public static String f337130e = "";

    /* renamed from: f */
    public static String f337131f = "1001";

    public final void a() {
        b(FlattProperty.PROC_ALL, f337128c, kc.c(), f337131f, 1L);
    }

    public final void b(String str, long j16, long j17, String str2, long j18) {
        NearbyStayandSwitchTabStruct nearbyStayandSwitchTabStruct = new NearbyStayandSwitchTabStruct();
        String strYa = ((by1.g) ((f0) n0.c(f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        nearbyStayandSwitchTabStruct.f56737d = nearbyStayandSwitchTabStruct.b("SessionID", strYa, true);
        nearbyStayandSwitchTabStruct.f56738e = nearbyStayandSwitchTabStruct.b("PageName", str, true);
        long j19 = j17 - j16;
        if (j19 <= 0) {
            j19 = 0;
        }
        nearbyStayandSwitchTabStruct.f56739f = j19;
        nearbyStayandSwitchTabStruct.f56740g = j16;
        nearbyStayandSwitchTabStruct.f56741h = j17;
        nearbyStayandSwitchTabStruct.f56742i = nearbyStayandSwitchTabStruct.b("ClickTabContextID", str2, true);
        nearbyStayandSwitchTabStruct.f56743j = nearbyStayandSwitchTabStruct.b("Sid", "", true);
        nearbyStayandSwitchTabStruct.f56744k = j18;
        nearbyStayandSwitchTabStruct.f56745l = nearbyStayandSwitchTabStruct.b("ContextID", f337127b, true);
        nearbyStayandSwitchTabStruct.k();
        ((f3) n0.c(f3.class)).Dg(nearbyStayandSwitchTabStruct);
    }

    public final void c(AbsNearByFragment absNearByFragment) {
        String f114547q;
        FragmentActivity activity;
        if (absNearByFragment == null || (f114547q = absNearByFragment.getF114602t()) == null) {
            f114547q = "";
        }
        f337131f = f114547q + '-' + kc.c();
        StringBuilder sb6 = new StringBuilder("switchInNearbyTab: currentClickTabContextID=");
        sb6.append(f337131f);
        m2.j("NearbyTabLifecycleReporter", sb6.toString(), null);
        if (absNearByFragment == null || (activity = absNearByFragment.getActivity()) == null) {
            return;
        }
        jz jzVar = activity instanceof MMFragmentActivity ? (jz) z.f207384a.a((AppCompatActivity) activity).a(jz.class) : null;
        if (jzVar != null) {
            jzVar.f126836q = f337131f;
            r4 r4Var = jzVar.f126822J;
            if (r4Var != null) {
                r4Var.y0(jzVar.J3());
            }
        }
        jz jzVar2 = (jz) z.f207384a.b(absNearByFragment).a(jz.class);
        jzVar2.f126836q = f337131f;
        r4 r4Var2 = jzVar2.f126822J;
        if (r4Var2 != null) {
            r4Var2.y0(jzVar2.J3());
        }
    }

    public final void d(AbsNearByFragment absNearByFragment) {
        String strB0;
        if (absNearByFragment == null || (strB0 = absNearByFragment.b0()) == null) {
            strB0 = "";
        }
        long jC = kc.c();
        ((mz.m) ((nz.r) n0.c(nz.r.class))).da(f337127b);
        ((mz.m) ((nz.r) n0.c(nz.r.class))).fa(f337131f);
        b(strB0, f337129d, jC, f337131f, 0L);
        f337130e = f337131f;
        f337129d = jC;
    }
}
