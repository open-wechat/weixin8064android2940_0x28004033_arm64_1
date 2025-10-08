package com.tencent.mm.plugin.mv.ui.uic;

/* loaded from: classes5.dex */
public final class s2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f142618d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f142619e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MusicMvMainUIC f142620f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(int i16, int i17, MusicMvMainUIC musicMvMainUIC) {
        super(0);
        this.f142618d = i16;
        this.f142619e = i17;
        this.f142620f = musicMvMainUIC;
    }

    @Override // di5.a
    public Object invoke() {
        xa3.l0 l0Var;
        if (this.f142618d >= 0 && this.f142619e >= 0 && (l0Var = this.f142620f.f142174v) != null) {
            MusicMvMainUIC musicMvMainUIC = this.f142620f;
            int i16 = this.f142618d;
            int i17 = this.f142619e;
            String str = musicMvMainUIC.f142159d;
            int i18 = l0Var.f421933c;
            int i19 = l0Var.f421935e;
            if (i16 < i18) {
                l0Var.f421935e = i19 + 1;
            }
            l0Var.f421933c = i16;
            l0Var.f421934d = (int) ((100 * i16) / i17);
        }
        return oh5.f0.f319900a;
    }
}
