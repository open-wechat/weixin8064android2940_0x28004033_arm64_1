package i05;

import android.view.View;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.contact.privacy.CommonSelectChatRoomUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class d implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CommonSelectChatRoomUI f266020d;

    public d(CommonSelectChatRoomUI commonSelectChatRoomUI) {
        this.f266020d = commonSelectChatRoomUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/privacy/CommonSelectChatRoomUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getTag() != null && (view.getTag() instanceof d3)) {
            CommonSelectChatRoomUI.n7(this.f266020d, (d3) view.getTag());
        }
        ie0.a.h(this, "com/tencent/mm/ui/contact/privacy/CommonSelectChatRoomUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
