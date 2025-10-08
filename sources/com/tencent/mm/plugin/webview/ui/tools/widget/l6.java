package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.zr3;

/* loaded from: classes6.dex */
public class l6 extends com.tencent.mm.plugin.webview.stub.b {

    /* renamed from: e, reason: collision with root package name */
    public final WeakReference f177221e;

    /* renamed from: f, reason: collision with root package name */
    public WeakReference f177222f;

    /* renamed from: g, reason: collision with root package name */
    public WeakReference f177223g;

    /* renamed from: h, reason: collision with root package name */
    public Bundle f177224h;

    /* renamed from: i, reason: collision with root package name */
    public Bundle f177225i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f177226m;

    /* renamed from: n, reason: collision with root package name */
    public int f177227n;

    public l6(WeakReference controller) {
        kotlin.jvm.internal.o.g(controller, "controller");
        this.f177221e = controller;
        this.f177227n = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.aak);
    }

    @Override // com.tencent.mm.plugin.webview.stub.b, com.tencent.mm.plugin.webview.stub.z0
    public void L1(String str) {
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        int iO = 0;
        try {
            iO = x8.O(str, 0);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.PreloadWebViewStubCallback", "setFontSizeCb, ex = " + e16.getMessage(), null);
        }
        f0Var.f292775d = iO;
        ah0.v.V(new j6(this, f0Var));
    }

    @Override // com.tencent.mm.plugin.webview.stub.b, com.tencent.mm.plugin.webview.stub.z0
    public int M1() {
        com.tencent.mm.plugin.webview.permission.d dVarP;
        com.tencent.mm.plugin.webview.core.q0 q0Var = (com.tencent.mm.plugin.webview.core.q0) this.f177221e.get();
        if (q0Var == null || (dVarP = q0Var.P()) == null) {
            return 0;
        }
        return dVarP.f173329c;
    }

    @Override // com.tencent.mm.plugin.webview.stub.b, com.tencent.mm.plugin.webview.stub.z0
    public void Wc(int i16, Bundle bundle) {
        WeakReference weakReference = this.f177222f;
        Object obj = weakReference != null ? (Context) weakReference.get() : null;
        Activity activity = obj instanceof Activity ? (Activity) obj : null;
        if (activity == null) {
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).B(new k6(activity, this, i16, bundle));
    }

    @Override // com.tencent.mm.plugin.webview.stub.b, com.tencent.mm.plugin.webview.stub.z0
    public String Y5() {
        try {
            com.tencent.mm.plugin.webview.core.q0 q0Var = (com.tencent.mm.plugin.webview.core.q0) this.f177221e.get();
            if (q0Var == null) {
                return "";
            }
            String strI = q0Var.i();
            return strI == null ? "" : strI;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.PreloadWebViewStubCallback", th6, "getCommitUrl exception", new Object[0]);
            return "";
        }
    }

    @Override // com.tencent.mm.plugin.webview.stub.b, com.tencent.mm.plugin.webview.stub.z0
    public void b(Bundle bundle) {
        com.tencent.mm.plugin.webview.core.t0 t0Var;
        WeakReference weakReference = this.f177223g;
        if (weakReference == null || (t0Var = (com.tencent.mm.plugin.webview.core.t0) weakReference.get()) == null) {
            return;
        }
        ((n4) t0Var).b(bundle);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.tencent.mm.plugin.webview.stub.b, com.tencent.mm.plugin.webview.stub.z0
    public boolean callback(int i16, Bundle bundle) {
        LinkedList linkedList;
        String string;
        String string2;
        ArrayList<String> stringArrayList;
        com.tencent.mm.plugin.webview.core.q0 q0Var = (com.tencent.mm.plugin.webview.core.q0) this.f177221e.get();
        gj4.m mVarG0 = q0Var != null ? q0Var.g0() : null;
        kotlin.jvm.internal.o.e(mVarG0, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.jsapi.JsApiHandler");
        com.tencent.mm.plugin.webview.core.q0 q0Var2 = (com.tencent.mm.plugin.webview.core.q0) this.f177221e.get();
        com.tencent.mm.plugin.webview.permission.v vVar = q0Var2 != null ? q0Var2.Q : null;
        WeakReference weakReference = this.f177222f;
        Object obj = weakReference != null ? (Context) weakReference.get() : null;
        Activity activity = obj instanceof Activity ? (Activity) obj : null;
        switch (i16) {
            case 1002:
                com.tencent.mm.sdk.platformtools.x3.h(new b6(activity, mVarG0, vVar, bundle));
                return true;
            case 1003:
                com.tencent.mm.sdk.platformtools.x3.h(new c6(mVarG0, vVar, bundle));
                return true;
            case 1004:
            case 1005:
            case 1009:
            default:
                return true;
            case 1006:
                ((rd5.t0) rd5.t0.f344539d).B(new a6(this, bundle, mVarG0));
                return true;
            case 1007:
                kotlin.jvm.internal.o.d(bundle);
                com.tencent.mm.sdk.platformtools.x3.h(new h6(mVarG0, vVar, bundle.getString("download_manager_appid", ""), bundle.getLong("download_manager_downloadid"), bundle.getInt("download_manager_progress"), bundle.getFloat("download_manager_progress_float")));
                return true;
            case 1008:
                com.tencent.mm.sdk.platformtools.x3.h(new d6(mVarG0, vVar, bundle));
                return true;
            case 1010:
                com.tencent.mm.sdk.platformtools.x3.h(new e6(mVarG0, vVar, bundle));
                return true;
            case 1011:
                com.tencent.mm.sdk.platformtools.x3.h(new f6(mVarG0, vVar, bundle));
                return true;
            case 1012:
                com.tencent.mm.sdk.platformtools.x3.h(new g6(mVarG0, vVar, bundle));
                return true;
            case 1013:
                try {
                    linkedList = new LinkedList();
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.PreloadWebViewStubCallback", e16, "parse webCompt", new Object[0]);
                }
                if (bundle == null || (string = bundle.getString("__appId")) == null || (string2 = bundle.getString("__url")) == null) {
                    return false;
                }
                if (bundle.containsKey("__webComptList") && (stringArrayList = bundle.getStringArrayList("__webComptList")) != null) {
                    for (String str : stringArrayList) {
                        zr3 zr3Var = new zr3();
                        zr3Var.parseFrom(bundle.getByteArray(str));
                        linkedList.add(zr3Var);
                    }
                }
                com.tencent.mm.plugin.webview.webcompt.y1 y1VarX = mVarG0.x();
                if (y1VarX != null) {
                    y1VarX.b(string, string2, linkedList);
                }
                return true;
        }
    }

    @Override // com.tencent.mm.plugin.webview.stub.b, com.tencent.mm.plugin.webview.stub.z0
    public String eh() {
        try {
            com.tencent.mm.plugin.webview.core.q0 q0Var = (com.tencent.mm.plugin.webview.core.q0) this.f177221e.get();
            if (q0Var == null) {
                return "";
            }
            String str = q0Var.E;
            return str == null ? "" : str;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.PreloadWebViewStubCallback", th6, "getCommitUrl exception", new Object[0]);
            return "";
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0138, code lost:
    
        r7 = r8.getString("key_set_bounce_background_color");
     */
    @Override // com.tencent.mm.plugin.webview.stub.b, com.tencent.mm.plugin.webview.stub.z0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.os.Bundle f1(int r7, android.os.Bundle r8) {
        /*
            Method dump skipped, instructions count: 484
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.widget.l6.f1(int, android.os.Bundle):android.os.Bundle");
    }

    @Override // com.tencent.mm.plugin.webview.stub.b, com.tencent.mm.plugin.webview.stub.z0
    public String getCurrentUrl() {
        try {
            com.tencent.mm.plugin.webview.core.q0 q0Var = (com.tencent.mm.plugin.webview.core.q0) this.f177221e.get();
            if (q0Var == null) {
                return "";
            }
            String strA0 = q0Var.a0();
            return strA0 == null ? "" : strA0;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.PreloadWebViewStubCallback", th6, "getCommitUrl exception", new Object[0]);
            return "";
        }
    }

    @Override // com.tencent.mm.plugin.webview.stub.b, com.tencent.mm.plugin.webview.stub.z0
    public boolean rh(String str, String str2, Bundle bundle, boolean z16) {
        try {
            com.tencent.mm.plugin.webview.core.q0 q0Var = (com.tencent.mm.plugin.webview.core.q0) this.f177221e.get();
            ((rd5.t0) rd5.t0.f344539d).B(new i6(q0Var != null ? q0Var.g0() : null, str, str2, bundle, z16));
            return false;
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.PreloadWebViewStubCallback", "In onHandleEnd method, it happens something unwanted!", null);
            return false;
        }
    }
}
