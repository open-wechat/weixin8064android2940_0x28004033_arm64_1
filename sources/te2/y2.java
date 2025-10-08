package te2;

import android.content.res.Resources;
import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import tw4.u7;
import wq4.q00;

/* loaded from: classes.dex */
public final class y2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ u2 f364132d;

    /* renamed from: e */
    public final /* synthetic */ q00 f364133e;

    /* renamed from: f */
    public final /* synthetic */ c3 f364134f;

    /* renamed from: g */
    public final /* synthetic */ t2 f364135g;

    public y2(u2 u2Var, q00 q00Var, c3 c3Var, t2 t2Var) {
        this.f364132d = u2Var;
        this.f364133e = q00Var;
        this.f364134f = c3Var;
        this.f364135g = t2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        int i16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/lottery/create/GiftSelectorAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        u2 u2Var = this.f364132d;
        if (u2Var.f364082h.isChecked()) {
            q00 q00Var = this.f364133e;
            if (q00Var.getInteger(1) <= 0) {
                q00Var.set(1, 1);
                u2Var.f364079e.setText("1", TextView.BufferType.EDITABLE);
            }
        }
        c3 c3Var = this.f364134f;
        LinkedList linkedListV = c3Var.v();
        if ((linkedListV instanceof Collection) && linkedListV.isEmpty()) {
            i16 = 0;
        } else {
            Iterator it = linkedListV.iterator();
            i16 = 0;
            while (it.hasNext()) {
                if (((t2) it.next()).f364069a && (i16 = i16 + 1) < 0) {
                    ph5.c0.o();
                    throw null;
                }
            }
        }
        int i17 = ((t2) ph5.n0.V(c3Var.v())).f364070b;
        boolean z16 = i16 >= i17;
        CheckBox checkBox = u2Var.f364082h;
        this.f364135g.f364069a = !z16 && checkBox.isChecked();
        if (z16 && checkBox.isChecked()) {
            String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.lj4, String.valueOf(i17));
            kotlin.jvm.internal.o.f(string, "getString(...)");
            u7.g(com.tencent.mm.sdk.platformtools.a3.f181960a, string);
        }
        di5.a aVar = c3Var.f363887e;
        if (aVar != null) {
            aVar.invoke();
        }
        c3Var.notifyDataSetChanged();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/lottery/create/GiftSelectorAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
