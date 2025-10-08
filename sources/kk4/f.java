package kk4;

import com.tencent.mm.plugin.webview.core.f3;
import com.tencent.mm.plugin.webview.core.g3;
import com.tencent.mm.plugin.webview.ui.tools.game.GameChattingRoomWebViewUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.xweb.WebView;
import rd5.t0;

/* loaded from: classes6.dex */
public class f extends g3 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ GameChattingRoomWebViewUI f291046b;

    public f(GameChattingRoomWebViewUI gameChattingRoomWebViewUI) {
        this.f291046b = gameChattingRoomWebViewUI;
    }

    @Override // com.tencent.mm.plugin.webview.core.g3
    public f3 r(WebView webView, String str) {
        if (x8.K0(str)) {
            return new f3(false, false);
        }
        if (!str.toLowerCase().startsWith("weixin://jump/") && !str.toLowerCase().startsWith("weixin://scanqrcode/")) {
            return new f3(false, false);
        }
        ((t0) t0.f344539d).B(new e(this, str));
        return new f3(true, true);
    }
}
