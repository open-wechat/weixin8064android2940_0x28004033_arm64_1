package ce2;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveVisitorWhiteListUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveWhiteListUI;
import com.tencent.mm.ui.tc;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.df1;
import wq4.s62;

/* loaded from: classes.dex */
public final class m implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f23206d;

    public m(t tVar) {
        this.f23206d = tVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList;
        LinkedList list;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(view);
        Object[] array = arrayList2.toArray();
        arrayList2.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/viewmodel/state/FinderLiveChargeWhiteListUIC$initLayout$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t tVar = this.f23206d;
        if (tVar.B.size() > 0) {
            tVar.getClass();
            Intent intent = new Intent(tVar.getActivity(), (Class<?>) FinderLiveWhiteListUI.class);
            LinkedList linkedList = tVar.B;
            ArrayList arrayList3 = new ArrayList(ph5.d0.q(linkedList, 10));
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                arrayList3.add(((df1) it.next()).toByteArray());
            }
            intent.putExtra("KEY_PARAMS_WHITE_LIST", arrayList3);
            s62 s62Var = (s62) tVar.C.getCustom(2);
            if (s62Var == null || (list = s62Var.getList(3)) == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(ph5.d0.q(list, 10));
                Iterator it5 = list.iterator();
                while (it5.hasNext()) {
                    arrayList.add(((df1) it5.next()).toByteArray());
                }
            }
            intent.putExtra("KEY_PARAMS_CHOOSE_WHITE_LIST", arrayList instanceof Serializable ? arrayList : null);
            AppCompatActivity activity = tVar.getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.ui.FinderLiveVisitorWhiteListUI");
            ((tc) ((FinderLiveVisitorWhiteListUI) activity).startActivityForResult(intent)).f196675a = new h(tVar);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/viewmodel/state/FinderLiveChargeWhiteListUIC$initLayout$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
