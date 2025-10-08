package an3;

import android.os.Looper;
import com.tencent.mm.plugin.box.webview.BoxWebView;
import com.tencent.mm.pluginsdk.model.t3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes6.dex */
public final class z {

    /* renamed from: b */
    public static volatile BoxWebView f4723b;

    /* renamed from: c */
    public static final boolean f4724c;

    /* renamed from: d */
    public static final boolean f4725d;

    /* renamed from: e */
    public static final boolean f4726e;

    /* renamed from: g */
    public static final q3 f4728g;

    /* renamed from: a */
    public static final z f4722a = new z();

    /* renamed from: f */
    public static final Object f4727f = new Object();

    static {
        boolean z16;
        f4725d = f4724c;
        int i16 = t3.f179156a;
        boolean z17 = false;
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_scan_goods_enable_preload_webview, 0);
        int iSa2 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_scan_goods_enable_preload_webview_from_find_tab, 0);
        if (iSa != 1) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            z16 = false;
        } else {
            z16 = true;
        }
        f4724c = z16;
        if (iSa2 != 1) {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        } else {
            z17 = true;
        }
        f4726e = z17;
        f4725d = z16;
        m2.j("MicroMsg.BoxWebViewPreloadManager", "init enablePreloadWebView config: " + iSa + ", configFindTab: " + iSa2 + ", enablePreload: " + z16 + ", enablePreloadAfterGet: " + z16 + ", enablePreloadFromFindTab: " + z17 + ", closePreload:false", null);
        System.currentTimeMillis();
        f4728g = new q3(Looper.getMainLooper());
        System.currentTimeMillis();
    }

    public static final void a(int i16, long j16) {
        if (f4724c) {
            if ((i16 == 1 && f4725d) || (i16 == 2 && f4726e)) {
                m2.j("MicroMsg.BoxWebViewPreloadManager", "try preloadBoxWebView delay: %d", Long.valueOf(j16));
                w wVar = w.f4719d;
                q3 q3Var = f4728g;
                if (q3Var != null) {
                    q3Var.postDelayed(new y(wVar), j16);
                }
            }
        }
    }
}
