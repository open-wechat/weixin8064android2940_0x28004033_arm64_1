package bh3;

import android.webkit.ConsoleMessage;
import com.tencent.mm.plugin.qqmail.ui.MailWebViewUI;

/* loaded from: classes6.dex */
public class z2 extends com.tencent.xweb.s0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MailWebViewUI f16170a;

    public z2(MailWebViewUI mailWebViewUI) {
        this.f16170a = mailWebViewUI;
    }

    @Override // com.tencent.xweb.s0
    public boolean b(ConsoleMessage consoleMessage) {
        String strAa = ((xb0.f4) ((yb0.l3) bv4.n0.c(yb0.l3.class))).aa(consoleMessage != null ? consoleMessage.message() : null);
        if (!strAa.startsWith("weixin://private/getcontentwidth/")) {
            return false;
        }
        MailWebViewUI.K6(this.f16170a, strAa);
        return true;
    }
}
