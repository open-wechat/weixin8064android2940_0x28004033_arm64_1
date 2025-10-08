package com.tencent.xweb;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.net.http.SslCertificate;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.textclassifier.TextClassifier;
import android.webkit.DownloadListener;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import com.tencent.xweb.internal.ProxyWebViewClientExtension;
import com.tencent.xwebsdk.BuildConfig;
import gg5.s3;
import gg5.u3;
import gg5.w3;
import gg5.x3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public class WebView extends FrameLayout implements zf5.f {

    /* renamed from: m */
    public static f1 f204177m;

    /* renamed from: n */
    public static f1 f204178n;

    /* renamed from: o */
    public static String f204179o;

    /* renamed from: p */
    public static boolean f204180p;

    /* renamed from: q */
    public static boolean f204181q;

    /* renamed from: r */
    public static final dg5.u f204182r;

    /* renamed from: d */
    public f1 f204183d;

    /* renamed from: e */
    public zf5.f f204184e;

    /* renamed from: f */
    public wf5.l f204185f;

    /* renamed from: g */
    public View.OnLongClickListener f204186g;

    /* renamed from: h */
    public boolean f204187h;

    /* renamed from: i */
    public final dg5.t f204188i;

    static {
        f1 f1Var = f1.WV_KIND_NONE;
        f204177m = f1Var;
        f204178n = f1Var;
        f204179o = "";
        f204180p = false;
        f204181q = false;
        f204182r = new dg5.u();
    }

    public WebView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.tencent.xweb.f1 G0(com.tencent.xweb.f1 r9, java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.xweb.WebView.G0(com.tencent.xweb.f1, java.lang.String):com.tencent.xweb.f1");
    }

    public static synchronized void H0(Context context, f1 f1Var, String str, e1 e1Var) {
        w3.a("WebView", "initWebviewCore start, kind:" + f1Var + ", module:" + str);
        f1 f1Var2 = f204177m;
        if (f1Var2 != f1.WV_KIND_NONE) {
            if (f1Var2 != f1Var) {
                w3.a("WebView", "initWebviewCore, set invalid webview kind:" + f1Var + ", expected:" + f204177m);
                if (e1Var != null) {
                    e1Var.b();
                }
            } else {
                w3.a("WebView", "initWebviewCore, already init webview kind:" + f1Var);
                if (e1Var != null) {
                    e1Var.a();
                }
            }
            return;
        }
        dg5.u uVar = f204182r;
        uVar.f211305c = System.currentTimeMillis();
        if (str == null || str.isEmpty()) {
            str = "tools";
        }
        f204179o = str;
        gg5.t0.f247070a = str;
        XWalkEnvironment.c(context);
        w3.f("XWebUpdater", "tryEmbedInstall, start check runtime update");
        HashMap map = new HashMap();
        map.put("UpdaterCheckType", "4");
        ((eg5.h0) eg5.m0.f221258a).e(XWalkEnvironment.f321769c, map);
        uVar.a(I0(context, G0(f1Var, str), e1Var, true), f204177m.ordinal(), str);
        w3.g("WebView", "###### initWebviewCore costTime:" + uVar.f211307e + ", stack:" + Log.getStackTraceString(new Throwable("please ignore this exception")));
    }

    public static synchronized boolean I0(Context context, f1 f1Var, e1 e1Var, boolean z16) {
        w3.a("WebView", "initWebviewCore, kind:" + f1Var + ", bTryOtherWebtype:" + z16);
        boolean zN0 = N0(context, f1Var);
        if (!zN0 && z16) {
            w3.g("WebView", "initWebviewCore failed, type:" + f1Var + ", try other webview types");
            f1[] webViewKindList = getWebViewKindList();
            int i16 = 0;
            while (true) {
                if (i16 >= webViewKindList.length) {
                    break;
                }
                f1 f1Var2 = webViewKindList[i16];
                if (f1Var2 != f1Var && (zN0 = N0(context, f1Var2))) {
                    f204177m = webViewKindList[i16];
                    break;
                }
                i16++;
            }
        } else if (zN0) {
            f204177m = f1Var;
        }
        if (!zN0) {
            w3.c("WebView", "initWebviewCore failed finally");
            if (e1Var != null) {
                e1Var.b();
            }
            n1 n1Var = gg5.t0.f247072c;
            if (n1Var != null) {
                n1Var.b(577L, 83L, 1L);
            }
            return false;
        }
        if (e1Var != null) {
            e1Var.a();
        }
        w3.a("WebView", "initWebviewCore success, type:" + f204177m + ", sdkVer:" + BuildConfig.SDK_VERSION_CODE + ", apkVer:" + XWalkEnvironment.d());
        return true;
    }

    public static boolean J0() {
        return f204177m == f1.WV_KIND_SYS;
    }

    public static boolean K0() {
        return f204177m == f1.WV_KIND_PINUS;
    }

    public static boolean N0(Context context, f1 f1Var) {
        f1 f1VarN;
        boolean z16;
        int i16;
        boolean zC;
        w3.a("WebView", "tryInitWebViewCore start, type:" + f1Var);
        f1 f1Var2 = f1.WV_KIND_CW;
        if ((f1Var == f1Var2 || f1Var == f1.WV_KIND_PINUS) && (f1VarN = XWalkEnvironment.n(XWalkEnvironment.d())) != f1.WV_KIND_NONE && f1Var != f1VarN) {
            w3.a("WebView", "tryInitWebViewCore, type:" + f1Var + ", but actual type:" + f1VarN);
            return false;
        }
        List list = gg5.r.f247056j;
        synchronized (gg5.r.class) {
            u0 u0Var = t0.f204586a;
            if (!x3.f().getBoolean("bIgnoreCrashWatch", false)) {
                if (gg5.r.c("LOAD_CORE", f1Var).e()) {
                    w3.f("CrashWatchDog", "hasRecentCrash, SCENE_LOAD_CORE, module:" + getModuleName() + ", kind:" + f1Var);
                    gg5.t0.k(f1Var, 1);
                } else if (gg5.r.c("CREATE_WEBVIEW", f1Var).e()) {
                    w3.f("CrashWatchDog", "hasRecentCrash, SCENE_CREATE_WEBVIEW, module:" + getModuleName() + ", kind:" + f1Var);
                    gg5.t0.k(f1Var, 2);
                }
                z16 = true;
            }
            z16 = false;
        }
        if (z16) {
            w3.a("WebView", "tryInitWebViewCore, has recent crash");
            n1 n1Var = gg5.t0.f247072c;
            if (n1Var != null && (f1Var == f1Var2 || f1Var == f1.WV_KIND_PINUS)) {
                n1Var.b(577L, 61L, 1L);
                gg5.t0.p(j61.y1.CTRL_INDEX, 62);
            }
            return false;
        }
        gg5.r rVarC = gg5.r.c("LOAD_CORE", f1Var);
        rVarC.g();
        try {
            zf5.i iVarC = zf5.j.c(f1Var);
            if (iVarC != null) {
                zC = iVarC.c(context, null);
                if (zC) {
                    synchronized (WebView.class) {
                        gg5.b1.e(new WebView$$a(iVarC));
                    }
                    w3.a("WebView", "tryInitWebViewCore success");
                    gg5.t0.l(f1Var);
                    rVarC.f();
                    f204178n = f1Var;
                }
                return zC;
            }
            zC = false;
            w3.a("WebView", "tryInitWebViewCore failed");
            return zC;
        } catch (Throwable th6) {
            n1 n1Var2 = gg5.t0.f247072c;
            if (n1Var2 != null) {
                if (f1Var != f1.WV_KIND_CW && f1Var != f1.WV_KIND_PINUS) {
                    i16 = f1Var == f1.WV_KIND_SYS ? 80 : 82;
                }
                n1Var2.b(577L, i16, 1L);
            }
            String stackTraceString = Log.getStackTraceString(th6);
            gg5.r.a(stackTraceString);
            w3.a("WebView", "tryInitWebViewCore failed, type:" + f1Var + ", error:" + stackTraceString);
            dg5.g.a(1, stackTraceString, f1Var.ordinal(), "");
            return false;
        }
    }

    public static f1 getCurrentModuleLastInitWebCoreType() {
        return f204178n;
    }

    public static f1 getCurrentModuleWebCoreType() {
        return f204177m;
    }

    public static String getModuleName() {
        return f204179o;
    }

    private static f1[] getWebViewKindList() {
        String[] strArrSplit;
        f1 f1VarValueOf;
        String strG = b.m().g("webview_kind_list", getModuleName());
        if (strG == null || strG.equalsIgnoreCase("") || (strArrSplit = strG.split(",")) == null || strArrSplit.length <= 0) {
            return new f1[]{f1.WV_KIND_PINUS, f1.WV_KIND_SYS};
        }
        f1[] f1VarArr = new f1[strArrSplit.length];
        for (int i16 = 0; i16 < strArrSplit.length; i16++) {
            b bVarM = b.m();
            String str = strArrSplit[i16];
            bVarM.getClass();
            f1 f1Var = f1.WV_KIND_NONE;
            if (str == null || str.isEmpty()) {
                f1VarValueOf = f1Var;
            } else {
                try {
                    f1VarValueOf = f1.valueOf(str);
                } catch (Throwable th6) {
                    w3.d(bVarM.n(), "convertWebType error", th6);
                }
            }
            if (f1VarValueOf == f1Var) {
                w3.g("WebView", "getWebViewKindList, error config:".concat(strG));
                return new f1[0];
            }
            f1VarArr[i16] = f1VarValueOf;
        }
        w3.f("WebView", "getWebViewKindList:" + Arrays.toString(f1VarArr));
        return f1VarArr;
    }

    public final void C0(f1 f1Var) {
        LinkedList<String> linkedList;
        w3.a("WebView", "createWebView start, prefer type:" + getCurrentModuleWebCoreType() + ", force type:" + f1Var);
        XWalkEnvironment.c(getContext());
        f1 f1Var2 = this.f204183d;
        f1 f1Var3 = f1.WV_KIND_NONE;
        if (f1Var2 != f1Var3) {
            this.f204188i.f211279a = true;
            w3.a("WebView", "createWebView, already init, webview type:" + this.f204183d);
            return;
        }
        f1 currentModuleWebCoreType = getCurrentModuleWebCoreType();
        String str = "";
        if (t1.f()) {
            f1 f1Var4 = f1.WV_KIND_SYS;
            this.f204183d = f1Var4;
            str = "ChildProcessMonitor";
            w3.a("WebView", "createWebView, XWebChildProcessMonitor force to use sys");
            N0(getContext(), f1Var4);
        } else {
            f1 f1Var5 = f1.WV_KIND_SYS;
            if (f1Var == f1Var5) {
                this.f204183d = f1Var;
                str = "WebViewParam";
                w3.a("WebView", "createWebView, force to use sys by webview param");
                N0(getContext(), f1Var5);
            } else if (getCurrentModuleWebCoreType() == f1Var3) {
                this.f204188i.f211280b = false;
                String strM = XWalkEnvironment.m("tools");
                if (strM == null || strM.isEmpty()) {
                    strM = "tools";
                }
                f204179o = strM;
                gg5.t0.f247070a = strM;
                f1 f1VarG0 = G0(f1.WV_KIND_PINUS, strM);
                w3.a("WebView", "createWebView, not init core, use prefer type:" + f1VarG0);
                if (f1VarG0 != f1Var3) {
                    this.f204183d = f1VarG0;
                    if (N0(getContext(), this.f204183d) && L0()) {
                        f204177m = this.f204183d;
                        w3.f("WebView", "createWebView, sProcessWebViewKind:" + f204177m);
                    }
                } else {
                    str = "NonePreferWebViewKind";
                    this.f204183d = f1Var5;
                    N0(getContext(), f1Var5);
                }
            } else {
                this.f204183d = getCurrentModuleWebCoreType();
            }
        }
        dg5.t tVar = this.f204188i;
        tVar.f211283e = str;
        tVar.f211282d = getModuleName();
        dg5.t tVar2 = this.f204188i;
        tVar2.f211289k = this.f204183d.ordinal();
        long jCurrentTimeMillis = System.currentTimeMillis();
        tVar2.f211290l = jCurrentTimeMillis;
        tVar2.f211288j = jCurrentTimeMillis - tVar2.f211284f;
        w3.a("WebView", "createWebView, try create webview type:" + this.f204183d);
        zf5.f fVarA = zf5.j.a(this.f204183d, this);
        this.f204184e = fVarA;
        if (fVarA == null) {
            dg5.t tVar3 = this.f204188i;
            tVar3.getClass();
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            tVar3.f211291m = jCurrentTimeMillis2;
            tVar3.f211292n = jCurrentTimeMillis2 - tVar3.f211290l;
            tVar3.f211293o = 2;
            dg5.t tVar4 = this.f204188i;
            tVar4.getClass();
            tVar4.f211295q = System.currentTimeMillis();
            w3.a("WebView", "createWebView failed, try other webview types");
            f1[] webViewKindList = getWebViewKindList();
            int i16 = 0;
            while (true) {
                if (i16 >= webViewKindList.length) {
                    break;
                }
                if (webViewKindList[i16] != this.f204183d && I0(getContext(), webViewKindList[i16], null, false)) {
                    zf5.f fVarA2 = zf5.j.a(webViewKindList[i16], this);
                    this.f204184e = fVarA2;
                    if (fVarA2 != null) {
                        this.f204183d = getCurrentModuleWebCoreType();
                        break;
                    }
                }
                i16++;
            }
            if (this.f204184e == null) {
                dg5.t tVar5 = this.f204188i;
                tVar5.f211294p = 0;
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                tVar5.f211296r = jCurrentTimeMillis3;
                tVar5.f211297s = jCurrentTimeMillis3 - tVar5.f211295q;
                tVar5.f211298t = 2;
                f1 f1Var6 = this.f204183d;
                StringBuilder sb6 = new StringBuilder("create webview instance failed. ExpectedKind:");
                sb6.append(f1Var);
                sb6.append(",PreferredKind:");
                sb6.append(f1Var6);
                sb6.append(",AllSupportKind:");
                for (f1 f1Var7 : webViewKindList) {
                    sb6.append(f1Var7);
                    sb6.append(",");
                }
                sb6.append(",ModuleKindBeforeInit:");
                sb6.append(currentModuleWebCoreType);
                if (!TextUtils.isEmpty(str)) {
                    sb6.append("downgradeReason:");
                    sb6.append(str);
                }
                sb6.append(",AllCrashStacks:\n");
                List list = gg5.r.f247056j;
                synchronized (gg5.r.class) {
                    linkedList = new LinkedList(gg5.r.f247056j);
                }
                if (linkedList.size() != 0) {
                    for (String str2 : linkedList) {
                        sb6.append("<<<<<<--->>>>>>\n");
                        sb6.append(str2);
                    }
                }
                String string = sb6.toString();
                w3.c("WebView", string);
                n1 n1Var = gg5.t0.f247072c;
                if (n1Var != null) {
                    n1Var.b(577L, 87L, 1L);
                }
                throw new e(string);
            }
            dg5.t tVar6 = this.f204188i;
            tVar6.f211294p = this.f204183d.ordinal();
            long jCurrentTimeMillis4 = System.currentTimeMillis();
            tVar6.f211296r = jCurrentTimeMillis4;
            tVar6.f211297s = jCurrentTimeMillis4 - tVar6.f211295q;
            tVar6.f211298t = 1;
        } else {
            dg5.t tVar7 = this.f204188i;
            tVar7.getClass();
            long jCurrentTimeMillis5 = System.currentTimeMillis();
            tVar7.f211291m = jCurrentTimeMillis5;
            tVar7.f211292n = jCurrentTimeMillis5 - tVar7.f211290l;
            tVar7.f211293o = 1;
        }
        synchronized (gg5.r.class) {
            ((LinkedList) gg5.r.f247056j).clear();
        }
        dg5.t tVar8 = this.f204188i;
        tVar8.f211299u = this.f204183d.ordinal();
        tVar8.f211300v = System.currentTimeMillis();
        addView(this.f204184e.getWebViewUI());
        w3.f("WebView", "createWebView success, webview type:" + this.f204183d);
        this.f204184e.getView().setOnLongClickListener(new b1(this));
        try {
            this.f204185f = new wf5.y(this);
        } catch (Throwable th6) {
            w3.d("WebView", "initDebugView, create dummy one, error", th6);
            this.f204185f = new wf5.e();
        }
        u0 u0Var = t0.f204586a;
        boolean z16 = x3.f().getBoolean("bEnableRemoteDebug", false);
        eg5.k kVar = XWalkEnvironment.f321767a;
        w3.f("WebView", "initRemoteDebug, enableRemoteDebug:" + z16 + ", testMode:false");
        if (z16) {
            z2.t(true);
        }
        boolean z17 = x3.f().getBoolean("bRemoteDebugStarted", false);
        w3.f("WebView", "initRemoteDebug, remoteDebugStarted:" + z17);
        if (z17) {
            cg5.f.a(x3.f().getString("bRemoteDebugToken", ""));
        }
        if (L0()) {
            Context context = getContext();
            if (context instanceof i1) {
                ((i1) context).f204287a = this.f204184e;
            }
        }
        getSettings().Q(getSettings().g() + " MMWEBID/" + u3.b());
        f1 f1Var8 = this.f204183d;
        synchronized (j1.class) {
            j1.f204303a++;
            j1.f204304b = f1Var8 == f1.WV_KIND_PINUS ? j1.f204304b + 1 : j1.f204304b;
            j1.f204305c = f1Var8 == f1.WV_KIND_SYS ? j1.f204305c + 1 : j1.f204305c;
            if (!j1.f204306d) {
                j1.f204306d = true;
            }
            w3.f("WebViewCounter", "increase, count:" + j1.f204303a + ", sPinusCount:" + j1.f204304b + ", sSysCount:" + j1.f204305c + ", WebViewKind:" + f1Var8);
        }
        dg5.t tVar9 = this.f204188i;
        tVar9.getClass();
        long jCurrentTimeMillis6 = System.currentTimeMillis();
        tVar9.f211301w = jCurrentTimeMillis6;
        tVar9.f211302x = jCurrentTimeMillis6 - tVar9.f211300v;
    }

    public final boolean D0(String str) {
        if (t0.f204586a.a() || TextUtils.isEmpty(str) || !str.startsWith("chrome://")) {
            return false;
        }
        w3.f("WebView", "Intercept chrome scheme url success, show the 404 page.");
        loadDataWithBaseURL("file:///android_asset/", s3.a(getContext(), 404, "Not found", str), "text/html", ProtocolPackage.ServerEncoding, null);
        return true;
    }

    public void E0(Canvas canvas) {
        if (!L0()) {
            draw(canvas);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator it = ((ArrayList) F0(this)).iterator();
        while (it.hasNext()) {
            TextureView textureView = (TextureView) it.next();
            Bitmap bitmap = textureView.getBitmap();
            w3.c("WebView", "drawCanvas, costTime1:" + (System.currentTimeMillis() - jCurrentTimeMillis));
            if (bitmap != null) {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                canvas.drawBitmap(bitmap, textureView.getLeft(), textureView.getTop(), (Paint) null);
                w3.c("WebView", "drawCanvas, costTime2:" + (System.currentTimeMillis() - jCurrentTimeMillis2) + ", view:" + textureView);
            } else {
                w3.c("WebView", "drawCanvas, textureViewBitmap is null");
            }
        }
        getTopView().draw(canvas);
        w3.c("WebView", "drawCanvas, costTime:" + (System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public final List F0(View view) {
        ArrayList arrayList = new ArrayList();
        if (view instanceof TextureView) {
            arrayList.add((TextureView) view);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i16 = 0; i16 < viewGroup.getChildCount(); i16++) {
                arrayList.addAll(F0(viewGroup.getChildAt(i16)));
            }
        }
        return arrayList;
    }

    @Override // zf5.f
    public boolean J() {
        return this.f204184e.J();
    }

    public boolean L0() {
        return this.f204183d == f1.WV_KIND_PINUS;
    }

    public void M0(int i16, int i17, int i18, int i19) {
    }

    @Override // zf5.f
    public void X(boolean z16) {
        this.f204184e.X(z16);
    }

    @Override // zf5.f
    public boolean Z() {
        return this.f204184e.Z();
    }

    @Override // zf5.f
    public void addJavascriptInterface(Object obj, String str) {
        this.f204184e.addJavascriptInterface(obj, str);
    }

    public void b() {
        onResume();
    }

    public void c() {
        onPause();
    }

    @Override // zf5.f
    public boolean canGoBack() {
        return this.f204184e.canGoBack();
    }

    @Override // zf5.f
    public boolean canGoForward() {
        return this.f204184e.canGoForward();
    }

    @Override // zf5.f
    public void captureLongScreenshot(Rect rect, ValueCallback valueCallback) {
        this.f204184e.captureLongScreenshot(rect, valueCallback);
    }

    @Override // zf5.f
    public void clearHistory() {
        this.f204184e.clearHistory();
    }

    @Override // zf5.f
    public void clearMatches() {
        this.f204184e.clearMatches();
    }

    @Override // zf5.f
    public void clearSslPreferences() {
        this.f204184e.clearSslPreferences();
    }

    @Override // zf5.f
    public void clearView() {
        this.f204184e.clearView();
    }

    public void destroy() {
        Context context = getContext();
        if (context instanceof i1) {
            ((i1) context).f204287a = null;
        }
        this.f204184e.destroy();
        if (this.f204187h) {
            return;
        }
        this.f204187h = true;
        f1 f1Var = this.f204183d;
        synchronized (j1.class) {
            j1.f204303a--;
            f1 f1Var2 = f1.WV_KIND_PINUS;
            j1.f204304b = f1Var == f1Var2 ? j1.f204304b - 1 : j1.f204304b;
            f1 f1Var3 = f1.WV_KIND_SYS;
            j1.f204305c = f1Var == f1Var3 ? j1.f204305c - 1 : j1.f204305c;
            w3.f("WebViewCounter", "decrease, count:" + j1.f204303a + ", sPinusCount:" + j1.f204304b + ", sSysCount:" + j1.f204305c + ", WebViewKind:" + f1Var);
            if (f1Var == f1Var3 && j1.f204305c == 0 && !t1.f() && getCurrentModuleWebCoreType() == f1Var2 && b.m().h("webview_counter_reinit_pinus", "mm", true)) {
                I0(XWalkEnvironment.f321769c, f1Var2, null, false);
                w3.f("WebViewCounter", "decrease, reinit pinus webview core.");
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j16) {
        try {
            return super.drawChild(canvas, view, j16);
        } catch (Throwable th6) {
            w3.g("WebView", "drawChild error:" + Log.getStackTraceString(th6));
            return false;
        }
    }

    public void evaluateJavascript(String str, ValueCallback valueCallback) {
        this.f204184e.evaluateJavascript(str, valueCallback);
    }

    @Override // zf5.f
    public void findAllAsync(String str) {
        this.f204184e.findAllAsync(str);
    }

    @Override // zf5.f
    public void findNext(boolean z16) {
        this.f204184e.findNext(z16);
    }

    public Bitmap g() {
        return this.f204184e.g();
    }

    @Override // zf5.f
    public String getAbstractInfo() {
        return this.f204184e.getAbstractInfo();
    }

    public Bitmap getBitmap() {
        int width = getWidth();
        int height = getHeight();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(height));
        arrayList.add(Integer.valueOf(width));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/xweb/WebView", "getBitmap", "()Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/xweb/WebView", "getBitmap", "()Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        if (bitmapCreateBitmap != null) {
            bitmapCreateBitmap.eraseColor(-1);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            if (L0()) {
                try {
                    Paint paint = new Paint();
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
                    Iterator it = ((ArrayList) F0(this)).iterator();
                    while (it.hasNext()) {
                        Bitmap bitmap = ((TextureView) it.next()).getBitmap();
                        if (bitmap != null) {
                            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                        } else {
                            w3.c("WebView", "getBitmap, textureViewBitmap = null");
                        }
                    }
                    int width2 = getWidth();
                    int height2 = getHeight();
                    Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(config2);
                    arrayList2.add(Integer.valueOf(height2));
                    arrayList2.add(Integer.valueOf(width2));
                    Object obj2 = new Object();
                    Collections.reverse(arrayList2);
                    ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/xweb/WebView", "getBitmap", "()Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                    Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(((Integer) arrayList2.get(0)).intValue(), ((Integer) arrayList2.get(1)).intValue(), (Bitmap.Config) arrayList2.get(2));
                    ie0.a.e(obj2, bitmapCreateBitmap2, "com/tencent/xweb/WebView", "getBitmap", "()Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                    getTopView().draw(new Canvas(bitmapCreateBitmap2));
                    canvas.drawBitmap(bitmapCreateBitmap2, 0.0f, 0.0f, paint);
                } catch (Throwable th6) {
                    w3.d("WebView", "getBitmap, error", th6);
                }
            } else {
                draw(canvas);
            }
        }
        return bitmapCreateBitmap;
    }

    @Override // zf5.f
    public SslCertificate getCertificate() {
        return this.f204184e.getCertificate();
    }

    @Override // zf5.f
    public int getContentHeight() {
        return this.f204184e.getContentHeight();
    }

    @Deprecated
    public zf5.b getCookieManager() {
        return null;
    }

    public f1 getCurrentInstanceWebCoreType() {
        return this.f204183d;
    }

    public wf5.l getDebugView() {
        return this.f204185f;
    }

    @Override // zf5.f
    public Bitmap getFavicon() {
        return this.f204184e.getFavicon();
    }

    @Override // zf5.f
    public c1 getFullscreenVideoKind() {
        return this.f204184e.getFullscreenVideoKind();
    }

    @Override // zf5.f
    public d1 getHitTestResult() {
        return this.f204184e.getHitTestResult();
    }

    @Override // zf5.f
    public void getImageFromDiskCache(String str, ValueCallback valueCallback) {
        this.f204184e.getImageFromDiskCache(str, valueCallback);
    }

    @Override // zf5.f
    public String getOriginalUrl() {
        return this.f204184e.getOriginalUrl();
    }

    @Override // zf5.f
    public int getProgress() {
        return this.f204184e.getProgress();
    }

    @Override // zf5.f
    public float getScale() {
        return this.f204184e.getScale();
    }

    @Override // zf5.f
    public int getScrollHeight() {
        return this.f204184e.getScrollHeight();
    }

    @Override // zf5.f
    public z0 getSettings() {
        return this.f204184e.getSettings();
    }

    @Override // zf5.f
    public TextClassifier getTextClassifier() {
        return this.f204184e.getTextClassifier();
    }

    public String getTitle() {
        return this.f204184e.getTitle();
    }

    @Override // zf5.f
    public ViewGroup getTopView() {
        return this.f204184e.getTopView();
    }

    @Override // zf5.f
    public String getUrl() {
        return this.f204184e.getUrl();
    }

    @Override // zf5.f
    public String getVersionInfo() {
        return this.f204184e.getVersionInfo();
    }

    @Override // zf5.f
    public View getView() {
        return this.f204184e.getView();
    }

    @Override // zf5.f
    public int getVisibleTitleHeight() {
        return this.f204184e.getVisibleTitleHeight();
    }

    @Override // zf5.f
    public s0 getWebChromeClient() {
        return this.f204184e.getWebChromeClient();
    }

    @Override // zf5.f
    public int getWebScrollX() {
        return this.f204184e.getWebScrollX();
    }

    @Override // zf5.f
    public int getWebScrollY() {
        return this.f204184e.getWebScrollY();
    }

    @Override // zf5.f
    public g1 getWebViewCallbackClient() {
        return this.f204184e.getWebViewCallbackClient();
    }

    @Override // zf5.f
    public h1 getWebViewClient() {
        return this.f204184e.getWebViewClient();
    }

    @Override // zf5.f
    public Looper getWebViewLooper() {
        return this.f204184e.getWebViewLooper();
    }

    @Override // zf5.f
    public m1 getWebViewRenderProcessClient() {
        this.f204184e.getWebViewRenderProcessClient();
        return null;
    }

    @Override // zf5.f
    public View getWebViewUI() {
        return this.f204184e.getWebViewUI();
    }

    @Override // zf5.f
    public void goBack() {
        this.f204184e.goBack();
    }

    @Override // zf5.f
    public void goForward() {
        this.f204184e.goForward();
    }

    public boolean isSysKernel() {
        return this.f204183d == f1.WV_KIND_SYS;
    }

    @Deprecated
    public boolean isXWalkKernel() {
        return this.f204183d == f1.WV_KIND_PINUS;
    }

    public void loadData(String str, String str2, String str3) {
        this.f204184e.loadData(str, str2, str3);
        gg5.t0.q(str, this);
    }

    public void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        this.f204184e.loadDataWithBaseURL(str, str2, str3, str4, str5);
        gg5.t0.q(str, this);
    }

    public void loadUrl(String str, Map map) {
        HashMap map2;
        if (this.f204185f.d(str)) {
            this.f204184e.loadUrl("http://weixin.qq.com/");
            return;
        }
        if (D0(str)) {
            return;
        }
        if (map != null) {
            synchronized (map) {
                map2 = new HashMap();
                map2.putAll(map);
            }
        } else {
            map2 = null;
        }
        this.f204184e.loadUrl(str, map2);
        gg5.t0.q(str, this);
    }

    @Override // zf5.f
    public void m() {
        this.f204184e.m();
    }

    public void onHide() {
        this.f204184e.onHide();
    }

    @Override // zf5.f
    public void onPause() {
        this.f204184e.onPause();
    }

    @Override // zf5.f
    public void onResume() {
        this.f204184e.onResume();
    }

    public void onShow() {
        this.f204184e.onShow();
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i16) {
        super.onVisibilityChanged(view, i16);
        zf5.f fVar = this.f204184e;
        if (fVar != null) {
            View view2 = fVar.getView();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/xweb/WebView", "onVisibilityChanged", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/xweb/WebView", "onVisibilityChanged", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // zf5.f
    public void reload() {
        this.f204184e.reload();
    }

    @Override // zf5.f
    public void removeJavascriptInterface(String str) {
        this.f204184e.removeJavascriptInterface(str);
    }

    @Override // zf5.f
    public boolean s() {
        return this.f204184e.s();
    }

    @Override // zf5.f
    public boolean savePage(String str, String str2, int i16) {
        return this.f204184e.savePage(str, str2, i16);
    }

    @Override // zf5.f
    public void setAudioMuted(boolean z16) {
        this.f204184e.setAudioMuted(z16);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i16) {
        w3.f("WebView", "setBackgroundColor, color:" + Integer.toHexString(i16));
        super.setBackgroundColor(i16);
        zf5.f fVar = this.f204184e;
        if (fVar != null) {
            fVar.getWebViewUI().setBackgroundColor(i16);
        }
    }

    @Override // zf5.f
    public void setBottomHeight(int i16) {
        this.f204184e.setBottomHeight(i16);
    }

    @Override // zf5.f
    public void setDownloadListener(DownloadListener downloadListener) {
        this.f204184e.setDownloadListener(downloadListener);
    }

    @Override // zf5.f
    public void setFindListener(WebView.FindListener findListener) {
        this.f204184e.setFindListener(findListener);
    }

    @Override // android.view.View
    public void setFocusable(boolean z16) {
        if (z16) {
            setDescendantFocusability(131072);
            super.setFocusable(false);
        } else {
            setDescendantFocusability(393216);
            super.setFocusable(false);
        }
    }

    @Override // android.view.View
    public void setFocusableInTouchMode(boolean z16) {
        if (z16) {
            setDescendantFocusability(131072);
            super.setFocusableInTouchMode(false);
        } else {
            setDescendantFocusability(393216);
            super.setFocusableInTouchMode(false);
        }
    }

    @Override // android.view.View, zf5.f
    public void setHorizontalScrollBarEnabled(boolean z16) {
        this.f204184e.setHorizontalScrollBarEnabled(z16);
    }

    @Override // zf5.f
    public void setHorizontalScrollbarOverlay(boolean z16) {
        this.f204184e.setHorizontalScrollbarOverlay(z16);
    }

    @Override // zf5.f
    public void setInitialScale(int i16) {
        this.f204184e.setInitialScale(i16);
    }

    @Override // zf5.f
    public void setInputOutOfKeyboardEnable(boolean z16) {
        this.f204184e.setInputOutOfKeyboardEnable(z16);
    }

    @Override // zf5.f
    public void setJSExceptionListener(l1 l1Var) {
        this.f204184e.setJSExceptionListener(l1Var);
    }

    @Override // zf5.f
    public void setNetworkAvailable(boolean z16) {
        this.f204184e.setNetworkAvailable(z16);
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f204186g = onLongClickListener;
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.f204184e.getWebViewUI().setOnTouchListener(onTouchListener);
    }

    @Override // zf5.f
    @Deprecated
    public void setPictureListener(WebView.PictureListener pictureListener) {
        this.f204184e.setPictureListener(pictureListener);
    }

    @Override // zf5.f
    public void setTextClassifier(TextClassifier textClassifier) {
        this.f204184e.setTextClassifier(textClassifier);
    }

    @Override // android.view.View, zf5.f
    public void setVerticalScrollBarEnabled(boolean z16) {
        this.f204184e.setVerticalScrollBarEnabled(z16);
    }

    @Override // zf5.f
    public void setVerticalScrollbarOverlay(boolean z16) {
        this.f204184e.setVerticalScrollbarOverlay(z16);
    }

    public void setWebChromeClient(s0 s0Var) {
        this.f204184e.setWebChromeClient(s0Var);
    }

    @Override // zf5.f
    public void setWebContentsSize(int i16, int i17) {
        this.f204184e.setWebContentsSize(i16, i17);
    }

    @Override // zf5.f
    public void setWebViewCallbackClient(g1 g1Var) {
        this.f204184e.setWebViewCallbackClient(g1Var);
    }

    public void setWebViewClient(h1 h1Var) {
        this.f204184e.setWebViewClient(h1Var);
    }

    @Override // zf5.f
    public void setWebViewClientExtension(ProxyWebViewClientExtension proxyWebViewClientExtension) {
        this.f204184e.setWebViewClientExtension(proxyWebViewClientExtension);
    }

    public void setWebViewRenderProcessClient(m1 m1Var) {
        this.f204184e.u(null, m1Var);
    }

    @Override // zf5.f
    public void setXWebKeyEventHandler(XWebKeyEventHandler xWebKeyEventHandler) {
        this.f204184e.setXWebKeyEventHandler(xWebKeyEventHandler);
    }

    @Override // zf5.f
    public void smoothScroll(int i16, int i17, long j16) {
        this.f204184e.smoothScroll(i16, i17, j16);
    }

    @Override // zf5.f
    public void stopLoading() {
        this.f204184e.stopLoading();
    }

    @Override // zf5.f
    public void u(Executor executor, m1 m1Var) {
        this.f204184e.u(executor, m1Var);
    }

    @Override // zf5.f
    public boolean v(int i16) {
        return this.f204184e.v(i16);
    }

    @Override // zf5.f
    public o0 w0(VideoJsCallback videoJsCallback) {
        return this.f204184e.w0(videoJsCallback);
    }

    @Override // zf5.f
    public boolean x0(String str, String str2, String str3, GetImageBitmapToFileFinishedCallback getImageBitmapToFileFinishedCallback) {
        return this.f204184e.x0(str, str2, str3, getImageBitmapToFileFinishedCallback);
    }

    @Override // zf5.f
    public boolean y() {
        return this.f204184e.y();
    }

    @Override // zf5.f
    public boolean zoomIn() {
        return this.f204184e.zoomIn();
    }

    @Override // zf5.f
    public boolean zoomOut() {
        return this.f204184e.zoomOut();
    }

    public WebView(Context context, AttributeSet attributeSet, int i16) {
        this(context, attributeSet, i16, f1.WV_KIND_NONE);
    }

    public WebView(Context context, AttributeSet attributeSet, int i16, f1 f1Var) {
        super(context instanceof MutableContextWrapper ? new i1(((MutableContextWrapper) context).getBaseContext()) : context, attributeSet, i16);
        this.f204183d = f1.WV_KIND_NONE;
        this.f204187h = false;
        dg5.t tVar = new dg5.t();
        this.f204188i = tVar;
        tVar.f211284f = System.currentTimeMillis();
        try {
            try {
                C0(f1Var);
                tVar.a(1);
                w3.g("WebView", "###### createWebView costTime:" + tVar.f211286h + ", result:true, stack:" + Log.getStackTraceString(new Throwable("please ignore this exception")));
            } catch (e e16) {
                throw e16;
            }
        } catch (Throwable th6) {
            this.f204188i.a(2);
            w3.g("WebView", "###### createWebView costTime:" + this.f204188i.f211286h + ", result:false, stack:" + Log.getStackTraceString(new Throwable("please ignore this exception")));
            throw th6;
        }
    }

    public void loadUrl(String str) {
        if (this.f204185f.d(str)) {
            this.f204184e.loadUrl("http://weixin.qq.com/");
        } else {
            if (D0(str)) {
                return;
            }
            this.f204184e.loadUrl(str);
            gg5.t0.q(str, this);
        }
    }
}
