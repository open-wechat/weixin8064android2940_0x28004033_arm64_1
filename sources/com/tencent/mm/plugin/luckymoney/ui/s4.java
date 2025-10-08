package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import com.tencent.mm.chatting.component.ListScrollPAGView;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class s4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.h2 f138787d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMPAGView f138788e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s65.v1 f138789f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MMPAGView f138790g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ListScrollPAGView f138791h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ s65.v1 f138792i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.x0 f138793m;

    public s4(LuckyMoneyHistoryEnvelopeUI luckyMoneyHistoryEnvelopeUI, com.tencent.mm.ui.widget.dialog.h2 h2Var, MMPAGView mMPAGView, s65.v1 v1Var, MMPAGView mMPAGView2, ListScrollPAGView listScrollPAGView, s65.v1 v1Var2, kotlinx.coroutines.x0 x0Var) {
        this.f138787d = h2Var;
        this.f138788e = mMPAGView;
        this.f138789f = v1Var;
        this.f138790g = mMPAGView2;
        this.f138791h = listScrollPAGView;
        this.f138792i = v1Var2;
        this.f138793m = x0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$17", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f138787d.dismiss();
        s65.v1 v1Var = this.f138789f;
        MMPAGView mMPAGView = this.f138788e;
        if (mMPAGView != null && mMPAGView.getVisibility() == 0) {
            mMPAGView.n();
            mMPAGView.i(v1Var);
        }
        MMPAGView mMPAGView2 = this.f138790g;
        if (mMPAGView2 != null && mMPAGView2.getVisibility() == 0) {
            mMPAGView2.n();
            mMPAGView2.i(v1Var);
        }
        ListScrollPAGView listScrollPAGView = this.f138791h;
        if (listScrollPAGView != null && listScrollPAGView.getVisibility() == 0) {
            listScrollPAGView.n();
            listScrollPAGView.i(this.f138792i);
        }
        com.tencent.mm.wallet_core.model.z1.f200684a.a(this.f138793m);
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$17", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
