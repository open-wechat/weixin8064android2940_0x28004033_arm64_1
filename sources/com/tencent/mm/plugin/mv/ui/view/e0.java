package com.tencent.mm.plugin.mv.ui.view;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f143009d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f143010e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f143011f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(kotlin.jvm.internal.f0 f0Var, kotlin.jvm.internal.f0 f0Var2, RecyclerView recyclerView) {
        super(1);
        this.f143009d = f0Var;
        this.f143010e = f0Var2;
        this.f143011f = recyclerView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iFloatValue = (int) (this.f143009d.f292775d * ((Number) obj).floatValue());
        kotlin.jvm.internal.f0 f0Var = this.f143010e;
        int i16 = iFloatValue - f0Var.f292775d;
        f0Var.f292775d = iFloatValue;
        this.f143011f.scrollBy(0, i16);
        return oh5.f0.f319900a;
    }
}
