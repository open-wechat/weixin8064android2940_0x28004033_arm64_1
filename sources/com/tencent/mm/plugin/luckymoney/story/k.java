package com.tencent.mm.plugin.luckymoney.story;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class k implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EnvelopeAppBarLayout f137197d;

    public k(EnvelopeAppBarLayout envelopeAppBarLayout) {
        this.f137197d = envelopeAppBarLayout;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        EnvelopeAppBarLayout envelopeAppBarLayout = this.f137197d;
        if (!envelopeAppBarLayout.G1 && envelopeAppBarLayout.D1 == 2) {
            envelopeAppBarLayout.d(true, true, true);
            envelopeAppBarLayout.N1 = true;
            i13.i.a(5);
            i13.h.a(6, envelopeAppBarLayout.f137107z1);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
