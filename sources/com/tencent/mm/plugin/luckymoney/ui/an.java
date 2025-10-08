package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class an implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ em f138081d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ hn f138082e;

    public an(hn hnVar, em emVar) {
        this.f138082e = hnVar;
        this.f138081d = emVar;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH$4", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        em emVar = this.f138081d;
        if (emVar.f138238b != null) {
            hn hnVar = this.f138082e;
            int layoutPosition = hnVar.getLayoutPosition();
            LuckyMoneyPickEnvelopeUI.M6(hnVar.M, layoutPosition);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "longclick normalVh realPos : %s \uff0cmSelectPos\uff1a%s", Integer.valueOf(layoutPosition), Integer.valueOf(hnVar.M.f137876w));
            hn.l(hnVar, view, 1, emVar.f138238b.f398298f);
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH$4", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return false;
    }
}
