package kk4;

import android.webkit.ConsoleMessage;
import com.tencent.mm.plugin.webview.ui.tools.widget.MMWebViewWithJsApi;
import com.tencent.mm.plugin.webview.ui.tools.widget.o2;

/* loaded from: classes6.dex */
public class o extends o2 {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f291076e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(q qVar, MMWebViewWithJsApi mMWebViewWithJsApi) {
        super(mMWebViewWithJsApi);
        this.f291076e = qVar;
    }

    @Override // com.tencent.xweb.s0
    public boolean b(ConsoleMessage consoleMessage) {
        ec0.h hVar = this.f291076e.f291086h;
        if (hVar == null) {
            return false;
        }
        ((cm4.x) hVar).f(consoleMessage);
        return false;
    }
}
