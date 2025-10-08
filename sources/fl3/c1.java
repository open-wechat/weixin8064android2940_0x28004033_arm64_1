package fl3;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerDemoSelectContactUI;
import com.tencent.mm.ui.halfscreen.custom.SelectChatroomHalfScreenDialogFragment;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class c1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RepairerDemoSelectContactUI f231329d;

    public c1(RepairerDemoSelectContactUI repairerDemoSelectContactUI) {
        this.f231329d = repairerDemoSelectContactUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/demo/RepairerDemoSelectContactUI$onCreate$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        RepairerDemoSelectContactUI repairerDemoSelectContactUI = this.f231329d;
        intent.setClassName(repairerDemoSelectContactUI.getContext(), "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
        intent.putExtra("titile", "\u9009\u62e9\u7fa4\u804a");
        intent.putExtra("key_confirm_menu_name", repairerDemoSelectContactUI.getContext().getString(R.string.x1));
        intent.putExtra("CONTACT_INFO_UI_SOURCE", 82);
        intent.putExtra("KBlockOpenImFav", true);
        intent.putExtra("key_filter_associate_chat_room", true);
        intent.putExtra("min_limit_num", 1);
        intent.putExtra("max_limit_num", 3);
        j15.c cVar = new j15.c();
        cVar.f276078a.f276079a = repairerDemoSelectContactUI.getContext();
        cVar.d(intent);
        cVar.a("com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
        cVar.b(SelectChatroomHalfScreenDialogFragment.class);
        cVar.h(b1.f231322a);
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/demo/RepairerDemoSelectContactUI$onCreate$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
