package rm1;

import com.tencent.mm.plugin.card.ui.v2.CardNewBaseUI;

/* loaded from: classes4.dex */
public final class s0 implements ru0.c {

    /* renamed from: d */
    public final /* synthetic */ CardNewBaseUI f347083d;

    public s0(CardNewBaseUI cardNewBaseUI) {
        this.f347083d = cardNewBaseUI;
    }

    @Override // ru0.c
    public final boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        CardNewBaseUI cardNewBaseUI = this.f347083d;
        if (z16) {
            cardNewBaseUI.f89834e = f17;
            cardNewBaseUI.f89835f = f16;
            cardNewBaseUI.N6();
        }
        cardNewBaseUI.K6(0, z16);
        return false;
    }
}
