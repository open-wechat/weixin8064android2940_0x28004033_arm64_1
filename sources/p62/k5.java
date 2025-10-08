package p62;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import wq4.uv1;
import wq4.uy3;

/* loaded from: classes.dex */
public final class k5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l8 f324888d;

    public k5(l8 l8Var) {
        this.f324888d = l8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        String string;
        uy3 uy3Var;
        uy3 uy3Var2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC$initBottomArea$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l8 l8Var = this.f324888d;
        uv1 uv1Var = l8Var.Y;
        if ((uv1Var == null || (uy3Var2 = (uy3) uv1Var.getCustom(12)) == null) ? false : uy3Var2.getBoolean(0)) {
            Activity context = l8Var.getContext();
            uv1 uv1Var2 = l8Var.Y;
            if (uv1Var2 == null || (uy3Var = (uy3) uv1Var2.getCustom(12)) == null || (string = uy3Var.getString(1)) == null) {
                string = l8Var.getActivity().getResources().getString(R.string.nlu);
            }
            tw4.u7.g(context, string);
        } else {
            l8Var.getClass();
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) l8Var.getContext(), 0, true);
            i1Var.O1 = false;
            i1Var.L1 = true;
            i1Var.U1 = false;
            ((com.tencent.mm.pluginsdk.forward.m) ((qo4.w1) bv4.n0.c(qo4.w1.class))).getClass();
            new com.tencent.mm.pluginsdk.forward.m().ga(l8Var.getActivity(), i1Var, 2, null, new s4(i1Var, l8Var));
            i1Var.f198461i = new m4(i1Var, l8Var);
            i1Var.f198463m = new n4(l8Var);
            i1Var.f198469q = new o4(l8Var, i1Var);
            i1Var.f198475t = new p4(i1Var, l8Var);
            i1Var.u();
            if (l8Var.f324936s1.f325027a) {
                yc2.v2[] v2VarArr = yc2.v2.f434639d;
                l8Var.c4(6);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC$initBottomArea$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
