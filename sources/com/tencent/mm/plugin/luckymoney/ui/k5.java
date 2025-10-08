package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.chatting.component.ListScrollPAGView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class k5 implements s65.u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f5 f138472a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ListScrollPAGView f138473b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f138474c;

    public k5(q5 q5Var, f5 f5Var, ListScrollPAGView listScrollPAGView, c75.s0 s0Var) {
        this.f138472a = f5Var;
        this.f138473b = listScrollPAGView;
        this.f138474c = s0Var;
    }

    @Override // s65.u1
    public void onFlush() {
        f5 f5Var = this.f138472a;
        if (f5Var.f138258e || !this.f138473b.f()) {
            return;
        }
        c75.s0 s0Var = this.f138474c;
        View viewN = s0Var.n(R.id.ikj);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem$4", "onFlush", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewN, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem$4", "onFlush", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewN2 = s0Var.n(R.id.ik_);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(4);
        Collections.reverse(arrayList2);
        ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem$4", "onFlush", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewN2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem$4", "onFlush", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewN3 = s0Var.n(R.id.ikh);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(4);
        Collections.reverse(arrayList3);
        ie0.a.d(viewN3, arrayList3.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem$4", "onFlush", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewN3, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem$4", "onFlush", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        s0Var.n(R.id.ikg).setBackgroundResource(R.color.a9e);
        f5Var.f138258e = true;
    }
}
