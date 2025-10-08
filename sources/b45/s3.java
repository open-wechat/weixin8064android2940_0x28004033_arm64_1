package b45;

import android.content.Intent;
import com.tencent.mm.ui.transmit.SelectConversationUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class s3 implements com.tencent.mm.ui.widget.dialog.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SelectConversationUI f12327a;

    public s3(SelectConversationUI selectConversationUI) {
        this.f12327a = selectConversationUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.f
    public void a() {
        Intent intent = new Intent();
        SelectConversationUI selectConversationUI = this.f12327a;
        intent.setClassName(selectConversationUI.getContext(), "com.tencent.mm.ui.chatting.AppAttachNewDownloadUI");
        intent.putExtra("app_msg_id", selectConversationUI.G1);
        intent.putExtra("msg_talker", selectConversationUI.H1);
        intent.putExtra("app_show_share", false);
        SelectConversationUI selectConversationUI2 = this.f12327a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(selectConversationUI2, arrayList.toArray(), "com/tencent/mm/ui/transmit/SelectConversationUI$34", "onContentClick", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        selectConversationUI2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(selectConversationUI2, "com/tencent/mm/ui/transmit/SelectConversationUI$34", "onContentClick", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
