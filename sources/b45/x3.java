package b45;

import android.content.Intent;
import com.tencent.mm.ui.transmit.RetransmitPreviewUI;
import com.tencent.mm.ui.transmit.SelectConversationUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class x3 implements com.tencent.mm.ui.widget.dialog.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ rn0.q f12461a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SelectConversationUI f12462b;

    public x3(SelectConversationUI selectConversationUI, rn0.q qVar) {
        this.f12462b = selectConversationUI;
        this.f12461a = qVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.f
    public void a() {
        SelectConversationUI selectConversationUI = this.f12462b;
        Intent intent = new Intent(selectConversationUI.getContext(), (Class<?>) RetransmitPreviewUI.class);
        intent.putExtra("Retr_Msg_content", this.f12461a.f347423f);
        SelectConversationUI selectConversationUI2 = this.f12462b;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(selectConversationUI2, arrayList.toArray(), "com/tencent/mm/ui/transmit/SelectConversationUI$39", "onContentClick", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        selectConversationUI2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(selectConversationUI2, "com/tencent/mm/ui/transmit/SelectConversationUI$39", "onContentClick", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        tw4.f.h(selectConversationUI.getContext());
    }
}
