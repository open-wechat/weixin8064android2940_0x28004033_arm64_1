package wd1;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class o1 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f390719d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f390720e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f390721f;

    public o1(p1 p1Var, h1 h1Var, int i16) {
        this.f390719d = p1Var;
        this.f390720e = h1Var;
        this.f390721f = i16;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/dialog/AuthorizeOptionalListAdapter$ViewHolder$applyData$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        p1 p1Var = this.f390719d;
        j1 j1Var = p1Var.f390726f.f390735f;
        if (j1Var != null) {
            j1Var.a(p1Var.f390724d, this.f390720e, this.f390721f);
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/appbrand/widget/dialog/AuthorizeOptionalListAdapter$ViewHolder$applyData$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
