package um;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.sdk.platformtools.i9;
import com.tencent.mm.storage.d3;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class b0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f374165d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x25.l0 f374166e;

    public b0(f0 f0Var, x25.l0 l0Var) {
        this.f374165d = f0Var;
        this.f374166e = l0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatroom/ui/uic/SelectOpenImChatRoomAddMemberHeaderUIC$onCreate$1$1$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i9 i9Var = i9.ContactWeCom;
        f0 f0Var = this.f374165d;
        if (i9Var.k(f0Var.getActivity(), null)) {
            Intent intent = new Intent(f0Var.getActivity().getIntent());
            intent.removeExtra("titile");
            intent.putExtra("openim_appid", "3552365301");
            ArrayList arrayList2 = new ArrayList();
            Iterator it = this.f374166e.f419610o.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (d3.d4(str)) {
                    arrayList2.add(str);
                }
            }
            intent.putExtra("already_select_contact", ph5.n0.e0(arrayList2, ",", null, null, 0, null, null, 62, null));
            oq4.l.v(f0Var.getActivity(), ".ui.contact.OpenIMSelectContactUI", intent, 5);
        }
        ie0.a.h(this, "com/tencent/mm/chatroom/ui/uic/SelectOpenImChatRoomAddMemberHeaderUIC$onCreate$1$1$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
