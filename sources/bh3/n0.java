package bh3;

import android.content.Intent;
import android.webkit.ConsoleMessage;
import com.tencent.mm.plugin.qqmail.ui.ComposeUI;
import com.tencent.mm.plugin.qqmail.ui.MailImageDownloadUI;
import com.tencent.mm.storage.i8;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class n0 extends com.tencent.xweb.s0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ComposeUI f16056a;

    public n0(ComposeUI composeUI, a0 a0Var) {
        this.f16056a = composeUI;
    }

    @Override // com.tencent.xweb.s0
    public boolean b(ConsoleMessage consoleMessage) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mail.ComposeUI", "console, consoleMessage: %s", consoleMessage);
        String strAa = ((xb0.f4) ((yb0.l3) bv4.n0.c(yb0.l3.class))).aa(consoleMessage != null ? consoleMessage.message() : null);
        ComposeUI composeUI = this.f16056a;
        if (strAa.startsWith(composeUI.V)) {
            composeUI.hideVKB();
            try {
                String[] strArrSplit = URLDecoder.decode(strAa.substring(composeUI.V.length()), ProtocolPackage.ServerEncoding).split("@@");
                String[] strArrSplit2 = strArrSplit[0].split(":");
                String str = strArrSplit2[0];
                String str2 = strArrSplit2[1];
                String str3 = strArrSplit2[2];
                String str4 = strArrSplit2[3];
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mail.ComposeUI", "img onclick, thumbFileName: %s, src: %s, msgLocalId: %s, msgSvrId: %s, msgTalker: %s", str, strArrSplit[1], str2, str3, str4);
                i8 i8VarCh = sn0.g0.ch(str4, Integer.valueOf(str2).intValue());
                Intent intent = new Intent(composeUI, (Class<?>) MailImageDownloadUI.class);
                intent.putExtra("img_msg_id", i8VarCh.getMsgId());
                intent.putExtra("img_server_id", i8VarCh.P0());
                intent.putExtra("img_download_compress_type", 0);
                intent.putExtra("img_download_username", i8VarCh.V0());
                ComposeUI composeUI2 = this.f16056a;
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(composeUI2, arrayList.toArray(), "com/tencent/mm/plugin/qqmail/ui/ComposeUI$ContentChromeClient", "onConsoleMessage", "(Landroid/webkit/ConsoleMessage;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                composeUI2.startActivity((Intent) arrayList.get(0));
                ie0.a.f(composeUI2, "com/tencent/mm/plugin/qqmail/ui/ComposeUI$ContentChromeClient", "onConsoleMessage", "(Landroid/webkit/ConsoleMessage;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                return true;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Mail.ComposeUI", "consoleMessage IMG_ONCLICK, ex = %s", e16.getMessage());
            }
        } else {
            if (strAa.startsWith(composeUI.U)) {
                try {
                    composeUI.Q = URLDecoder.decode(strAa.substring(composeUI.U.length()), ProtocolPackage.ServerEncoding);
                } catch (Exception e17) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Mail.ComposeUI", "consoleMessage GET_MAIL_CONTENT, ex = %s", e17.getMessage());
                }
                composeUI.getClass();
                return true;
            }
            if (strAa.startsWith(composeUI.T)) {
                ((HashMap) composeUI.P).clear();
                try {
                    for (String str5 : URLDecoder.decode(strAa.substring(composeUI.T.length()), ProtocolPackage.ServerEncoding).split("&&")) {
                        String[] strArrSplit3 = str5.split("@@");
                        if (strArrSplit3.length >= 2) {
                            String str6 = strArrSplit3[0];
                            String strReplaceFirst = strArrSplit3[1];
                            if (strReplaceFirst.startsWith("file://")) {
                                strReplaceFirst = strReplaceFirst.replaceFirst("file://", "");
                            }
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mail.ComposeUI", "put msgImgInfoMap, fileName: %s, path: %s", str6, strReplaceFirst);
                            ((HashMap) composeUI.P).put(str6, strReplaceFirst);
                        }
                    }
                    composeUI.getClass();
                    return true;
                } catch (Exception e18) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Mail.ComposeUI", "consoleMessage GET_IMG_INFO, ex = %s", e18.getMessage());
                    return true;
                }
            }
        }
        return false;
    }
}
