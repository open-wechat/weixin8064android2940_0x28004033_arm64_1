package os3;

import android.app.Activity;
import android.content.Context;
import android.webkit.GeolocationPermissions;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.f0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.webview.core.q0;
import com.tencent.mm.plugin.webview.modeltools.o0;
import com.tencent.xweb.WebView;
import com.tencent.xweb.r0;
import com.tencent.xweb.s0;
import java.lang.ref.WeakReference;
import kotlin.Result;
import kotlin.ResultKt;
import tw4.e1;
import wk5.i0;
import xb0.d4;
import yb0.j3;
import yb0.k3;
import yb0.m2;

/* loaded from: classes6.dex */
public class f extends s0 {

    /* renamed from: a */
    public final com.tencent.mm.plugin.webview.permission.v f322133a;

    /* renamed from: b */
    public final f0 f322134b;

    /* renamed from: c */
    public final m2 f322135c;

    /* renamed from: d */
    public final WeakReference f322136d;

    /* renamed from: e */
    public final j3 f322137e;

    public f(Context context, com.tencent.mm.plugin.webview.permission.v permission, f0 f0Var, m2 m2Var) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(permission, "permission");
        this.f322133a = permission;
        this.f322134b = f0Var;
        this.f322135c = m2Var;
        ((d4) ((k3) n0.c(k3.class))).getClass();
        this.f322137e = new o0();
        this.f322136d = new WeakReference(context);
    }

    @Override // com.tencent.xweb.s0
    public void g(String str, GeolocationPermissions.Callback callback) {
        Context context;
        SnsMethodCalculate.markStartTimeMs("onGeolocationPermissionsShowPrompt", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewChromeClient");
        try {
            context = (Context) this.f322136d.get();
        } catch (Throwable unused) {
            vc5.g.d("SnsAd.WebViewChromeClient", "the application has no geo permission.");
        }
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            SnsMethodCalculate.markStartTimeMs("isActivityAlive", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.ActivityUtil");
            boolean z16 = (activity == null || activity.isFinishing() || activity.isDestroyed()) ? false : true;
            SnsMethodCalculate.markEndTimeMs("isActivityAlive", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.ActivityUtil");
            if (z16 && callback != null) {
                ((g70.f) ((h70.j) n0.c(h70.j.class))).getClass();
                if (pp4.u.d(context, "android.permission.ACCESS_FINE_LOCATION", true)) {
                    e1.J(context, false, ((Activity) context).getString(R.string.l64, str), ((Activity) context).getString(R.string.l65), ((Activity) context).getString(R.string.x1), ((Activity) context).getString(R.string.sg), new c(callback, str), new d(callback, str));
                } else {
                    vc5.g.d("SnsAd.WebViewChromeClient", "the application has no geo permission.");
                }
                SnsMethodCalculate.markEndTimeMs("onGeolocationPermissionsShowPrompt", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewChromeClient");
                return;
            }
        }
        vc5.g.d("SnsAd.WebViewChromeClient", "the activity is finished, or callback is null");
        SnsMethodCalculate.markEndTimeMs("onGeolocationPermissionsShowPrompt", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewChromeClient");
    }

    @Override // com.tencent.xweb.s0
    public void l(PermissionRequest permissionRequest) {
        Object objM311constructorimpl;
        SnsMethodCalculate.markStartTimeMs("onPermissionRequest", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewChromeClient");
        try {
            Result.Companion companion = Result.INSTANCE;
            m2 m2Var = this.f322135c;
            oh5.f0 f0Var = null;
            if (m2Var != null) {
                Activity activityA = mt4.a.a((Context) this.f322136d.get());
                if (activityA == null) {
                    vc5.g.a("SnsAd.WebViewChromeClient", "onPermissionRequest NULL activity");
                    SnsMethodCalculate.markEndTimeMs("onPermissionRequest", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewChromeClient");
                    return;
                }
                String strA0 = ((q0) m2Var).a0();
                vc5.g.c("SnsAd.WebViewChromeClient", "onPermissionRequest, url is " + strA0);
                j3 j3Var = this.f322137e;
                if (j3Var != null) {
                    ((o0) j3Var).h(permissionRequest, activityA, strA0);
                    f0Var = oh5.f0.f319900a;
                }
            }
            objM311constructorimpl = Result.m311constructorimpl(f0Var);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            pw3.p.c("SnsAd.WebViewChromeClient", Result.m314exceptionOrNullimpl(objM311constructorimpl));
        }
        Result.m317isFailureimpl(objM311constructorimpl);
        SnsMethodCalculate.markEndTimeMs("onPermissionRequest", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewChromeClient");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.xweb.s0
    public boolean q(WebView webView, ValueCallback valueCallback, r0 r0Var) {
        Context context;
        f0 f0Var;
        SnsMethodCalculate.markStartTimeMs("onShowFileChooser", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewChromeClient");
        try {
            context = (Context) this.f322136d.get();
            f0Var = this.f322134b;
        } catch (Throwable unused) {
            vc5.g.a("SnsAd.WebViewChromeClient", "onShowFileChooser has something wrong");
        }
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            SnsMethodCalculate.markStartTimeMs("isActivityAlive", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.ActivityUtil");
            boolean z16 = (activity == null || activity.isFinishing() || activity.isDestroyed()) ? false : true;
            SnsMethodCalculate.markEndTimeMs("isActivityAlive", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.ActivityUtil");
            if (z16 && r0Var != null && f0Var != null) {
                if (r0Var.c() == 0 || r0Var.c() == 1) {
                    String[] strArrB = r0Var.b();
                    if (strArrB != null) {
                        if (!(strArrB.length == 0)) {
                            String str = strArrB[0];
                            String str2 = "*";
                            if (r0Var.d()) {
                                if (i0.n("image/*", str, true)) {
                                    str2 = "camera";
                                } else if (i0.n("video/*", str, true)) {
                                    str2 = "camcorder";
                                }
                            }
                            f0Var.a((Activity) context, this.f322133a, null, valueCallback, str, str2);
                            if (context instanceof bt3.b) {
                                ((bt3.b) context).D0(2003, new e(context, f0Var));
                            }
                            SnsMethodCalculate.markEndTimeMs("onShowFileChooser", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewChromeClient");
                            return true;
                        }
                    }
                    vc5.g.c("SnsAd.WebViewChromeClient", "onShowFileChooser, mode = MODE_OPEN, but params.getAcceptTypes is null");
                    SnsMethodCalculate.markEndTimeMs("onShowFileChooser", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewChromeClient");
                    return true;
                }
                SnsMethodCalculate.markEndTimeMs("onShowFileChooser", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewChromeClient");
                return false;
            }
        }
        vc5.g.d("SnsAd.WebViewChromeClient", "the activity is finished, or callback is null");
        SnsMethodCalculate.markEndTimeMs("onShowFileChooser", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewChromeClient");
        return false;
    }
}
