package k82;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import qb2.nc;
import wq4.s56;

/* loaded from: classes3.dex */
public final class n0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ o0 f287213d;

    /* renamed from: e */
    public final /* synthetic */ l0 f287214e;

    /* renamed from: f */
    public final /* synthetic */ e1 f287215f;

    /* renamed from: g */
    public final /* synthetic */ s56 f287216g;

    public n0(o0 o0Var, l0 l0Var, e1 e1Var, s56 s56Var) {
        this.f287213d = o0Var;
        this.f287214e = l0Var;
        this.f287215f = e1Var;
        this.f287216g = s56Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/gift/widget/GiftSkinSelectPanelWidget$ItemAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("GiftSkinSelectPanelWidget", "select color click, ", null);
        Object tag = view.getTag(R.id.f3a);
        Integer num = tag instanceof Integer ? (Integer) tag : null;
        int iIntValue = num != null ? num.intValue() : 0;
        o0 o0Var = this.f287213d;
        o0Var.notifyItemChanged(iIntValue);
        o0Var.notifyItemChanged(o0Var.f287219e);
        o0 o0Var2 = this.f287213d;
        o0Var2.f287219e = iIntValue;
        nc ncVar = nc.f334681a;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
        if (k0Var != null) {
            ld2.u.f(k0Var, null, null, new m0(this.f287214e, this.f287215f, this.f287216g, o0Var2, null), 3, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/gift/widget/GiftSkinSelectPanelWidget$ItemAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
