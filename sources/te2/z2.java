package te2;

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import wq4.q00;

/* loaded from: classes.dex */
public final class z2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ q00 f364140d;

    /* renamed from: e */
    public final /* synthetic */ u2 f364141e;

    /* renamed from: f */
    public final /* synthetic */ t2 f364142f;

    /* renamed from: g */
    public final /* synthetic */ c3 f364143g;

    public z2(q00 q00Var, u2 u2Var, t2 t2Var, c3 c3Var) {
        this.f364140d = q00Var;
        this.f364141e = u2Var;
        this.f364142f = t2Var;
        this.f364143g = c3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/lottery/create/GiftSelectorAdapter$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q00 q00Var = this.f364140d;
        int integer = q00Var.getInteger(1) + 1;
        u2 u2Var = this.f364141e;
        u2Var.f364079e.setText(String.valueOf(integer), TextView.BufferType.EDITABLE);
        q00Var.set(1, Integer.valueOf(integer));
        this.f364142f.f364069a = true;
        u2Var.f364082h.setChecked(true);
        c3 c3Var = this.f364143g;
        di5.a aVar = c3Var.f363887e;
        if (aVar != null) {
            aVar.invoke();
        }
        c3Var.notifyDataSetChanged();
        u2Var.f364085n.setAlpha(1.0f);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/lottery/create/GiftSelectorAdapter$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
