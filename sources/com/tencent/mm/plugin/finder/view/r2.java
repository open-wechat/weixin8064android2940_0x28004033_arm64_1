package com.tencent.mm.plugin.finder.view;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class r2 extends o9.c {

    /* renamed from: a */
    public final /* synthetic */ float f124898a;

    /* renamed from: b */
    public final /* synthetic */ float f124899b;

    /* renamed from: c */
    public final /* synthetic */ float f124900c;

    /* renamed from: d */
    public final /* synthetic */ w2 f124901d;

    public r2(w2 w2Var, float f16, float f17, float f18) {
        this.f124901d = w2Var;
        this.f124898a = f16;
        this.f124899b = f17;
        this.f124900c = f18;
    }

    @Override // o9.c
    public void a(View view, float f16) {
        float fMax;
        boolean zIsNaN = Float.isNaN(f16);
        w2 w2Var = this.f124901d;
        float f17 = 0.0f;
        if (zIsNaN) {
            fMax = 0.0f;
        } else {
            boolean zD = w2Var.d();
            float height = view.getHeight();
            float fMax2 = Math.max(Math.min(Math.abs(zD ? height * (1.0f - Math.abs(f16)) : height * f16) / this.f124898a, 1.0f), 0.0f);
            f17 = fMax2;
            fMax = Math.max(Math.min((fMax2 - 0.5f) * 2.0f, 1.0f), 0.0f);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderBottomSheet", "onSlide " + f16 + ", percent:" + f17 + ", arrowPercent:" + fMax, null);
        ViewGroup.LayoutParams layoutParams = w2Var.B.getLayoutParams();
        float f18 = this.f124900c;
        float f19 = this.f124899b;
        layoutParams.height = (int) (f19 + (f17 * (f18 - f19)));
        w2Var.B.setLayoutParams(layoutParams);
        View view2 = w2Var.C;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(fMax));
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/FinderBottomSheet$3", "onSlide", "(Landroid/view/View;F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/view/FinderBottomSheet$3", "onSlide", "(Landroid/view/View;F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    @Override // o9.c
    public void b(View view, int i16) {
        StringBuilder sb6 = new StringBuilder("onStateChanged ");
        sb6.append(i16);
        sb6.append(", isShowing:");
        w2 w2Var = this.f124901d;
        sb6.append(w2Var.f125214d.isShowing());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderBottomSheet", sb6.toString(), null);
        if (i16 == 5 && w2Var.f125214d.isShowing()) {
            w2Var.h();
        }
        if (i16 == 4 && w2Var.d() && w2Var.f125214d.isShowing()) {
            w2Var.h();
        }
    }
}
