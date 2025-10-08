package te2;

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import wq4.q00;

/* loaded from: classes.dex */
public final class a3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ q00 f363861d;

    /* renamed from: e */
    public final /* synthetic */ u2 f363862e;

    /* renamed from: f */
    public final /* synthetic */ t2 f363863f;

    /* renamed from: g */
    public final /* synthetic */ c3 f363864g;

    public a3(q00 q00Var, u2 u2Var, t2 t2Var, c3 c3Var) {
        this.f363861d = q00Var;
        this.f363862e = u2Var;
        this.f363863f = t2Var;
        this.f363864g = c3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/lottery/create/GiftSelectorAdapter$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q00 q00Var = this.f363861d;
        int integer = q00Var.getInteger(1) - 1;
        u2 u2Var = this.f363862e;
        if (integer >= 0) {
            u2Var.f364079e.setText(String.valueOf(integer), TextView.BufferType.EDITABLE);
            q00Var.set(1, Integer.valueOf(integer));
            if (integer == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderLive.GiftSelectorAdapter", "giftCountMinus click to 0", null);
                u2Var.f364082h.setChecked(false);
                this.f363863f.f364069a = false;
            }
        }
        if (q00Var.getInteger(1) == 0) {
            u2Var.f364085n.setAlpha(0.3f);
        } else {
            u2Var.f364085n.setAlpha(1.0f);
        }
        c3 c3Var = this.f363864g;
        di5.a aVar = c3Var.f363887e;
        if (aVar != null) {
            aVar.invoke();
        }
        c3Var.notifyDataSetChanged();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/lottery/create/GiftSelectorAdapter$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
