package cm1;

import bv4.n0;
import com.tencent.mm.plugin.card.base.CardBaseUI;
import com.tencent.rtmp.TXLiveConstants;
import fm1.g0;
import gm1.t0;
import i50.u;
import j50.x;

/* loaded from: classes13.dex */
public class g implements ru0.c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardBaseUI f25121d;

    public g(CardBaseUI cardBaseUI) {
        this.f25121d = cardBaseUI;
    }

    @Override // ru0.c
    public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        CardBaseUI cardBaseUI = this.f25121d;
        if (!z16) {
            cardBaseUI.W6();
            return true;
        }
        if (f17 != -85.0f && f16 != -1000.0f) {
            cardBaseUI.f89272s = f17;
            cardBaseUI.f89273t = f16;
            g0 g0VarPa = t0.Pa();
            float f18 = cardBaseUI.f89272s;
            float f19 = cardBaseUI.f89273t;
            g0VarPa.f231676d = f18;
            g0VarPa.f231677e = f19;
            g0VarPa.f231678f = System.currentTimeMillis() / 1000;
            cardBaseUI.X6();
        }
        if (cardBaseUI.f89274u) {
            return false;
        }
        cardBaseUI.f89274u = true;
        ((u) ((x) n0.c(x.class))).aa(TXLiveConstants.PLAY_EVT_GET_PLAYINFO_SUCC, f16, f17, (int) d17);
        return false;
    }
}
