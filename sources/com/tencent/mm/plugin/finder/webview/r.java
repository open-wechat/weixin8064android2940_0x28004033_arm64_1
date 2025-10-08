package com.tencent.mm.plugin.finder.webview;

import android.app.Activity;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.p90;
import com.tencent.mm.plugin.webview.core.c3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.xweb.WebView;
import java.lang.ref.WeakReference;
import nt0.w1;
import xb0.d4;
import yb0.j3;
import yb0.k3;
import yb0.o2;

/* loaded from: classes6.dex */
public final class r extends com.tencent.xweb.s0 {

    /* renamed from: a */
    public final WeakReference f128722a;

    /* renamed from: b */
    public final WeakReference f128723b;

    /* renamed from: c */
    public final j3 f128724c;

    public r(WeakReference activity, WeakReference control) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(control, "control");
        this.f128722a = activity;
        this.f128723b = control;
        ((d4) ((k3) bv4.n0.c(k3.class))).getClass();
        this.f128724c = new com.tencent.mm.plugin.webview.modeltools.o0();
        Activity activity2 = (Activity) activity.get();
        if (activity2 != null) {
            d05.z zVar = d05.z.f207384a;
            if (!(activity2 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            p90 p90Var = (p90) zVar.a((AppCompatActivity) activity2).e(p90.class);
            if (p90Var == null || p90Var.f127363d != null) {
                return;
            }
            m2.j("Finder.FinderWebClientUIC", "create chooser", null);
            ((d4) ((k3) bv4.n0.c(k3.class))).getClass();
            p90Var.f127363d = new com.tencent.mm.plugin.webview.modeltools.r();
        }
    }

    @Override // com.tencent.xweb.s0
    public boolean b(ConsoleMessage message) {
        kotlin.jvm.internal.o.g(message, "message");
        je.m.a(message, "Finder.FinderWebChromeClient", false);
        return false;
    }

    @Override // com.tencent.xweb.s0
    public void g(String origin, GeolocationPermissions.Callback callback) {
        yb0.m2 m2Var;
        kotlin.jvm.internal.o.g(origin, "origin");
        kotlin.jvm.internal.o.g(callback, "callback");
        Activity activity = (Activity) this.f128722a.get();
        if (activity == null || (m2Var = (yb0.m2) this.f128723b.get()) == null) {
            return;
        }
        ((com.tencent.mm.plugin.webview.modeltools.o0) this.f128724c).g(activity, ((com.tencent.mm.plugin.webview.core.q0) m2Var).a0(), m2Var.i(), ((c3) m2Var).R(), w1.s(), origin, callback);
    }

    @Override // com.tencent.xweb.s0
    public void l(PermissionRequest permissionRequest) {
        Activity activity = (Activity) this.f128722a.get();
        if (activity != null) {
            j3 j3Var = this.f128724c;
            yb0.m2 m2Var = (yb0.m2) this.f128723b.get();
            ((com.tencent.mm.plugin.webview.modeltools.o0) j3Var).h(permissionRequest, activity, m2Var != null ? ((com.tencent.mm.plugin.webview.core.q0) m2Var).a0() : null);
        }
    }

    @Override // com.tencent.xweb.s0
    public boolean q(WebView webView, ValueCallback valueCallback, com.tencent.xweb.r0 r0Var) {
        o2 o2Var;
        m2.j("Finder.FinderWebChromeClient", "showChooser", null);
        kotlin.jvm.internal.o.d(r0Var);
        if (r0Var.c() != 0 && r0Var.c() != 1) {
            return false;
        }
        if (r0Var.b() != null) {
            String[] strArrB = r0Var.b();
            kotlin.jvm.internal.o.f(strArrB, "getAcceptTypes(...)");
            if (!(strArrB.length == 0)) {
                String[] strArrB2 = r0Var.b();
                String str = r0Var.d() ? "true" : "false";
                m2.j("Finder.FinderWebChromeClient", "onShowFileChooser mode: %d, catpure: %s", Integer.valueOf(r0Var.c()), Boolean.valueOf(r0Var.d()));
                Activity activity = (Activity) this.f128722a.get();
                if (activity != null) {
                    d05.z zVar = d05.z.f207384a;
                    if (!(activity instanceof AppCompatActivity)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    p90 p90Var = (p90) zVar.a((AppCompatActivity) activity).e(p90.class);
                    if (p90Var != null && (o2Var = p90Var.f127363d) != null) {
                        yb0.m2 m2Var = (yb0.m2) this.f128723b.get();
                        ((com.tencent.mm.plugin.webview.modeltools.r) o2Var).c(activity, m2Var != null ? ((com.tencent.mm.plugin.webview.core.q0) m2Var).Q : null, valueCallback, strArrB2, str, r0Var.a(), r0Var.c());
                    }
                }
                return true;
            }
        }
        m2.j("Finder.FinderWebChromeClient", "onShowFileChooser, mode = MODE_OPEN, but params.getAcceptTypes is null", null);
        return true;
    }
}
