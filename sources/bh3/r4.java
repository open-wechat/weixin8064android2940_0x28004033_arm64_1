package bh3;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.ViewParent;
import com.tencent.mm.plugin.qqmail.ui.ComposeUI;
import com.tencent.mm.plugin.qqmail.ui.ReadMailUI;
import com.tencent.mm.plugin.webview.ui.tools.widget.MailMMWebView;
import com.tencent.mm.ui.widget.MMWebView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class r4 implements com.tencent.mm.plugin.webview.ui.tools.widget.x1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ReadMailUI f16102a;

    public r4(ReadMailUI readMailUI) {
        this.f16102a = readMailUI;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.x1
    public void a(MMWebView mMWebView, String str) {
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.x1
    public boolean b(Bundle bundle) {
        return false;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.x1
    public boolean c(String str) {
        ReadMailUI readMailUI = this.f16102a;
        if (str != null && str.startsWith("mailto:")) {
            String strReplace = str.trim().replace("mailto:", "");
            Intent intent = new Intent(readMailUI, (Class<?>) ComposeUI.class);
            intent.putExtra("composeType", 4);
            intent.putExtra("toList", new String[]{strReplace + " " + strReplace});
            ReadMailUI readMailUI2 = this.f16102a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(readMailUI2, arrayList.toArray(), "com/tencent/mm/plugin/qqmail/ui/ReadMailUI$9", "handleUrlLoading", "(Ljava/lang/String;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            readMailUI2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(readMailUI2, "com/tencent/mm/plugin/qqmail/ui/ReadMailUI$9", "handleUrlLoading", "(Ljava/lang/String;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else {
            if (str == null || !str.startsWith("tel:")) {
                if (str != null && !str.startsWith("data:")) {
                    ViewParent viewParent = readMailUI.f145714h;
                    if (((MailMMWebView) ((com.tencent.mm.plugin.webview.ui.tools.widget.d2) viewParent)).H) {
                        ((MailMMWebView) ((com.tencent.mm.plugin.webview.ui.tools.widget.d2) viewParent)).H = false;
                        return true;
                    }
                    if (str.startsWith("http")) {
                        Intent intent2 = new Intent();
                        intent2.putExtra("rawUrl", str);
                        intent2.putExtra("geta8key_scene", 16);
                        oq4.l.j(readMailUI, "webview", ".ui.tools.WebViewUI", intent2, null);
                    }
                }
                return false;
            }
            Intent intent3 = new Intent("android.intent.action.DIAL", Uri.parse(str));
            intent3.addFlags(268435456);
            ReadMailUI readMailUI3 = this.f16102a;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent3);
            Collections.reverse(arrayList2);
            ie0.a.d(readMailUI3, arrayList2.toArray(), "com/tencent/mm/plugin/qqmail/ui/ReadMailUI$9", "handleUrlLoading", "(Ljava/lang/String;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            readMailUI3.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(readMailUI3, "com/tencent/mm/plugin/qqmail/ui/ReadMailUI$9", "handleUrlLoading", "(Ljava/lang/String;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.w1
    public boolean callback(int i16, Bundle bundle) {
        return false;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.x1
    public void d(MMWebView mMWebView, String str) {
        mMWebView.evaluateJavascript("javascript:var meta = document.createElement(\"meta\");meta.name=\"viewport\";meta.id=\"viewport\";meta.content=\"initial-scale=1,user-scalable=yes,maximum-scale=3.0\";document.head.appendChild(meta);", null);
        mMWebView.evaluateJavascript("javascript:" + ReadMailUI.P, null);
        mMWebView.evaluateJavascript("javascript:" + ReadMailUI.Q, null);
        mMWebView.evaluateJavascript("javascript:" + ReadMailUI.R, null);
        ReadMailUI readMailUI = this.f16102a;
        new com.tencent.mm.sdk.platformtools.q3(readMailUI.getMainLooper()).postDelayed(new p4(this), 200L);
        new com.tencent.mm.sdk.platformtools.q3(readMailUI.getMainLooper()).postDelayed(new q4(this), 400L);
    }
}
