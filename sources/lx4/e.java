package lx4;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.sdk.platformtools.i9;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.contact.OpenIMSelectContactUI;
import java.util.ArrayList;
import java.util.Iterator;
import ph5.n0;
import x25.l0;

/* loaded from: classes.dex */
public final class e implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f301295d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l0 f301296e;

    public e(i iVar, l0 l0Var) {
        this.f301295d = iVar;
        this.f301296e = l0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/component/uic/SelectSendCardUIC$onCreate$1$2$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i9 i9Var = i9.ContactWeCom;
        i iVar = this.f301295d;
        if (i9Var.k(iVar.getActivity(), null)) {
            Intent intent = new Intent(iVar.getActivity().getIntent());
            intent.setClass(iVar.getActivity(), OpenIMSelectContactUI.class);
            intent.removeExtra("titile");
            intent.putExtra("openim_appid", "3552365301");
            ArrayList arrayList2 = new ArrayList();
            Iterator it = this.f301296e.f419610o.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (d3.d4(str)) {
                    arrayList2.add(str);
                }
            }
            intent.putExtra("already_select_contact", n0.e0(arrayList2, ",", null, null, 0, null, null, 62, null));
            iVar.getActivity().startActivityForResult(intent, 5);
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/component/uic/SelectSendCardUIC$onCreate$1$2$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
