package qc2;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import wq4.q00;

/* loaded from: classes.dex */
public final class n implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q00 f335501d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f335502e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q f335503f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f f335504g;

    public n(q00 q00Var, f0 f0Var, q qVar, f fVar) {
        this.f335501d = q00Var;
        this.f335502e = f0Var;
        this.f335503f = qVar;
        this.f335504g = fVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/view/gift/FinderLiveGiftPkgChooseView$GiftChooseAdapter$onBindViewHolder$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q00 q00Var = this.f335501d;
        int integer = q00Var.getInteger(1) - 1;
        f0 f0Var = this.f335502e;
        f0Var.getClass();
        q qVar = this.f335503f;
        if (integer >= 0) {
            qVar.f335509e.setText(String.valueOf(integer), TextView.BufferType.EDITABLE);
            q00Var.set(1, Integer.valueOf(integer));
            f0Var.getClass();
            if (integer == 0) {
                m2.j(f0Var.f335455b, "giftCountMinus click to 0", null);
                qVar.f335512h.setChecked(false);
                this.f335504g.f335452a = false;
            }
        }
        int integer2 = q00Var.getInteger(1);
        f0Var.getClass();
        if (integer2 == 0) {
            qVar.f335515n.setAlpha(0.3f);
        } else {
            qVar.f335515n.setAlpha(1.0f);
        }
        f0Var.b();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/view/gift/FinderLiveGiftPkgChooseView$GiftChooseAdapter$onBindViewHolder$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
