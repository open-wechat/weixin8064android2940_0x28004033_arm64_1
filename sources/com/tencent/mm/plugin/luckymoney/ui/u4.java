package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import com.tencent.mm.chatting.component.ListScrollPAGView;
import wq4.em3;

/* loaded from: classes10.dex */
public class u4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f138865d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ em3 f138866e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f138867f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ListScrollPAGView f138868g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.x0 f138869h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ View f138870i;

    public u4(LuckyMoneyHistoryEnvelopeUI luckyMoneyHistoryEnvelopeUI, View view, em3 em3Var, View view2, ListScrollPAGView listScrollPAGView, kotlinx.coroutines.x0 x0Var, View view3) {
        this.f138865d = view;
        this.f138866e = em3Var;
        this.f138867f = view2;
        this.f138868g = listScrollPAGView;
        this.f138869h = x0Var;
        this.f138870i = view3;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((com.tencent.mm.plugin.luckymoney.model.r2) ((i13.f) bv4.n0.c(i13.f.class))).lb(10, this.f138866e, this.f138867f, this.f138868g, this.f138869h, this.f138870i.getWidth(), 0, this.f138865d, (int) ((this.f138865d.getHeight() / 1200.0f) * (com.tencent.mm.sdk.platformtools.x8.K0(this.f138866e.f398299g.f399184x) ^ true ? 50.0f : 48.0f)));
    }
}
