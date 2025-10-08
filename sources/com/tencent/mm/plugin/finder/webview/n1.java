package com.tencent.mm.plugin.finder.webview;

import android.content.Context;
import android.os.RemoteException;
import android.webkit.URLUtil;
import com.tencent.mm.plugin.scanner.ImageQBarDataBean;
import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.ba;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import v80.q2;
import w80.g2;
import w80.n2;

/* loaded from: classes6.dex */
public class n1 {

    /* renamed from: p, reason: collision with root package name */
    public static long f128696p;

    /* renamed from: q, reason: collision with root package name */
    public static IListener f128697q;

    /* renamed from: b, reason: collision with root package name */
    public String f128699b;

    /* renamed from: c, reason: collision with root package name */
    public com.tencent.xweb.d1 f128700c;

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.xweb.d1 f128701d;

    /* renamed from: e, reason: collision with root package name */
    public vk4.s f128702e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.i1 f128703f;

    /* renamed from: g, reason: collision with root package name */
    public final g2 f128704g;

    /* renamed from: h, reason: collision with root package name */
    public vk4.h0 f128705h;

    /* renamed from: n, reason: collision with root package name */
    public final WeakReference f128711n;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f128698a = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    public String f128706i = "";

    /* renamed from: j, reason: collision with root package name */
    public final HashMap f128707j = new HashMap();

    /* renamed from: k, reason: collision with root package name */
    public Long f128708k = 0L;

    /* renamed from: l, reason: collision with root package name */
    public Long f128709l = 0L;

    /* renamed from: m, reason: collision with root package name */
    public Long f128710m = 0L;

    /* renamed from: o, reason: collision with root package name */
    public final vk4.r f128712o = new w0(this);

    static {
        new HashMap();
        f128696p = 0L;
    }

    public n1(q0 q0Var) {
        this.f128711n = new WeakReference(q0Var);
        if (f().getWebView() != null) {
            f().getWebView().setOnLongClickListener(new a1(this));
        }
        n2 n2Var = (n2) bv4.n0.c(n2.class);
        Context context = f().getContext();
        y0 y0Var = new y0(this);
        ((q2) n2Var).getClass();
        this.f128704g = new ScanCodeSheetItemLogic(context, y0Var);
    }

