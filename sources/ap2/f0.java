package ap2;

import android.view.View;
import java.util.ArrayList;
import wq4.o00;

/* loaded from: classes3.dex */
public final class f0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f8515d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o00 f8516e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f8517f;

    public f0(g0 g0Var, o00 o00Var, int i16) {
        this.f8515d = g0Var;
        this.f8516e = o00Var;
        this.f8517f = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/vote/adapter/FinderLiveVoteCardAdapter$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g0 g0Var = this.f8515d;
        if (g0Var.f8528m) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/vote/adapter/FinderLiveVoteCardAdapter$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        g0Var.f8528m = true;
        o00 o00Var = this.f8516e;
        int integer = o00Var.getInteger(2);
        int i16 = this.f8517f;
        if (integer == 1) {
            ArrayList arrayList2 = new ArrayList();
            for (o00 o00Var2 : g0Var.f8524f) {
                if (o00Var2.getInteger(2) == 1 && o00Var2.getInteger(0) != o00Var.getInteger(0)) {
                    arrayList2.add(Integer.valueOf(o00Var2.getInteger(0)));
                }
            }
            di5.p pVar = g0Var.f8525g;
            if (pVar != null) {
                pVar.invoke(arrayList2, Integer.valueOf(i16));
            }
        } else if (g0Var.f8527i) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(Integer.valueOf(o00Var.getInteger(0)));
            di5.p pVar2 = g0Var.f8525g;
            if (pVar2 != null) {
                pVar2.invoke(arrayList3, Integer.valueOf(i16));
            }
        } else {
            ArrayList arrayList4 = new ArrayList();
            for (o00 o00Var3 : g0Var.f8524f) {
                if (o00Var3.getInteger(2) == 1 || o00Var3.getInteger(0) == o00Var.getInteger(0)) {
                    arrayList4.add(Integer.valueOf(o00Var3.getInteger(0)));
                }
            }
            di5.p pVar3 = g0Var.f8525g;
            if (pVar3 != null) {
                pVar3.invoke(arrayList4, Integer.valueOf(i16));
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/vote/adapter/FinderLiveVoteCardAdapter$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
