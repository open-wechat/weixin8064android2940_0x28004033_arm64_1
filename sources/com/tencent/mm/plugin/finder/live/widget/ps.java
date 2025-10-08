package com.tencent.mm.plugin.finder.live.widget;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;
import wq4.ur1;

/* loaded from: classes.dex */
public final class ps implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ zs f112860d;

    /* renamed from: e */
    public final /* synthetic */ pr f112861e;

    /* renamed from: f */
    public final /* synthetic */ ur1 f112862f;

    public ps(zs zsVar, pr prVar, ur1 ur1Var) {
        this.f112860d = zsVar;
        this.f112861e = prVar;
        this.f112862f = ur1Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLivePrizePanel$refreshLotteryItemView$5", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        zs zsVar = this.f112860d;
        int[] iArr = zsVar.P;
        int i16 = iArr[0];
        pr prVar = this.f112861e;
        if (i16 == 0 || iArr[1] == 0) {
            md2.k4 k4Var = md2.k4.f304092a;
            k4Var.M2(zsVar.f113832J, "onItemLongClickCallback before change x:" + zsVar.P[0] + ", original y:" + zsVar.P[1]);
            prVar.itemView.getLocationOnScreen(zsVar.P);
            k4Var.M2(zsVar.f113832J, "onItemLongClickCallback after change x:" + zsVar.P[0] + ", original y:" + zsVar.P[1]);
        }
        zs.S(zsVar).a();
        o55.r rVarS = zs.S(zsVar);
        View view2 = prVar.itemView;
        ms msVar = new ms(zsVar);
        os osVar = new os(zsVar, this.f112862f);
        int[] iArr2 = zsVar.P;
        rVarS.h(view2, msVar, osVar, iArr2[0], iArr2[1]);
        ie0.a.i(true, this, "com/tencent/mm/plugin/finder/live/widget/FinderLivePrizePanel$refreshLotteryItemView$5", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
