package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;

/* loaded from: classes9.dex */
public class GameBlockView extends LinearLayout implements r75.a0 {

    /* renamed from: d */
    public LayoutInflater f132251d;

    /* renamed from: e */
    public LinearLayout.LayoutParams f132252e;

    /* renamed from: f */
    public LinearLayout f132253f;

    /* renamed from: g */
    public b4 f132254g;

    /* renamed from: h */
    public a0 f132255h;

    public GameBlockView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        setOrientation(1);
        this.f132251d = (LayoutInflater) getContext().getSystemService("layout_inflater");
        this.f132252e = new LinearLayout.LayoutParams(-1, -2);
        this.f132253f = this;
        this.f132254g = new b4();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameBlockView", "initView finished", null);
    }
}
