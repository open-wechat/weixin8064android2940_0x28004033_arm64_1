package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class hm implements s65.v1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hn f138367d;

    public hm(hn hnVar) {
        this.f138367d = hnVar;
    }

    @Override // s65.v1
    public void a(MMPAGView mMPAGView) {
    }

    @Override // s65.v1
    public void b(MMPAGView mMPAGView) {
        View view = this.f138367d.f138373i;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH$10", "onAnimationStart", "(Lcom/tencent/mm/view/MMPAGView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH$10", "onAnimationStart", "(Lcom/tencent/mm/view/MMPAGView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // s65.v1
    public void c(MMPAGView mMPAGView) {
    }

    @Override // s65.v1
    public void e(MMPAGView mMPAGView) {
    }
}
