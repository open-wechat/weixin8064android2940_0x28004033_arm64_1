package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class h5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f138343d;

    /* renamed from: e */
    public final /* synthetic */ i5 f138344e;

    public h5(i5 i5Var, boolean z16) {
        this.f138344e = i5Var;
        this.f138343d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        i5 i5Var = this.f138344e;
        View viewN = i5Var.f138396a.n(R.id.ikr);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem$2$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewN, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem$2$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (this.f138343d) {
            View viewN2 = i5Var.f138396a.n(R.id.ikz);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem$2$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem$2$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View viewN3 = i5Var.f138396a.n(R.id.ikz);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(viewN3, arrayList3.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem$2$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewN3, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem$2$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewN4 = i5Var.f138396a.n(R.id.iks);
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(viewN4, arrayList4.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem$2$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(viewN4, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem$2$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewN5 = i5Var.f138396a.n(R.id.ij6);
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(8);
        Collections.reverse(arrayList5);
        ie0.a.d(viewN5, arrayList5.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem$2$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN5.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(viewN5, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem$2$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewN6 = i5Var.f138396a.n(R.id.ikx);
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(0);
        Collections.reverse(arrayList6);
        ie0.a.d(viewN6, arrayList6.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem$2$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN6.setVisibility(((Integer) arrayList6.get(0)).intValue());
        ie0.a.f(viewN6, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem$2$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
