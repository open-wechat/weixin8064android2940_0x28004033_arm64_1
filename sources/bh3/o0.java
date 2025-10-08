package bh3;

import android.content.Intent;
import android.graphics.Bitmap;
import com.tencent.mm.plugin.qqmail.ui.ComposeUI;
import com.tencent.mm.plugin.qqmail.ui.MailImageDownloadUI;
import com.tencent.mm.pluginsdk.ui.tools.q8;
import com.tencent.mm.pluginsdk.ui.tools.r8;
import com.tencent.mm.pluginsdk.ui.tools.z8;
import com.tencent.mm.sdk.platformtools.m6;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import com.tencent.xweb.WebView;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class o0 extends com.tencent.xweb.h1 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f16063a = false;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ComposeUI f16064b;

    public o0(ComposeUI composeUI, a0 a0Var) {
        this.f16064b = composeUI;
    }

    @Override // com.tencent.xweb.h1
    public boolean C(WebView webView, String str) {
        ComposeUI composeUI = this.f16064b;
        if (str.startsWith(composeUI.V)) {
            composeUI.hideVKB();
            try {
                String[] strArrSplit = URLDecoder.decode(str.substring(composeUI.V.length()), ProtocolPackage.ServerEncoding).split("@@");
                String[] strArrSplit2 = strArrSplit[0].split(":");
                String str2 = strArrSplit2[0];
                String str3 = strArrSplit2[1];
                String str4 = strArrSplit2[2];
                String str5 = strArrSplit2[3];
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mail.ComposeUI", "img onclick, thumbFileName: %s, src: %s, msgLocalId: %s, msgSvrId: %s, msgTalker: %s", str2, strArrSplit[1], str3, str4, str5);
                i8 i8VarCh = sn0.g0.ch(str5, Integer.valueOf(str3).intValue());
                Intent intent = new Intent(composeUI, (Class<?>) MailImageDownloadUI.class);
                intent.putExtra("img_msg_id", i8VarCh.getMsgId());
                intent.putExtra("img_server_id", i8VarCh.P0());
                intent.putExtra("img_download_compress_type", 0);
                intent.putExtra("img_download_username", i8VarCh.V0());
                ComposeUI composeUI2 = this.f16064b;
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(composeUI2, arrayList.toArray(), "com/tencent/mm/plugin/qqmail/ui/ComposeUI$ContentClient", "shouldOverrideUrlLoading", "(Lcom/tencent/xweb/WebView;Ljava/lang/String;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                composeUI2.startActivity((Intent) arrayList.get(0));
                ie0.a.f(composeUI2, "com/tencent/mm/plugin/qqmail/ui/ComposeUI$ContentClient", "shouldOverrideUrlLoading", "(Lcom/tencent/xweb/WebView;Ljava/lang/String;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                return true;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Mail.ComposeUI", "shouldOverrideUrlLoading IMG_ONCLICK, ex = %s", e16.getMessage());
            }
        } else {
            if (str.startsWith(composeUI.U)) {
                try {
                    composeUI.Q = URLDecoder.decode(str.substring(composeUI.U.length()), ProtocolPackage.ServerEncoding);
                } catch (Exception e17) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Mail.ComposeUI", "shouldOverrideUrlLoading GET_MAIL_CONTENT, ex = %s", e17.getMessage());
                }
                composeUI.getClass();
                return true;
            }
            if (str.startsWith(composeUI.T)) {
                ((HashMap) composeUI.P).clear();
                try {
                    for (String str6 : URLDecoder.decode(str.substring(composeUI.T.length()), ProtocolPackage.ServerEncoding).split("&&")) {
                        String[] strArrSplit3 = str6.split("@@");
                        if (strArrSplit3.length >= 2) {
                            String str7 = strArrSplit3[0];
                            String strReplaceFirst = strArrSplit3[1];
                            if (strReplaceFirst.startsWith("file://")) {
                                strReplaceFirst = strReplaceFirst.replaceFirst("file://", "");
                            }
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mail.ComposeUI", "put msgImgInfoMap, fileName: %s, path: %s", str7, strReplaceFirst);
                            ((HashMap) composeUI.P).put(str7, strReplaceFirst);
                        }
                    }
                    composeUI.getClass();
                    return true;
                } catch (Exception e18) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Mail.ComposeUI", "shouldOverrideUrlLoading GET_IMG_INFO, ex = %s", e18.getMessage());
                }
            }
        }
        return true;
    }

    @Override // com.tencent.xweb.h1
    public void o(WebView webView, String str) {
        if (this.f16063a) {
            return;
        }
        this.f16063a = true;
        yb0.l3 l3Var = (yb0.l3) bv4.n0.c(yb0.l3.class);
        ComposeUI composeUI = this.f16064b;
        MMWebView mMWebView = composeUI.f145637x;
        String str2 = composeUI.U;
        String str3 = composeUI.f145618J;
        ((xb0.f4) l3Var).getClass();
        z8.i(mMWebView, str2, str3, true);
        if (composeUI.getIntent().getBooleanExtra("mail_edit_mode", false)) {
            yb0.l3 l3Var2 = (yb0.l3) bv4.n0.c(yb0.l3.class);
            MMWebView mMWebView2 = composeUI.f145637x;
            String str4 = composeUI.T;
            String str5 = composeUI.I;
            ((xb0.f4) l3Var2).getClass();
            z8.i(mMWebView2, str4, str5, true);
        }
    }

    @Override // com.tencent.xweb.h1
    public void p(WebView webView, String str, Bitmap bitmap) {
        ComposeUI composeUI = this.f16064b;
        if (composeUI.W) {
            return;
        }
        yb0.l3 l3Var = (yb0.l3) bv4.n0.c(yb0.l3.class);
        MMWebView mMWebView = composeUI.f145637x;
        ((xb0.f4) l3Var).getClass();
        m6 m6Var = z8.f181549a;
        if (mMWebView != null) {
            com.tencent.mm.sdk.platformtools.x3.h(new r8(new q8(mMWebView)));
        }
        composeUI.W = true;
    }
}
