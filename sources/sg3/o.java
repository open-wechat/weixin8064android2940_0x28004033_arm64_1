package sg3;

import android.view.View;
import com.tencent.mm.plugin.pwdgroup.ui.FacingCreateChatRoomAllInOneUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class o implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FacingCreateChatRoomAllInOneUI f356034d;

    public o(FacingCreateChatRoomAllInOneUI facingCreateChatRoomAllInOneUI) {
        this.f356034d = facingCreateChatRoomAllInOneUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/pwdgroup/ui/FacingCreateChatRoomAllInOneUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FacingCreateChatRoomAllInOneUI facingCreateChatRoomAllInOneUI = this.f356034d;
        facingCreateChatRoomAllInOneUI.f145554u = false;
        FacingCreateChatRoomAllInOneUI.K6(facingCreateChatRoomAllInOneUI, 1);
        ie0.a.h(this, "com/tencent/mm/plugin/pwdgroup/ui/FacingCreateChatRoomAllInOneUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
