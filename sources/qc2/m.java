package qc2;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import wq4.q00;

/* loaded from: classes.dex */
public final class m implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q00 f335497d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f335498e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q f335499f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f f335500g;

    public m(q00 q00Var, f0 f0Var, q qVar, f fVar) {
        this.f335497d = q00Var;
        this.f335498e = f0Var;
        this.f335499f = qVar;
        this.f335500g = fVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/view/gift/FinderLiveGiftPkgChooseView$GiftChooseAdapter$onBindViewHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q00 q00Var = this.f335497d;
        int integer = q00Var.getInteger(1) + 1;
        f0 f0Var = this.f335498e;
        int i16 = f0Var.f335471r;
        q qVar = this.f335499f;
        if (integer <= i16) {
            qVar.f335509e.setText(String.valueOf(integer), TextView.BufferType.EDITABLE);
            q00Var.set(1, Integer.valueOf(integer));
            this.f335500g.f335452a = true;
            qVar.f335512h.setChecked(true);
            f0Var.b();
        }
        qVar.f335515n.setAlpha(1.0f);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/view/gift/FinderLiveGiftPkgChooseView$GiftChooseAdapter$onBindViewHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
