package i45;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.sdk.platformtools.i9;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.contact.OpenIMSelectContactUI;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class e0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f266889d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x25.l0 f266890e;

    public e0(i0 i0Var, x25.l0 l0Var) {
        this.f266889d = i0Var;
        this.f266890e = l0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/uic/PlusMenuCreateChatRoomUIC$onCreate$1$1$4$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i9 i9Var = i9.ContactWeCom;
        i0 i0Var = this.f266889d;
        if (i9Var.k(i0Var.getActivity(), null)) {
            Intent intent = new Intent(i0Var.getActivity().getIntent());
            intent.removeExtra("titile");
            intent.putExtra("openim_appid", "3552365301");
            intent.putExtra("open_half_screen", true);
            ArrayList arrayList2 = new ArrayList();
            Iterator it = this.f266890e.f419610o.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (d3.d4(str)) {
                    arrayList2.add(str);
                }
            }
            intent.putExtra("already_select_contact", ph5.n0.e0(arrayList2, ",", null, null, 0, null, null, 62, null));
            j15.c cVar = new j15.c();
            cVar.d(intent);
            cVar.f276078a.f276079a = i0Var.getActivity();
            cVar.a(OpenIMSelectContactUI.class.getName());
            cVar.g(5);
        }
        ie0.a.h(this, "com/tencent/mm/ui/uic/PlusMenuCreateChatRoomUIC$onCreate$1$1$4$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
