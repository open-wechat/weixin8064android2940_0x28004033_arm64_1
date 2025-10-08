package com.tencent.mm.plugin.luckymoney.story;

import android.view.View;
import com.tencent.mm.wallet_core.ui.r1;
import java.util.ArrayList;
import wq4.la5;

/* loaded from: classes10.dex */
public class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EnvelopeAppBarLayout f137130d;

    public b(EnvelopeAppBarLayout envelopeAppBarLayout) {
        this.f137130d = envelopeAppBarLayout;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        EnvelopeAppBarLayout envelopeAppBarLayout = this.f137130d;
        if (envelopeAppBarLayout.G1) {
            la5 la5Var = envelopeAppBarLayout.f137102x1;
            r1.d0(la5Var.f403898o, la5Var.f403897n, 0, 1100);
            i13.i.a(7);
            i13.h.a(90, envelopeAppBarLayout.f137107z1);
            g1.f137184n++;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
