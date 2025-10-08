package e45;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class u0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f218552d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x25.l0 f218553e;

    public u0(b1 b1Var, x25.l0 l0Var) {
        this.f218552d = b1Var;
        this.f218553e = l0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/transmit/uic/SelectTransmitUserReturnUIC$onCreate$1$2$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b1 b1Var = this.f218552d;
        b1Var.getClass();
        Intent intent = new Intent();
        intent.setClassName(b1Var.getActivity(), "com.tencent.mm.ui.contact.GroupCardSelectUI");
        intent.putExtra("group_select_type", true);
        intent.putExtra("group_select_need_result", true);
        x25.l0 l0Var = this.f218553e;
        if (l0Var.f419606h == 14) {
            intent.putExtra("group_multi_select", true);
            LinkedList linkedList = l0Var.f419610o;
            HashSet hashSet = new HashSet();
            hashSet.addAll(linkedList);
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(hashSet, 10));
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                arrayList2.add((String) it.next());
            }
            intent.putExtra("already_select_contact", ph5.n0.e0(arrayList2, ",", null, null, 0, null, null, 62, null));
            intent.putExtra("max_limit_num", l0Var.f419607i);
            b1Var.getActivity().startActivityForResult(intent, 4);
        } else {
            b1Var.getActivity().startActivityForResult(intent, 0);
        }
        ie0.a.h(this, "com/tencent/mm/ui/transmit/uic/SelectTransmitUserReturnUIC$onCreate$1$2$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
