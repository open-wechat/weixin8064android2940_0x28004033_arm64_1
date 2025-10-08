package cc2;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;
import wq4.fz1;

/* loaded from: classes.dex */
public final class d3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fz1 f22151d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h3 f22152e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f22153f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ fz1 f22154g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ fz1 f22155h;

    public d3(fz1 fz1Var, h3 h3Var, View view, fz1 fz1Var2, fz1 fz1Var3) {
        this.f22151d = fz1Var;
        this.f22152e = h3Var;
        this.f22153f = view;
        this.f22154g = fz1Var2;
        this.f22155h = fz1Var3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/moreaction/AnchorRecommendOption$addItem$2$3$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        fz1 fz1Var = this.f22151d;
        if (fz1Var.getBoolean(1)) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/live/moreaction/AnchorRecommendOption$addItem$2$3$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        fz1Var.set(1, Boolean.TRUE);
        View rootView = this.f22153f;
        kotlin.jvm.internal.o.f(rootView, "$rootView");
        h3 h3Var = this.f22152e;
        h3Var.t(rootView, fz1Var);
        kotlin.jvm.internal.o.f(rootView, "$rootView");
        h3Var.u(rootView, this.f22154g, this.f22155h);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/moreaction/AnchorRecommendOption$addItem$2$3$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
