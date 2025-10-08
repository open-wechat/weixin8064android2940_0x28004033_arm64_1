package com.tencent.mm.plugin.mv.ui.uic;

/* loaded from: classes9.dex */
public final class z1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMvMainUIC f142746d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(MusicMvMainUIC musicMvMainUIC) {
        super(0);
        this.f142746d = musicMvMainUIC;
    }

    @Override // di5.a
    public Object invoke() {
        this.f142746d.G3().notifyItemChanged(0, "finderPostListener_onPostStart");
        return oh5.f0.f319900a;
    }
}
