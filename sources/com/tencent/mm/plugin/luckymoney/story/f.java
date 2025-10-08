package com.tencent.mm.plugin.luckymoney.story;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class f implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EnvelopeAppBarLayout f137161d;

    public f(EnvelopeAppBarLayout envelopeAppBarLayout) {
        this.f137161d = envelopeAppBarLayout;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$15", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.EnvelopeAppBarLayout", "[jump ecs] click", null);
        EnvelopeAppBarLayout envelopeAppBarLayout = this.f137161d;
        if (envelopeAppBarLayout.f137102x1.F == null) {
            m2.e("MicroMsg.EnvelopeAppBarLayout", "[jump ecs] no jump_info", null);
            ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$15", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        ((hy.e) ((np.m) bv4.n0.c(np.m.class))).aa(new np.a(envelopeAppBarLayout.getContext()), envelopeAppBarLayout.f137102x1.F, null);
        i13.i.a(7);
        i13.h.a(98, envelopeAppBarLayout.f137107z1);
        g1.f137184n++;
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$15", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
