package b45;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.transmit.SelectConversationUI;

/* loaded from: classes.dex */
public class r3 implements com.tencent.mm.ui.widget.dialog.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f12296a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SelectConversationUI f12297b;

    public r3(SelectConversationUI selectConversationUI, String str) {
        this.f12297b = selectConversationUI;
        this.f12296a = str;
    }

    @Override // com.tencent.mm.ui.widget.dialog.f
    public void a() {
        String str = this.f12296a;
        if (x8.K0(str)) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        intent.putExtra("showShare", false);
        oq4.l.j(this.f12297b.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
    }
}
