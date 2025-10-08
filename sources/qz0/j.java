package qz0;

import android.webkit.ConsoleMessage;
import com.tencent.mm.plugin.account.bind.ui.BindGoogleContactUI;

/* loaded from: classes6.dex */
public class j extends com.tencent.xweb.s0 {

    /* renamed from: a */
    public final /* synthetic */ BindGoogleContactUI f341050a;

    public j(BindGoogleContactUI bindGoogleContactUI) {
        this.f341050a = bindGoogleContactUI;
    }

    @Override // com.tencent.xweb.s0
    public boolean b(ConsoleMessage consoleMessage) {
        String strAa = ((xb0.f4) ((yb0.l3) bv4.n0.c(yb0.l3.class))).aa(consoleMessage != null ? consoleMessage.message() : null);
        if (!strAa.toLowerCase().startsWith("weixin://private/googlegetcode")) {
            return false;
        }
        int i16 = BindGoogleContactUI.f68702t;
        BindGoogleContactUI bindGoogleContactUI = this.f341050a;
        bindGoogleContactUI.getClass();
        String strSubstring = strAa.substring(30);
        bindGoogleContactUI.O6();
        new q(bindGoogleContactUI, strSubstring).execute(new Void[0]);
        return true;
    }
}
