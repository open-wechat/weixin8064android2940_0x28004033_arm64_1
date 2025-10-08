package qc2;

import android.content.Context;
import android.view.View;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.qa;
import f12.a1;
import java.util.ArrayList;
import md2.k4;
import tw4.u7;

/* loaded from: classes.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ f0 f335486d;

    public j(f0 f0Var) {
        this.f335486d = f0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/view/gift/FinderLiveGiftPkgChooseView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        f0 f0Var = this.f335486d;
        long j16 = f0Var.f335464k.f335478b;
        long j17 = f0Var.f335465l;
        View view2 = f0Var.f335454a;
        if (j16 > j17) {
            Context context = view2.getContext();
            Context context2 = view2.getContext();
            qa qaVar = (qa) n0.c(qa.class);
            long j18 = f0Var.f335465l;
            ((a1) qaVar).getClass();
            u7.m(context, context2.getString(R.string.dif, k4.f304092a.T(j18, 4)));
            ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/view/gift/FinderLiveGiftPkgChooseView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (f0Var.f335476w > f0Var.f335466m) {
            u7.m(view2.getContext(), view2.getContext().getString(R.string.dij, Long.valueOf(f0Var.f335466m)));
            ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/view/gift/FinderLiveGiftPkgChooseView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        f0Var.a(false);
        di5.l lVar = f0Var.f335462i;
        if (lVar != null) {
            lVar.invoke(f0Var.f335464k);
        }
        m2.j(f0Var.f335455b, "chosenData = " + f0Var.f335464k, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/view/gift/FinderLiveGiftPkgChooseView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
