package b45;

import android.content.Intent;
import com.tencent.mm.ui.transmit.SelectConversationUI;

/* loaded from: classes7.dex */
public class t2 implements com.tencent.mm.ui.widget.dialog.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f12347a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SelectConversationUI f12348b;

    public t2(SelectConversationUI selectConversationUI, String str) {
        this.f12348b = selectConversationUI;
        this.f12347a = str;
    }

    @Override // com.tencent.mm.ui.widget.dialog.f
    public void a() {
        SelectConversationUI selectConversationUI = this.f12348b;
        if (selectConversationUI.F1 == 4) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("rawUrl", this.f12347a);
        intent.putExtra("hide_option_menu", true);
        oq4.l.j(selectConversationUI.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
    }
}
