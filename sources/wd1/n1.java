package wd1;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class n1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f390694d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p1 f390695e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f390696f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f390697g;

    public n1(h1 h1Var, p1 p1Var, di5.l lVar, int i16) {
        this.f390694d = h1Var;
        this.f390695e = p1Var;
        this.f390696f = lVar;
        this.f390697g = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/dialog/AuthorizeOptionalListAdapter$ViewHolder$applyData$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        h1 h1Var = this.f390694d;
        h1Var.f390666f = true;
        p1 p1Var = this.f390695e;
        p1Var.i(true, h1Var);
        ArrayList arrayList2 = new ArrayList();
        int i16 = 0;
        for (Object obj : p1Var.f390725e) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            h1 h1Var2 = (h1) obj;
            arrayList2.add(Integer.valueOf(i16));
            int i18 = this.f390697g;
            if (i18 != i16) {
                if (h1Var2 != null && h1Var2.f390666f) {
                    h1Var2.f390666f = false;
                    arrayList2.add(Integer.valueOf(i18));
                }
            }
            i16 = i17;
        }
        this.f390696f.invoke(arrayList2);
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/dialog/AuthorizeOptionalListAdapter$ViewHolder$applyData$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
