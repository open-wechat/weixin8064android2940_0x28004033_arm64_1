package b45;

import android.content.Intent;
import com.tencent.mm.ui.transmit.SelectConversationUI;

/* loaded from: classes7.dex */
public class e4 implements com.tencent.mm.ui.widget.dialog.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f12066a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SelectConversationUI f12067b;

    public e4(SelectConversationUI selectConversationUI, String str) {
        this.f12067b = selectConversationUI;
        this.f12066a = str;
    }

    @Override // com.tencent.mm.ui.widget.dialog.f
    public void a() {
        SelectConversationUI selectConversationUI = this.f12067b;
        if (selectConversationUI.F1 == 4) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("rawUrl", this.f12066a);
        intent.putExtra("showShare", false);
        oq4.l.j(selectConversationUI.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
    }
}
