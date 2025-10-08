package bh3;

import com.tencent.mm.plugin.webview.ui.tools.widget.MailMMWebView;

/* loaded from: classes6.dex */
public class q4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ r4 f16097d;

    public q4(r4 r4Var) {
        this.f16097d = r4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        r4 r4Var = this.f16097d;
        int contentHeight = (int) (r4Var.f16102a.f145714h.getContentHeight() * r4Var.f16102a.f145714h.getScale());
        r4Var.f16102a.f145714h.getContentHeight();
        r4Var.f16102a.f145714h.getHeight();
        r4Var.f16102a.f145714h.getScale();
        if (Math.abs(contentHeight - r4Var.f16102a.f145714h.getHeight()) < 10) {
            ((MailMMWebView) ((com.tencent.mm.plugin.webview.ui.tools.widget.d2) r4Var.f16102a.f145714h)).T0(true);
        }
    }
}
