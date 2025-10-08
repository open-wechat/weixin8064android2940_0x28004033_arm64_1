package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import java.util.ArrayList;
import wq4.em3;

/* loaded from: classes10.dex */
public class g5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f138299d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ em3 f138300e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f5 f138301f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q5 f138302g;

    public g5(q5 q5Var, c75.s0 s0Var, em3 em3Var, f5 f5Var) {
        this.f138302g = q5Var;
        this.f138299d = s0Var;
        this.f138300e = em3Var;
        this.f138301f = f5Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f138302g.o(this.f138299d, this.f138300e, true, this.f138301f);
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
