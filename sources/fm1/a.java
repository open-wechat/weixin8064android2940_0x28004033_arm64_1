package fm1;

import android.text.TextUtils;
import com.tencent.mm.autogen.events.ShakeAcceptCouponCardEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.card.model.CardInfo;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.eu;
import dl.fu;
import rg0.j1;

/* loaded from: classes13.dex */
public class a extends com.tencent.mm.sdk.event.n implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public ShakeAcceptCouponCardEvent f231641d;

    public a() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ShakeAcceptCouponCardEvent shakeAcceptCouponCardEvent = (ShakeAcceptCouponCardEvent) iEvent;
        if (!j1.a()) {
            m2.e("MicroMsg.AccessCardEventListener", "ShakeAcceptCouponCardEvent account is not ready", null);
        } else if (shakeAcceptCouponCardEvent instanceof ShakeAcceptCouponCardEvent) {
            this.f231641d = shakeAcceptCouponCardEvent;
            eu euVar = shakeAcceptCouponCardEvent.f52112g;
            String str = euVar.f212745a;
            String str2 = euVar.f212746b;
            int i16 = euVar.f212747c;
            if (!TextUtils.isEmpty(str)) {
                j1.n().f345592b.a(1037, this);
                m2.j("MicroMsg.AccessCardEventListener", "ShakeAcceptCouponCardEvent doscene from scene " + i16, null);
                j1.n().f345592b.g(new gm1.w(str, i16, "", str2, "", "", 0, 0, null));
                return true;
            }
            m2.e("MicroMsg.AccessCardEventListener", "ShakeAcceptCouponCardEvent card_id is empty", null);
            Runnable runnable = this.f231641d.f181874d;
            if (runnable != null) {
                runnable.run();
            }
            this.f231641d = null;
        }
        return false;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var instanceof gm1.w) {
            fu fuVar = new fu();
            m2.j("MicroMsg.AccessCardEventListener", "NetSceneAcceptCardItem doscene return errcode " + i17 + " errmsg" + str, null);
            if (i16 == 0 && i17 == 0) {
                m2.j("MicroMsg.AccessCardEventListener", "NetSceneAcceptCardItem doscene is success", null);
                gm1.w wVar = (gm1.w) n1Var;
                int i18 = wVar.f254542g;
                String str2 = wVar.f254541f;
                String str3 = wVar.f254543h;
                if (i18 == 0) {
                    m2.j("MicroMsg.AccessCardEventListener", "NetSceneAcceptCardItem doscene return ok ", null);
                    fuVar.f212864b = true;
                    CardInfo cardInfo = new CardInfo();
                    um1.t.i(cardInfo, str2);
                    if (TextUtils.isEmpty(cardInfo.field_card_id)) {
                        m2.j("MicroMsg.AccessCardEventListener", "NetSceneAcceptCardItem doscene return card_id is empty ", null);
                        fuVar.f212863a = "";
                    } else {
                        fuVar.f212863a = cardInfo.field_card_id;
                    }
                    gm1.t0.ga().b("key_accept_card_info", cardInfo);
                } else {
                    m2.j("MicroMsg.AccessCardEventListener", "NetSceneAcceptCardItem doscene return false, retCode " + i18 + " retMsg" + str3, null);
                    fuVar.f212864b = false;
                }
            } else {
                m2.j("MicroMsg.AccessCardEventListener", "NetSceneAcceptCardItem doscene is fail", null);
                fuVar.f212864b = false;
            }
            j1.n().f345592b.s(1037, this);
            ShakeAcceptCouponCardEvent shakeAcceptCouponCardEvent = this.f231641d;
            shakeAcceptCouponCardEvent.f52113h = fuVar;
            Runnable runnable = shakeAcceptCouponCardEvent.f181874d;
            if (runnable != null) {
                runnable.run();
            }
            this.f231641d = null;
        }
    }
}
