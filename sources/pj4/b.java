package pj4;

import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import oy1.e;
import ph5.c0;

/* loaded from: classes6.dex */
public final class b {

    /* renamed from: a */
    public final WebViewUI f327792a;

    /* renamed from: b */
    public final AppCompatActivity f327793b;

    /* renamed from: c */
    public final ArrayList f327794c;

    public b(WebViewUI webViewUI) {
        o.g(webViewUI, "webViewUI");
        this.f327792a = webViewUI;
        this.f327793b = webViewUI.getContext();
        this.f327794c = c0.d("tenpay.com", "pay.weixin.qq.com", "payapp.weixin.qq.com", "wx.tenpay.com", "support.weixin.qq.com", "action.weixin.qq.com", "log.weixin.qq.com", "api.mch.weixin.qq.com", "act.weixin.qq.com", "res.wx.qq.com", "res2.wx.qq.com", "pingjs.qq.com", "badjs.weixinbridge.com", "mmbiz.qpic.cn", "wx.qlogo.cn", "wx.gtimg.com", "weixin110.qq.com", "security.wechat.com", "shminorshort.weixin.qq.com", "kf.qq.com", "act.wechatpay.cn", "gtimg.wechatpay.cn", "tenpay.wechatpay.cn", "reswx.wechatpay.cn", "pay.wechatpay.cn", "payapp.wechatpay.cn", "reswx2.wechatpay.cn");
        String strFa = ((e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_webview_fts_quick_h5_domain_block_list_1, "", true);
        o.d(strFa);
        for (String str : wk5.n0.b0(strFa, new String[]{";"}, false, 0, 6, null)) {
            if (str.length() > 0) {
                ArrayList arrayList = this.f327794c;
                if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
            }
        }
        m2.j("MicroMsg.WebViewFtsQuickHelper", "block domain list: ".concat(ph5.n0.e0(this.f327794c, ", ", null, null, 0, null, null, 62, null)), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a(boolean r9, java.lang.String r10) {
        /*
            r8 = this;
            java.lang.String r0 = "url"
            kotlin.jvm.internal.o.g(r10, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "showEntry, isShow "
            r0.<init>(r1)
            r0.append(r9)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "MicroMsg.WebViewFtsQuickHelper"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            android.net.Uri r10 = android.net.Uri.parse(r10)
            java.lang.String r10 = r10.getHost()
            r0 = 1
            r3 = 0
            if (r10 == 0) goto L30
            int r4 = r10.length()
            if (r4 != 0) goto L2e
            goto L30
        L2e:
            r4 = r3
            goto L31
        L30:
            r4 = r0
        L31:
            if (r4 == 0) goto L3a
            java.lang.String r10 = "host is empty!"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r10, r2)
        L38:
            r10 = r3
            goto L73
        L3a:
            java.util.ArrayList r4 = r8.f327794c
            java.util.Iterator r4 = r4.iterator()
        L40:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L6d
            java.lang.Object r5 = r4.next()
            java.lang.String r5 = (java.lang.String) r5
            boolean r6 = kotlin.jvm.internal.o.b(r10, r5)
            if (r6 != 0) goto L67
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "."
            r6.<init>(r7)
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            r6 = 2
            boolean r5 = wk5.i0.m(r10, r5, r3, r6, r2)
            if (r5 == 0) goto L40
        L67:
            java.lang.String r10 = "in block list, false!"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r10, r2)
            goto L38
        L6d:
            java.lang.String r10 = "canShowFtsQuickEntry yes!"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r10, r2)
            r10 = r0
        L73:
            if (r9 == 0) goto L78
            if (r10 == 0) goto L78
            goto L79
        L78:
            r0 = r3
        L79:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "showEntry, finalRes "
            r9.<init>(r10)
            r9.append(r0)
            java.lang.String r9 = r9.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r9, r2)
            com.tencent.mm.plugin.webview.ui.tools.WebViewUI r9 = r8.f327792a
            java.lang.String r10 = "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity"
            kotlin.jvm.internal.o.e(r9, r10)
            com.tencent.mm.ui.y9 r9 = r9.getController()
            r10 = 101(0x65, float:1.42E-43)
            r9.L0(r3, r10, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: pj4.b.a(boolean, java.lang.String):boolean");
    }
}
