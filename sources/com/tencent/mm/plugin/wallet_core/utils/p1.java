package com.tencent.mm.plugin.wallet_core.utils;

import android.text.style.ClickableSpan;
import android.view.View;
import java.util.ArrayList;
import wq4.jh5;

/* loaded from: classes4.dex */
public class p1 extends ClickableSpan {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w1 f170932d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ jh5 f170933e;

    public p1(w1 w1Var, jh5 jh5Var) {
        this.f170932d = w1Var;
        this.f170933e = jh5Var;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/utils/WcPayViewEngineRender$2", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        this.f170932d.b(this.f170933e, new Object[0]);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/utils/WcPayViewEngineRender$2", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }
}
