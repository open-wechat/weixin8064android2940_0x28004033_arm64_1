package com.tencent.mm.plugin.card.ui.v3;

/* loaded from: classes4.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardHomePageV3UI f89908d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f89909e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f89910f;

    public b(CardHomePageV3UI cardHomePageV3UI, c75.s0 s0Var, di5.a aVar) {
        this.f89908d = cardHomePageV3UI;
        this.f89909e = s0Var;
        this.f89910f = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c75.s0 s0Var = this.f89909e;
        int height = s0Var.itemView.getHeight();
        CardHomePageV3UI cardHomePageV3UI = this.f89908d;
        cardHomePageV3UI.f89871x = height;
        cardHomePageV3UI.f89872y = s0Var.itemView.getWidth();
        this.f89910f.invoke();
    }
}
