package com.tencent.mm.plugin.webview.model;

import com.tencent.mm.ui.widget.MMWebView;

/* loaded from: classes6.dex */
public class j implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f172915d;

    /* renamed from: e */
    public final /* synthetic */ String f172916e;

    /* renamed from: f */
    public final /* synthetic */ MMWebView f172917f;

    public j(boolean z16, String str, MMWebView mMWebView) {
        this.f172915d = z16;
        this.f172916e = str;
        this.f172917f = mMWebView;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            r5 = this;
            boolean r0 = r5.f172915d
            r1 = 1
            if (r0 != 0) goto L8f
            java.util.regex.Pattern r0 = com.tencent.mm.plugin.webview.model.k.f172929b
            java.lang.String r2 = "MicroMsg.AutoPlayLogic"
            if (r0 != 0) goto L2c
            java.lang.Class<iw1.e0> r0 = iw1.e0.class
            bv4.m r0 = bv4.n0.c(r0)
            iw1.e0 r0 = (iw1.e0) r0
            iw1.d0 r3 = iw1.d0.clicfg_webview_auto_play_list_3
            oy1.e r0 = (oy1.e) r0
            java.lang.String r4 = "(^http(s)?://((mp|bc|game|pay|payapp|(.*)support)\\.weixin\\.qq|support\\.wechat)\\.com/(.*)|^http(s)?://(payapp|pay)\\.wechatpay\\.cn/(.*)|^http(s)?://([^?#&/]*.)?(weishi\\.com|weishi\\.qq\\.com|view\\.inews\\.qq\\.com)/(.*)|^webcompt://(.*))"
            java.lang.String r0 = r0.Fa(r3, r4, r1)
            java.lang.String r3 = "autoPlayHostsStr config:%s"
            java.lang.Object[] r4 = new java.lang.Object[]{r0}
            com.tencent.mm.sdk.platformtools.m2.j(r2, r3, r4)
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.tencent.mm.plugin.webview.model.k.f172929b = r0
        L2c:
            java.lang.String r0 = com.tencent.mm.plugin.webview.model.k.f172928a
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            r3 = 0
            if (r0 == 0) goto L62
            java.lang.StringBuffer r0 = new java.lang.StringBuffer
            java.lang.String r4 = "file://"
            r0.<init>(r4)
            ni4.c r4 = com.tencent.mm.plugin.websearch.o1.f(r3)
            java.lang.String r4 = r4.l()
            r0.append(r4)
            java.lang.String r4 = "/app.html?"
            r0.append(r4)
            ni4.c r4 = com.tencent.mm.plugin.websearch.o1.f(r3)
            r4.getClass()
            java.lang.String r0 = r0.toString()
            com.tencent.mm.plugin.webview.model.k.f172928a = r0
            java.lang.String r4 = "isEnableAutoPlay websearch_white_list:%s"
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            com.tencent.mm.sdk.platformtools.m2.j(r2, r4, r0)
        L62:
            java.lang.String r0 = com.tencent.mm.plugin.webview.model.k.f172928a
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            java.lang.String r4 = r5.f172916e
            if (r0 != 0) goto L75
            java.lang.String r0 = com.tencent.mm.plugin.webview.model.k.f172928a
            boolean r0 = r4.startsWith(r0)
            if (r0 == 0) goto L75
            goto L8a
        L75:
            java.util.regex.Pattern r0 = com.tencent.mm.plugin.webview.model.k.f172929b
            if (r0 != 0) goto L80
            r0 = 0
            java.lang.String r4 = "autoPlayHostsPattern is null"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r4, r0)
            goto L8c
        L80:
            java.util.regex.Matcher r0 = r0.matcher(r4)
            boolean r0 = r0.find()
            if (r0 == 0) goto L8c
        L8a:
            r0 = r1
            goto L8d
        L8c:
            r0 = r3
        L8d:
            if (r0 == 0) goto L90
        L8f:
            r3 = r1
        L90:
            com.tencent.mm.plugin.webview.model.i r0 = new com.tencent.mm.plugin.webview.model.i
            r0.<init>(r5, r3)
            com.tencent.mm.ipcinvoker.w0.c(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.model.j.run():void");
    }
}
