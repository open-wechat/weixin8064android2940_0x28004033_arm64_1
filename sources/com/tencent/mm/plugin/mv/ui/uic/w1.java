package com.tencent.mm.plugin.mv.ui.uic;

/* loaded from: classes9.dex */
public final class w1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMvMainUIC f142695d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(MusicMvMainUIC musicMvMainUIC) {
        super(0);
        this.f142695d = musicMvMainUIC;
    }

    @Override // di5.a
    public Object invoke() {
        this.f142695d.G3().notifyItemChanged(0, "finderPostListener_onPostEnd");
        return oh5.f0.f319900a;
    }
}