    public static void a(n1 n1Var, String str) {
        n1Var.getClass();
        if (x8.K0(str)) {
            return;
        }
        HashMap map = n1Var.f128707j;
        if (map.containsKey(str)) {
            m2.j("MicroMsg.WebViewLongClickHelper", "do cancelRecogQBar:" + str, null);
            try {
                com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new WebViewLongClickHelper$CancelRecogQBarData(str, ((Long) map.get(str)).longValue()), l1.class, new x0(n1Var));
            } catch (Exception e16) {
                m2.n("MicroMsg.WebViewLongClickHelper", e16, "", new Object[0]);
            }
        }
    }

    public final void b(int i16, ImageQBarDataBean imageQBarDataBean) {
        String strB;
        vk4.h0 h0Var = this.f128705h;
        if (h0Var == null) {
            return;
        }
        h0Var.f384004b = this.f128706i;
        h0Var.f384006d = 40;
        if (imageQBarDataBean != null) {
            h0Var.f384005c = true;
            h0Var.f384009g = imageQBarDataBean.f149282e == 22 ? "WX_CODE" : "QR_CODE";
            h0Var.f384008f = imageQBarDataBean.f149281d;
        }
        if (URLUtil.isDataUrl(this.f128699b)) {
            try {
                strB = rj.r.b(this.f128699b);
            } catch (Exception e16) {
                m2.e("MicroMsg.WebViewLongClickHelper", "getSHA1 ex %s", e16.getMessage());
                strB = "";
            }
        } else {
            strB = ba.a(this.f128699b);
        }
        vk4.h0 h0Var2 = this.f128705h;
        h0Var2.f384010h = strB;
        h0Var2.a(i16);
    }

    public final Context c() {
        return f().getContext();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int d() {
        /*
            r7 = this;
            java.lang.String r0 = r7.f128706i
            java.lang.String r1 = "/s"
            java.lang.String r2 = "http://"
            java.lang.String r3 = "https://"
            r4 = 0
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.K0(r0)     // Catch: java.lang.Exception -> L46
            if (r5 != 0) goto L50
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L46
            r5.<init>(r3)     // Catch: java.lang.Exception -> L46
            r3 = 2131769704(0x7f103968, float:1.917069E38)
            java.lang.String r6 = com.tencent.mm.sdk.platformtools.w9.a(r3)     // Catch: java.lang.Exception -> L46
            r5.append(r6)     // Catch: java.lang.Exception -> L46
            r5.append(r1)     // Catch: java.lang.Exception -> L46
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Exception -> L46
            boolean r5 = r0.startsWith(r5)     // Catch: java.lang.Exception -> L46
            if (r5 != 0) goto L44
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L46
            r5.<init>(r2)     // Catch: java.lang.Exception -> L46
            java.lang.String r2 = com.tencent.mm.sdk.platformtools.w9.a(r3)     // Catch: java.lang.Exception -> L46
            r5.append(r2)     // Catch: java.lang.Exception -> L46
            r5.append(r1)     // Catch: java.lang.Exception -> L46
            java.lang.String r1 = r5.toString()     // Catch: java.lang.Exception -> L46
            boolean r0 = r0.startsWith(r1)     // Catch: java.lang.Exception -> L46
            if (r0 == 0) goto L50
        L44:
            r4 = 1
            goto L50
        L46:
            r0 = move-exception
            java.lang.Object[] r1 = new java.lang.Object[r4]
            java.lang.String r2 = "MicroMsg.WebViewLongClickHelper"
            java.lang.String r3 = "isMpUrl"
            com.tencent.mm.sdk.platformtools.m2.n(r2, r0, r3, r1)
        L50:
            if (r4 == 0) goto L54
            r0 = 5
            return r0
        L54:
            r0 = 3
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.webview.n1.d():int");
    }

    public final boolean e() {
        try {
            return f().getInvoke().isSDCardAvailable();
        } catch (Exception e16) {
            m2.e("MicroMsg.WebViewLongClickHelper", "onCreateContextMenu fail, ex = " + e16.getMessage(), null);
            return false;
        }
    }

    public final q0 f() {
        return (q0) this.f128711n.get();
    }

    public final boolean g() {
        try {
            if (f().getInvoke() != null) {
                return f().getInvoke().tg();
            }
            m2.s("MicroMsg.WebViewLongClickHelper", "invoker is null", null);
            return false;
        } catch (RemoteException e16) {
            m2.e("MicroMsg.WebViewLongClickHelper", "unable get config for Scan QRCode" + e16.getMessage(), null);
            return false;
        }
    }

    public final boolean h() {
        return f() == null || f().getIsReleased();
    }

    public final boolean i(String str) {
        if (h()) {
            return false;
        }
        if (!e()) {
            return true;
        }
        this.f128699b = str;
        if (this.f128703f == null) {
            this.f128703f = new com.tencent.mm.ui.widget.dialog.i1(f().getContext(), 1, false);
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f128703f;
        i1Var.f198461i = new b1(this);
        i1Var.f198469q = new c1(this, str);
        i1Var.p(new d1(this));
        if (!f().getIsReleased()) {
            this.f128703f.u();
        }
        return this.f128703f.i();
    }

    public final boolean j(com.tencent.xweb.d1 d1Var) {
        boolean zI = i(d1Var.f204229b);
        if (x8.L0(this.f128698a) && f().getPerm().b().a() && g()) {
            this.f128701d = d1Var;
            vk4.s sVar = new vk4.s();
            this.f128702e = sVar;
            sVar.a(f().getWebView(), this.f128712o);
        }
        return zI;
    }

    public final boolean k(com.tencent.xweb.d1 d1Var) {
        boolean zI = i(d1Var.f204229b);
        if (x8.L0(this.f128698a) && f().getPerm().b().a() && g()) {
            this.f128700c = d1Var;
            vk4.s sVar = new vk4.s();
            this.f128702e = sVar;
            sVar.a(f().getWebView(), this.f128712o);
        }
        return zI;
    }
}
