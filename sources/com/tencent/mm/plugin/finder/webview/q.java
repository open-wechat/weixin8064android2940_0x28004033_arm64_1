package com.tencent.mm.plugin.finder.webview;

import android.os.Looper;
import com.tencent.mm.plugin.box.webview.BoxWebView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes6.dex */
public final class q {

    /* renamed from: b, reason: collision with root package name */
    public static volatile BoxWebView f128716b;

    /* renamed from: c, reason: collision with root package name */
    public static final boolean f128717c;

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f128718d;

    /* renamed from: e, reason: collision with root package name */
    public static final boolean f128719e;

    /* renamed from: g, reason: collision with root package name */
    public static final q3 f128721g;

    /* renamed from: a, reason: collision with root package name */
    public static final q f128715a = new q();

    /* renamed from: f, reason: collision with root package name */
    public static final Object f128720f = new Object();

    static {
        boolean z16;
        f128718d = f128717c;
        boolean z17 = false;
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_scan_goods_enable_preload_webview, 0);
        int iSa2 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_scan_goods_enable_preload_webview_from_find_tab, 0);
        if (iSa != 1) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            z16 = false;
        } else {
            z16 = true;
        }
        f128717c = z16;
        if (iSa2 != 1) {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        } else {
            z17 = true;
        }
        f128719e = z17;
        f128718d = z16;
        m2.j("MicroMsg.BoxWebViewPreloadManager", "init enablePreloadWebView config: %d, configFindTab: %d, enablePreload: %b, enablePreloadAfterGet: %b, enablePreloadFromFindTab: %b", Integer.valueOf(iSa), Integer.valueOf(iSa2), Boolean.valueOf(z16), Boolean.valueOf(z16), Boolean.valueOf(z17));
        System.currentTimeMillis();
        f128721g = new q3(Looper.getMainLooper());
        System.currentTimeMillis();
    }
}
