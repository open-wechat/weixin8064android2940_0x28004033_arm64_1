package com.tencent.mm.plugin.luckymoney.story;

import android.view.View;
import com.tencent.mm.feature.emoji.api.p6;
import com.tencent.mm.feature.emoji.t3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class e implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EnvelopeAppBarLayout f137157d;

    public e(EnvelopeAppBarLayout envelopeAppBarLayout) {
        this.f137157d = envelopeAppBarLayout;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        EnvelopeAppBarLayout envelopeAppBarLayout = this.f137157d;
        String str = envelopeAppBarLayout.f137102x1.f403898o;
        if (x8.K0(str)) {
            m2.e("MicroMsg.EnvelopeAppBarLayout", "no pid provided", null);
            ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        vj.c0 c0Var = new vj.c0(str);
        c0Var.f383223f = 21;
        p6 p6Var = (p6) bv4.n0.c(p6.class);
        if (p6Var == null) {
            m2.e("MicroMsg.EnvelopeAppBarLayout", "emoticon liteapp service not found", null);
            ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        ((t3) p6Var).aa(envelopeAppBarLayout.getContext(), c0Var);
        i13.i.a(7);
        i13.h.a(92, envelopeAppBarLayout.f137107z1);
        g1.f137184n++;
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
