package x54;

import android.view.View;
import c75.s0;
import f64.o;
import java.util.ArrayList;
import s44.d1;
import s44.k1;

/* loaded from: classes7.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f420877d;

    public b(s0 s0Var) {
        this.f420877d = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/model/feed/CardFeedBottomItemConvert$onBindViewHolder$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d1 d1Var = new d1();
        d1Var.f218985i = 14L;
        k1.f351836a.b(this.f420877d.f20431e, d1Var, null);
        o.f(o.f226133a, 34L, null, null, 0L, null, 0L, 62, null);
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/model/feed/CardFeedBottomItemConvert$onBindViewHolder$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
