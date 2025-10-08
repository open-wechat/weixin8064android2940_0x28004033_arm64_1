package com.tencent.mm.plugin.mv.ui.view;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes10.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f143137d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f143138e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f143139f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MusicMVCardChooseView f143140g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(boolean z16, kotlin.jvm.internal.f0 f0Var, kotlin.jvm.internal.f0 f0Var2, MusicMVCardChooseView musicMVCardChooseView) {
        super(1);
        this.f143137d = z16;
        this.f143138e = f0Var;
        this.f143139f = f0Var2;
        this.f143140g = musicMVCardChooseView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        if (!this.f143137d) {
            int i16 = (int) (this.f143138e.f292775d * fFloatValue);
            kotlin.jvm.internal.f0 f0Var = this.f143139f;
            int i17 = i16 - f0Var.f292775d;
            f0Var.f292775d = i16;
            RecyclerView recyclerView = this.f143140g.f142807e;
            if (recyclerView != null) {
                recyclerView.scrollBy(0, i17);
            }
        }
        return oh5.f0.f319900a;
    }
}
