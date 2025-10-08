package xo2;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.tencent.mm.app.x;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.viewmodel.teenmode.FinderTeenModeLimitVM;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import nt0.kc;
import rd5.t0;
import rg0.j1;
import zp2.v0;

/* loaded from: classes7.dex */
public final class h implements Application.ActivityLifecycleCallbacks {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderTeenModeLimitVM f425725d;

    public h(FinderTeenModeLimitVM finderTeenModeLimitVM) {
        this.f425725d = finderTeenModeLimitVM;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        kotlin.jvm.internal.o.g(activity, "activity");
        boolean z16 = activity instanceof MMFinderUI;
        FinderTeenModeLimitVM finderTeenModeLimitVM = this.f425725d;
        if (z16 || finderTeenModeLimitVM.f128534g.contains(activity.getClass())) {
            if (finderTeenModeLimitVM.D3()) {
                v0.f446720a.a(activity);
                return;
            }
            r2 r2VarD = j1.u().d();
            y2 y2Var = y2.USERINFO_FINDER_TEEN_MODE_ENJOY_IS_CURFEW_CLOSE_BOOLEAN_SYNC;
            if (!r2VarD.o(y2Var, false) || finderTeenModeLimitVM.E3()) {
                return;
            }
            j1.u().d().x(y2Var, Boolean.FALSE);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        if (activity instanceof MMFinderUI) {
            v0.f446720a.a(activity);
            FinderTeenModeLimitVM finderTeenModeLimitVM = this.f425725d;
            if (finderTeenModeLimitVM.f128539o <= 0) {
                x.INSTANCE.p(finderTeenModeLimitVM);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        if (FinderTeenModeLimitVM.A3(this.f425725d, activity)) {
            FinderTeenModeLimitVM finderTeenModeLimitVM = this.f425725d;
            if (!finderTeenModeLimitVM.D3()) {
                finderTeenModeLimitVM.J3();
                return;
            }
            finderTeenModeLimitVM.f128539o++;
            m2.j("FinderTeenModeLimitVM", "handleFinderUIStart enjoyFinderMs:" + finderTeenModeLimitVM.f128536i + ", enterRefCount:" + finderTeenModeLimitVM.f128539o, null);
            if (finderTeenModeLimitVM.f128539o == 1) {
                finderTeenModeLimitVM.f128537m = kc.c();
                finderTeenModeLimitVM.f128536i = j1.u().d().t(y2.USERINFO_FINDER_TEEN_MODE_ENJOY_TIME_LONG_SYNC, 0L);
                x.INSTANCE.a(finderTeenModeLimitVM);
                m2.j("FinderTeenModeLimitVM", "startCheckTeenModeTimer enjoyFinderMs:" + finderTeenModeLimitVM.f128536i, null);
                o oVar = finderTeenModeLimitVM.f128532e;
                oVar.f425736b = new j(finderTeenModeLimitVM);
                if (oVar.f425735a == null) {
                    oVar.f425735a = ((t0) t0.f344539d).d(new n(oVar), 500L, 60000L);
                }
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        FinderTeenModeLimitVM finderTeenModeLimitVM = this.f425725d;
        if (FinderTeenModeLimitVM.A3(finderTeenModeLimitVM, activity)) {
            if (!finderTeenModeLimitVM.D3()) {
                finderTeenModeLimitVM.J3();
                return;
            }
            finderTeenModeLimitVM.f128539o--;
            m2.j("FinderTeenModeLimitVM", "handleFinderUIStop enjoyFinderMs:" + finderTeenModeLimitVM.f128536i + ", enterRefCount:" + finderTeenModeLimitVM.f128539o, null);
            if (finderTeenModeLimitVM.f128539o <= 0) {
                finderTeenModeLimitVM.G3();
                finderTeenModeLimitVM.J3();
            }
        }
    }
}
