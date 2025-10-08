package ef4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f221010d;

    public j(s sVar) {
        this.f221010d = sVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/wecoin/ui/BuyGoodsBottomDialog$initHeaderView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        s sVar = this.f221010d;
        sVar.f221082e.C3();
        ((qz.k) ((rz.p) bv4.n0.c(rz.p.class))).da();
        if (sVar.f221079b.f2924i != null) {
            sVar.f221089l = true;
            v vVar = sVar.f221081d;
            if (vVar == null) {
                kotlin.jvm.internal.o.o("buyCoinView");
                throw null;
            }
            vVar.d();
        } else {
            com.tencent.mm.ui.widget.dialog.v1 v1Var = sVar.f221080c;
            if (v1Var == null) {
                kotlin.jvm.internal.o.o("mBottomSheet");
                throw null;
            }
            v1Var.o();
        }
        af4.j jVar = sVar.f221090m;
        if (jVar != null) {
            jVar.a(sVar, Boolean.TRUE);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/wecoin/ui/BuyGoodsBottomDialog$initHeaderView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
