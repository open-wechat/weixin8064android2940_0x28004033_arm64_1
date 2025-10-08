package td1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.appusage.LocalUsageInfo;
import com.tencent.mm.plugin.appbrand.appusage.y5;
import com.tencent.mm.plugin.appbrand.widget.desktop.AppBrandDesktopView;
import com.tencent.mm.plugin.appbrand.widget.recent.g1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import tw4.e1;

/* loaded from: classes9.dex */
public class m implements k0 {

    /* renamed from: a */
    public final /* synthetic */ AppBrandDesktopView f363662a;

    public m(AppBrandDesktopView appBrandDesktopView) {
        this.f363662a = appBrandDesktopView;
    }

    @Override // td1.k0
    public void a(float f16, float f17) {
    }

    @Override // td1.k0
    public void b(Object obj, int i16) {
        n0 n0Var;
        LocalUsageInfo localUsageInfo;
        if (obj == null || (localUsageInfo = (n0Var = (n0) obj).f363664a) == null) {
            return;
        }
        m2.j("MicroMsg.AppBrandDesktopView", "AppBrandDesktopView removeUsage username: %s, versionType: %d", localUsageInfo.f71954d, Integer.valueOf(localUsageInfo.f71956f));
        g1 g1VarC = com.tencent.mm.plugin.appbrand.widget.recent.v.f86786a.c();
        if (g1VarC != null) {
            LocalUsageInfo localUsageInfo2 = n0Var.f363664a;
            if (g1VarC.p0(localUsageInfo2.f71954d, localUsageInfo2.f71956f)) {
                AppBrandDesktopView appBrandDesktopView = this.f363662a;
                AppBrandDesktopView.f1(appBrandDesktopView, false);
                appBrandDesktopView.Y1.m(false, n0Var, i16, false, 2);
                appBrandDesktopView.f85841p2 = true;
            }
        }
    }

    @Override // td1.k0
    public void c(int i16, int i17, Object obj) {
        int i18 = AppBrandDesktopView.X0;
        AppBrandDesktopView appBrandDesktopView = this.f363662a;
        appBrandDesktopView.getClass();
        boolean zMo102if = false;
        m2.j("MicroMsg.AppBrandDesktopView", "reorderCollection %d", 0);
        if (appBrandDesktopView.Z1.e() == 2) {
            ArrayList arrayList = new ArrayList();
            int i19 = 0;
            while (true) {
                ArrayList arrayList2 = appBrandDesktopView.f85826a2;
                if (i19 >= arrayList2.size()) {
                    break;
                }
                LocalUsageInfo localUsageInfo = ((n0) arrayList2.get(i19)).f363664a;
                if (localUsageInfo != null) {
                    arrayList.add(localUsageInfo);
                }
                i19++;
            }
            com.tencent.mm.plugin.appbrand.widget.recent.h hVarA = com.tencent.mm.plugin.appbrand.widget.recent.v.f86786a.a();
            if (hVarA != null && !(zMo102if = hVarA.mo102if(arrayList, 0))) {
                m2.e("MicroMsg.AppBrandDesktopView", "reorederCollection failed, needProcessResult: %b", null);
            }
        }
        m2.j("MicroMsg.AppBrandDesktopView", "collection reorderCollection result: %b, startPos: %d, endPos: %d", Boolean.valueOf(zMo102if), Integer.valueOf(i16), Integer.valueOf(i17));
        n0 n0Var = (n0) obj;
        if (i16 != i17) {
            appBrandDesktopView.Y1.b(n0Var.f363664a, i16 - 1, i17 - 1);
        }
        appBrandDesktopView.j1();
        appBrandDesktopView.f85841p2 = zMo102if;
    }

    @Override // td1.k0
    public void d(Object obj, int i16) {
        LocalUsageInfo localUsageInfo;
        if (obj != null && (obj instanceof n0)) {
            n0 n0Var = (n0) obj;
            if (n0Var.f363665b != 2 || (localUsageInfo = n0Var.f363664a) == null) {
                return;
            }
            m2.j("MicroMsg.AppBrandDesktopView", "desktop removeCollection %s", localUsageInfo.f71958h);
            com.tencent.mm.plugin.appbrand.widget.recent.h hVarA = com.tencent.mm.plugin.appbrand.widget.recent.v.f86786a.a();
            if (hVarA == null) {
                return;
            }
            LocalUsageInfo localUsageInfo2 = n0Var.f363664a;
            if (hVarA.Ff(localUsageInfo2.f71954d, localUsageInfo2.f71956f)) {
                AppBrandDesktopView appBrandDesktopView = this.f363662a;
                AppBrandDesktopView.f1(appBrandDesktopView, false);
                appBrandDesktopView.Y1.m(false, n0Var, i16, true, 3);
                appBrandDesktopView.j1();
                appBrandDesktopView.f85841p2 = true;
            }
        }
    }

    @Override // td1.k0
    public void e(Object obj) {
        if (obj instanceof n0) {
            com.tencent.mm.plugin.appbrand.widget.recent.h hVarA = com.tencent.mm.plugin.appbrand.widget.recent.v.f86786a.a();
            n0 n0Var = (n0) obj;
            LocalUsageInfo localUsageInfo = n0Var.f363664a;
            if (hVarA == null || localUsageInfo == null) {
                return;
            }
            m2.j("MicroMsg.AppBrandDesktopView", "desktop addCollection %s", localUsageInfo.f71958h);
            int iMb = hVarA.mb(localUsageInfo.f71954d, localUsageInfo.f71956f);
            AppBrandDesktopView appBrandDesktopView = this.f363662a;
            if (iMb == 0) {
                AppBrandDesktopView.f1(appBrandDesktopView, true);
                appBrandDesktopView.Y1.m(true, n0Var, 0, true, 2);
                return;
            }
            if (iMb == -2) {
                com.tencent.mm.ui.widget.dialog.g0 g0VarX = e1.x(appBrandDesktopView.getContext(), appBrandDesktopView.getContext().getResources().getString(R.string.ky, Integer.valueOf(((y5) bv4.n0.c(y5.class)).P6())), "", appBrandDesktopView.getContext().getResources().getString(R.string.x1), null);
                if (g0VarX != null) {
                    g0VarX.l(true);
                    g0VarX.setCanceledOnTouchOutside(false);
                    g0VarX.show();
                    return;
                }
                return;
            }
            if (iMb != -3) {
                co.a.makeText(appBrandDesktopView.getContext(), appBrandDesktopView.getContext().getString(R.string.ke), 0).show();
                return;
            }
            com.tencent.mm.ui.widget.dialog.g0 g0VarX2 = e1.x(appBrandDesktopView.getContext(), appBrandDesktopView.getContext().getResources().getString(R.string.j6), "", appBrandDesktopView.getContext().getResources().getString(R.string.x1), null);
            if (g0VarX2 != null) {
                g0VarX2.l(true);
                g0VarX2.setCanceledOnTouchOutside(false);
                g0VarX2.show();
            }
        }
    }

    @Override // td1.k0
    public void f(int i16, boolean z16, boolean z17) {
    }
}
