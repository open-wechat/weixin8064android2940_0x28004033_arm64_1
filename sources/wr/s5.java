package wr;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.app.n7;
import com.tencent.mm.autogen.events.StartWebViewEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.x8;
import dl.qx;

/* loaded from: classes7.dex */
public class s5 extends com.tencent.mm.sdk.event.n {
    public s5() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        n7 n7Var = n7.f50963f;
        qx qxVar = ((StartWebViewEvent) iEvent).f52202g;
        Context context = qxVar.f213959b;
        String str = qxVar.f213958a;
        if (context == null || x8.K0(str)) {
            return false;
        }
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
        return false;
    }
}
