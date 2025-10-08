package com.tencent.mm.plugin.fav.ui.detail;

import android.view.View;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import vz1.s3;
import wq4.vl0;

/* loaded from: classes13.dex */
public class j implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavoriteFileDetailUI f95148d;

    public j(FavoriteFileDetailUI favoriteFileDetailUI) {
        this.f95148d = favoriteFileDetailUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/detail/FavoriteFileDetailUI$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = FavoriteFileDetailUI.f95022l1;
        FavoriteFileDetailUI favoriteFileDetailUI = this.f95148d;
        if (favoriteFileDetailUI.R6() == 8 && vz1.o1.d0(favoriteFileDetailUI.G) && com.tencent.mm.sdk.platformtools.y1.c(vz1.o1.x(favoriteFileDetailUI.G))) {
            vz1.e2 e2Var = favoriteFileDetailUI.f95016h;
            e2Var.f387317k++;
            s3 s3Var = (s3) bv4.n0.c(s3.class);
            MMActivity context = favoriteFileDetailUI.getContext();
            vz1.d2 d2Var = favoriteFileDetailUI.F;
            vl0 vl0Var = new vl0();
            vl0Var.f412605d = e2Var.f387307a;
            vl0Var.f412606e = e2Var.f387324r;
            vl0Var.f412607f = e2Var.f387308b;
            ((b12.i) s3Var).aa(context, d2Var, vl0Var);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/detail/FavoriteFileDetailUI$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
