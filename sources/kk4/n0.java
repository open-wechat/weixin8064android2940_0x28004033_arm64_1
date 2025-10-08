package kk4;

import android.webkit.ConsoleMessage;
import com.tencent.mm.plugin.webview.ui.tools.game.GameWebViewUI;
import com.tencent.mm.plugin.webview.ui.tools.mc;

/* loaded from: classes6.dex */
public class n0 extends mc {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameWebViewUI f291075d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(GameWebViewUI gameWebViewUI) {
        super(gameWebViewUI);
        this.f291075d = gameWebViewUI;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.mc, com.tencent.xweb.s0
    public boolean b(ConsoleMessage consoleMessage) {
        ec0.h hVar = this.f291075d.f174724s3;
        if (hVar != null) {
            ((cm4.x) hVar).f(consoleMessage);
        }
        super.b(consoleMessage);
        return false;
    }
}
