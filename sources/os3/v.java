package os3;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.webview.core.q0;
import com.tencent.mm.sdk.platformtools.c2;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import rd5.t0;
import wq4.zr3;
import yb0.m2;
import yb0.n2;

/* loaded from: classes6.dex */
public final class v extends com.tencent.mm.plugin.webview.stub.b {

    /* renamed from: e, reason: collision with root package name */
    public final WeakReference f322171e;

    /* renamed from: f, reason: collision with root package name */
    public final WeakReference f322172f;

    public v(m2 m2Var, Context context) {
        this.f322171e = new WeakReference(context);
        this.f322172f = new WeakReference(m2Var);
    }

    public final boolean c(int i16, Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewStubCallback");
        m2 m2Var = (m2) this.f322172f.get();
        if (m2Var == null) {
            SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewStubCallback");
            return true;
        }
        q0 q0Var = (q0) m2Var;
        gj4.m mVarG0 = q0Var.g0();
        com.tencent.mm.plugin.webview.permission.v vVar = q0Var.Q;
        if (i16 == 1006) {
            ((t0) t0.f344539d).B(new t(bundle, vVar, mVarG0));
        }
        ((xb0.a) ((n2) n0.c(n2.class))).getClass();
        gj4.m mVarG02 = q0Var.g0();
        boolean z16 = false;
        if (i16 == 1013) {
            if (mVarG02 != null) {
                try {
                    LinkedList linkedList = new LinkedList();
                    kotlin.jvm.internal.o.d(bundle);
                    String string = bundle.getString("__appId");
                    String str = "";
                    if (string == null) {
                        string = "";
                    }
                    String string2 = bundle.getString("__url");
                    if (string2 != null) {
                        str = string2;
                    }
                    if (bundle.containsKey("__webComptList")) {
                        ArrayList<String> stringArrayList = bundle.getStringArrayList("__webComptList");
                        kotlin.jvm.internal.o.d(stringArrayList);
                        Iterator<String> it = stringArrayList.iterator();
                        while (it.hasNext()) {
                            String next = it.next();
                            zr3 zr3Var = new zr3();
                            zr3Var.parseFrom(bundle.getByteArray(next));
                            linkedList.add(zr3Var);
                        }
                    }
                    if (mVarG02.x() != null) {
                        mVarG02.x().b(string, str, linkedList);
                    }
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("CommWebViewWithControllerService", e16, "parse webCompt", new Object[0]);
                }
            }
            z16 = true;
        }
        if (!z16) {
            SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewStubCallback");
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("SnsAd.WebViewStubCallback", "onCallback, webViewStubCallback process.", null);
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewStubCallback");
        return true;
    }

    @Override // com.tencent.mm.plugin.webview.stub.b, com.tencent.mm.plugin.webview.stub.z0
    public boolean callback(int i16, Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewStubCallback");
        try {
            c(i16, bundle);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewStubCallback");
            return true;
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAd.WebViewStubCallback", "In callback method, it happens something unwanted!", null);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewStubCallback");
            return true;
        }
    }

    @Override // com.tencent.mm.plugin.webview.stub.b, com.tencent.mm.plugin.webview.stub.z0
    public String eh() {
        String str;
        SnsMethodCalculate.markStartTimeMs("getCommitUrl", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewStubCallback");
        try {
            m2 m2Var = (m2) this.f322172f.get();
            if (m2Var == null || (str = ((q0) m2Var).E) == null) {
                str = "";
            }
            SnsMethodCalculate.markEndTimeMs("getCommitUrl", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewStubCallback");
            return str;
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAd.WebViewStubCallback", "callback: getCommitUrl failed", null);
            SnsMethodCalculate.markEndTimeMs("getCommitUrl", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewStubCallback");
            return "";
        }
    }

    @Override // com.tencent.mm.plugin.webview.stub.b, com.tencent.mm.plugin.webview.stub.z0
    public Bundle f1(int i16, Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("invokeAsResult", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewStubCallback");
        Bundle bundle2 = new Bundle();
        try {
            Context context = (Context) this.f322171e.get();
            if (i16 == 101 && context != null && bundle != null) {
                bundle.setClassLoader(context.getClassLoader());
                Bundle bundle3 = bundle.getBundle("open_ui_with_webview_ui_extras");
                String strK = c2.k(bundle, "open_ui_with_webview_ui_plugin_name");
                String strK2 = c2.k(bundle, "open_ui_with_webview_ui_plugin_entry");
                Intent intent = new Intent();
                if (bundle3 == null) {
                    bundle3 = new Bundle();
                }
                oq4.l.j(context, strK, strK2, intent.putExtras(bundle3), null);
            }
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAd.WebViewStubCallback", "In invokeAsResult method, it happens something unwanted!", null);
        }
        SnsMethodCalculate.markEndTimeMs("invokeAsResult", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewStubCallback");
        return bundle2;
    }

    @Override // com.tencent.mm.plugin.webview.stub.b, com.tencent.mm.plugin.webview.stub.z0
    public String getCurrentUrl() {
        String strA0;
        SnsMethodCalculate.markStartTimeMs("getCurrentUrl", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewStubCallback");
        try {
            m2 m2Var = (m2) this.f322172f.get();
            if (m2Var == null || (strA0 = ((q0) m2Var).a0()) == null) {
                strA0 = "";
            }
            SnsMethodCalculate.markEndTimeMs("getCurrentUrl", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewStubCallback");
            return strA0;
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAd.WebViewStubCallback", "callback: getCurrentUrl failed", null);
            SnsMethodCalculate.markEndTimeMs("getCurrentUrl", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewStubCallback");
            return "";
        }
    }

    @Override // com.tencent.mm.plugin.webview.stub.b, com.tencent.mm.plugin.webview.stub.z0
    public boolean rh(String str, String str2, Bundle bundle, boolean z16) {
        m2 m2Var;
        SnsMethodCalculate.markStartTimeMs("onHandleEnd", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewStubCallback");
        try {
            m2Var = (m2) this.f322172f.get();
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAd.WebViewStubCallback", "In onHandleEnd method, it happens something unwanted!", null);
        }
        if (m2Var == null) {
            SnsMethodCalculate.markEndTimeMs("onHandleEnd", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewStubCallback");
            return false;
        }
        gj4.m mVarG0 = ((q0) m2Var).g0();
        ((t0) t0.f344539d).B(new u(mVarG0, str, str2, bundle, z16));
        SnsMethodCalculate.markEndTimeMs("onHandleEnd", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewStubCallback");
        return false;
    }
}
