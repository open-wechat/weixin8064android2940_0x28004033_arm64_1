package com.tencent.mm.plugin.luckymoney.story;

import android.view.View;
import com.tencent.mm.feature.emoji.api.q6;
import com.tencent.mm.feature.emoji.v3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class d implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EnvelopeAppBarLayout f137154d;

    public d(EnvelopeAppBarLayout envelopeAppBarLayout) {
        this.f137154d = envelopeAppBarLayout;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        vj.v vVar = new vj.v();
        EnvelopeAppBarLayout envelopeAppBarLayout = this.f137154d;
        vVar.f383014f = x8.q1(Integer.valueOf(envelopeAppBarLayout.f137102x1.f403903t));
        String str = envelopeAppBarLayout.f137102x1.f403898o;
        if (str == null) {
            str = "";
        }
        vVar.f383017i = str;
        String str2 = envelopeAppBarLayout.f137102x1.f403897n;
        vVar.f383018j = str2 != null ? str2 : "";
        vVar.f383170a = 30;
        vVar.f383171b = true;
        q6 q6Var = (q6) bv4.n0.c(q6.class);
        if (q6Var == null) {
            m2.e("MicroMsg.EnvelopeAppBarLayout", "emoticon page service not found", null);
            ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        ((v3) q6Var).aa(envelopeAppBarLayout.getContext(), vVar);
        i13.i.a(7);
        i13.h.a(94, envelopeAppBarLayout.f137107z1);
        g1.f137184n++;
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
