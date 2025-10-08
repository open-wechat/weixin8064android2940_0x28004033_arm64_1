package b45;

import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.transmit.SelectConversationUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class l4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectConversationUI f12189d;

    public l4(SelectConversationUI selectConversationUI) {
        this.f12189d = selectConversationUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/transmit/SelectConversationUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SelectConversationUI selectConversationUI = this.f12189d;
        if (selectConversationUI.f197650y1) {
            selectConversationUI.v7();
        } else {
            String stringExtra = selectConversationUI.getIntent().getStringExtra("Select_App_Id");
            if (selectConversationUI.f197633p1 && x8.K0(stringExtra)) {
                selectConversationUI.z7();
            } else {
                selectConversationUI.u7();
            }
        }
        ie0.a.h(this, "com/tencent/mm/ui/transmit/SelectConversationUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
