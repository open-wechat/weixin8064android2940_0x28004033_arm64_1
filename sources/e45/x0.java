package e45;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.sdk.platformtools.i9;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.contact.OpenIMSelectContactUI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class x0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f218560d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x25.l0 f218561e;

    public x0(b1 b1Var, x25.l0 l0Var) {
        this.f218560d = b1Var;
        this.f218561e = l0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/transmit/uic/SelectTransmitUserReturnUIC$onCreate$1$2$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i9 i9Var = i9.ContactWeCom;
        b1 b1Var = this.f218560d;
        if (i9Var.k(b1Var.getActivity(), null)) {
            Intent intent = new Intent(b1Var.getActivity().getIntent());
            intent.setClass(b1Var.getActivity(), OpenIMSelectContactUI.class);
            x25.l0 l0Var = this.f218561e;
            intent.putExtra("max_limit_num", l0Var.f419607i);
            intent.removeExtra("titile");
            intent.putExtra("openim_appid", "3552365301");
            ArrayList arrayList2 = new ArrayList();
            LinkedList linkedList = l0Var.f419610o;
            kotlin.jvm.internal.o.d(linkedList);
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (d3.d4(str)) {
                    arrayList2.add(str);
                }
            }
            intent.putExtra("AlreadySelectOtherUserCount", linkedList.size() - arrayList2.size());
            intent.putExtra("already_select_contact", ph5.n0.e0(arrayList2, ",", null, null, 0, null, null, 62, null));
            b1Var.getActivity().startActivityForResult(intent, 5);
        }
        ie0.a.h(this, "com/tencent/mm/ui/transmit/uic/SelectTransmitUserReturnUIC$onCreate$1$2$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
