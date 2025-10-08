package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class nf implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ yf f160027d;

    /* renamed from: e */
    public final /* synthetic */ SnsCommentFooter f160028e;

    public nf(SnsCommentFooter snsCommentFooter, yf yfVar) {
        this.f160028e = snsCommentFooter;
        this.f160027d = yfVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter$14");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsCommentFooter$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int iL = ho.c.l();
        d55.h hVarG = d55.h.g(SnsCommentFooter.h(this.f160028e));
        hVarG.f1004f = 0;
        hVarG.f1003e = iL;
        hVarG.f999a = true;
        hVarG.d(new mf(this, iL));
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsCommentFooter$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter$14");
    }
}
