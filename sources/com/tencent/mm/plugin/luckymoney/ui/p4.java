package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.view.MMPAGView;
import wq4.em3;

/* loaded from: classes6.dex */
public class p4 implements s65.v1 {

    /* renamed from: d */
    public final /* synthetic */ em3 f138660d;

    /* renamed from: e */
    public final /* synthetic */ View f138661e;

    /* renamed from: f */
    public final /* synthetic */ View f138662f;

    /* renamed from: g */
    public final /* synthetic */ ImageView f138663g;

    /* renamed from: h */
    public final /* synthetic */ View f138664h;

    /* renamed from: i */
    public final /* synthetic */ ViewGroup f138665i;

    /* renamed from: m */
    public final /* synthetic */ View f138666m;

    public p4(LuckyMoneyHistoryEnvelopeUI luckyMoneyHistoryEnvelopeUI, em3 em3Var, View view, View view2, ImageView imageView, View view3, ViewGroup viewGroup, View view4) {
        this.f138660d = em3Var;
        this.f138661e = view;
        this.f138662f = view2;
        this.f138663g = imageView;
        this.f138664h = view3;
        this.f138665i = viewGroup;
        this.f138666m = view4;
    }

    @Override // s65.v1
    public void a(MMPAGView mMPAGView) {
    }

    @Override // s65.v1
    public void b(MMPAGView mMPAGView) {
        if (this.f138660d.f398299g.D == 2) {
            this.f138661e.postDelayed(new m4(this), 0L);
        } else {
            this.f138666m.postDelayed(new o4(this), 0L);
        }
    }

    @Override // s65.v1
    public void c(MMPAGView mMPAGView) {
    }

    @Override // s65.v1
    public void e(MMPAGView mMPAGView) {
    }
}
