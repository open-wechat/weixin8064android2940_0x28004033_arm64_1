package com.tencent.mm.pluginsdk.model;

/* loaded from: classes6.dex */
public abstract class t3 {

    /* renamed from: a */
    public static int f179156a = -1;

    /* renamed from: b */
    public static int f179157b = -1;

    /* renamed from: c */
    public static int f179158c = -1;

    static {
        ((nc0.a0) ((mc0.e) bv4.n0.c(mc0.e.class))).getClass();
        com.tencent.mm.xwebutil.x0.c();
    }

    public static boolean a() {
        if (f179158c < 0) {
            f179158c = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_game_webview_in_mm, 0);
        }
        return f179158c == 1 && c() == 0;
    }

    public static boolean b() {
        return c() == 0;
    }

    public static int c() {
        if (f179156a >= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("XWeb.MM.WebViewKernelTestSwitcher", "webViewProgressMode, value:" + f179156a + " (0-mm/1-tools)", null);
            return f179156a;
        }
        com.tencent.xweb.y2 y2VarI = com.tencent.xweb.z2.i();
        com.tencent.mm.sdk.platformtools.m2.j("XWeb.MM.WebViewKernelTestSwitcher", "webViewProgressMode, webviewMode:" + y2VarI, null);
        if (y2VarI == com.tencent.xweb.y2.NOT_IN_MM) {
            f179156a = 1;
            return 1;
        }
        f179156a = 0;
        return 0;
    }
}
