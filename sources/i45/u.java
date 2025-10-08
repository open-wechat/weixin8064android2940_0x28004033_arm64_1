package i45;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class u implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f266945d;

    public u(i0 i0Var) {
        this.f266945d = i0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/uic/PlusMenuCreateChatRoomUIC$onCreate$1$1$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i0 i0Var = this.f266945d;
        i0Var.getClass();
        Intent intent = new Intent();
        intent.setClassName(i0Var.getActivity(), "com.tencent.mm.ui.contact.GroupCardSelectUI");
        intent.putExtra("group_select_type", true);
        intent.putExtra("grou_order_by_conversation_time", true);
        AppCompatActivity activity = i0Var.getActivity();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(activity, arrayList2.toArray(), "com/tencent/mm/ui/uic/PlusMenuCreateChatRoomUIC", "onGroupCardClick", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(activity, "com/tencent/mm/ui/uic/PlusMenuCreateChatRoomUIC", "onGroupCardClick", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/ui/uic/PlusMenuCreateChatRoomUIC$onCreate$1$1$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
