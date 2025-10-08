package com.tencent.mm.plugin.shake.shakecard.ui;

import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ShakeAcceptCouponCardEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.fu;

/* loaded from: classes9.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ShakeAcceptCouponCardEvent f152311d;

    /* renamed from: e */
    public final /* synthetic */ e f152312e;

    public b(e eVar, ShakeAcceptCouponCardEvent shakeAcceptCouponCardEvent) {
        this.f152312e = eVar;
        this.f152311d = shakeAcceptCouponCardEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.ShakeCardDialog", "doNetSceneAccept callback", null);
        fu fuVar = this.f152311d.f52113h;
        e eVar = this.f152312e;
        eVar.D = fuVar;
        if (fuVar == null) {
            m2.j("MicroMsg.ShakeCardDialog", "doNetSceneAccept callback, mCardAcceptResult == null", null);
            return;
        }
        eVar.f152327o.setVisibility(8);
        fu fuVar2 = eVar.D;
        if (fuVar2 != null) {
            eVar.E = fuVar2.f212863a;
        }
        if (fuVar2 == null || !fuVar2.f212864b) {
            eVar.G = c.ACCEPTED_FAIL;
            eVar.h();
            eVar.g();
            return;
        }
        c cVar = c.ACCEPTED_SUCCES;
        eVar.G = cVar;
        eVar.h();
        eVar.e();
        if (eVar.G == cVar) {
            eVar.f152337y.setText(R.string.j1q);
            if (eVar.B == 1) {
                eVar.f152336x.setImageResource(R.raw.shake_success_icon);
            } else {
                eVar.f152336x.setImageResource(R.raw.shake_success_icon_no_activity);
            }
        }
        eVar.f152338z = true;
        d dVar = eVar.H;
        if (dVar != null) {
            dVar.a();
        }
    }
}
