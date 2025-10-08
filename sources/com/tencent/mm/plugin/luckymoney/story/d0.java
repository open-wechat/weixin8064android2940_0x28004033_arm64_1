package com.tencent.mm.plugin.luckymoney.story;

import android.view.View;
import com.tencent.mm.wallet_core.ui.r1;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class d0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EnvelopeAppBarLayout f137155d;

    public d0(EnvelopeAppBarLayout envelopeAppBarLayout) {
        this.f137155d = envelopeAppBarLayout;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        EnvelopeAppBarLayout envelopeAppBarLayout = this.f137155d;
        if (envelopeAppBarLayout.G1) {
            r1.Y(envelopeAppBarLayout.getContext(), envelopeAppBarLayout.f137102x1.f403897n, true);
            i13.i.a(7);
            i13.h.a(96, envelopeAppBarLayout.f137107z1);
            g1.f137184n++;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
