package com.tencent.mm.plugin.multitalk.ui;

import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.ui.contact.o4;
import java.util.ArrayList;
import java.util.Collections;
import k83.q5;
import nt0.w1;

/* loaded from: classes7.dex */
public class v implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ MultiTalkSelectContactUI f141496d;

    public v(MultiTalkSelectContactUI multiTalkSelectContactUI) {
        this.f141496d = multiTalkSelectContactUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/multitalk/ui/MultiTalkSelectContactUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view instanceof ImageView) {
            String str = (String) view.getTag();
            MultiTalkSelectContactUI multiTalkSelectContactUI = this.f141496d;
            o4 o4VarS6 = multiTalkSelectContactUI.S6();
            if (w1.s().equals(str)) {
                ie0.a.h(this, "com/tencent/mm/plugin/multitalk/ui/MultiTalkSelectContactUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            multiTalkSelectContactUI.P6();
            if (multiTalkSelectContactUI.G.contains(str)) {
                if (multiTalkSelectContactUI.I) {
                    multiTalkSelectContactUI.f141441J.b(str);
                }
                multiTalkSelectContactUI.G.remove(str);
                multiTalkSelectContactUI.H.remove(str);
            }
            ((q5) multiTalkSelectContactUI.K.getAdapter()).y(multiTalkSelectContactUI.H, multiTalkSelectContactUI.P);
            RecyclerView recyclerView = multiTalkSelectContactUI.K;
            int itemCount = recyclerView.getAdapter().getItemCount() - 1;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(itemCount));
            Collections.reverse(arrayList2);
            ie0.a.d(recyclerView, arrayList2.toArray(), "com/tencent/mm/plugin/multitalk/ui/MultiTalkSelectContactUI$2", "onClick", "(Landroid/view/View;)V", "Undefined", "scrollToPosition", "(I)V");
            recyclerView.Z0(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(recyclerView, "com/tencent/mm/plugin/multitalk/ui/MultiTalkSelectContactUI$2", "onClick", "(Landroid/view/View;)V", "Undefined", "scrollToPosition", "(I)V");
            o4VarS6.notifyDataSetChanged();
            multiTalkSelectContactUI.n7();
            multiTalkSelectContactUI.L.setContentDescription(((q5) multiTalkSelectContactUI.K.getAdapter()).w().toString());
        }
        ie0.a.h(this, "com/tencent/mm/plugin/multitalk/ui/MultiTalkSelectContactUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
