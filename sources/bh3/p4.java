package bh3;

import com.tencent.mm.plugin.webview.ui.tools.widget.MailMMWebView;

/* loaded from: classes6.dex */
public class p4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ r4 f16080d;

    public p4(r4 r4Var) {
        this.f16080d = r4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        r4 r4Var = this.f16080d;
        r4Var.f16102a.f145714h.getSettings().H(true);
        r4Var.f16102a.f145714h.getSettings().N(true);
        r4Var.f16102a.f145714h.getSettings().r(true);
        ((MailMMWebView) ((com.tencent.mm.plugin.webview.ui.tools.widget.d2) r4Var.f16102a.f145714h)).V0();
        ((MailMMWebView) ((com.tencent.mm.plugin.webview.ui.tools.widget.d2) r4Var.f16102a.f145714h)).U0();
    }
}
