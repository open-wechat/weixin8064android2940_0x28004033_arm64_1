package rf4;

import com.tencent.mm.autogen.events.WalletGetBulletinEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import dl.i10;
import java.util.Date;
import pb0.a3;
import wq4.fl4;

/* loaded from: classes10.dex */
public class e1 extends com.tencent.mm.sdk.event.n implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public WalletGetBulletinEvent f345002d;

    /* renamed from: e, reason: collision with root package name */
    public String f345003e;

    public e1() {
        super(0);
        this.f345003e = null;
    }

    public final void b() {
        uf4.e eVarNa = ((a3) bv4.n0.c(a3.class)).Na();
        c1 c1Var = new c1();
        c1Var.field_bulletin_scene = this.f345003e;
        if (eVarNa.get(c1Var, new String[0])) {
            i10 i10Var = this.f345002d.f52297h;
            i10Var.f213115a = c1Var.field_bulletin_scene;
            i10Var.f213116b = c1Var.field_bulletin_content;
            i10Var.f213117c = c1Var.field_bulletin_url;
            int i16 = c1Var.field_type;
            i10Var.f213118d = i16;
            if (i16 == 2) {
                i10Var.f213119e = new fl4();
                fl4 fl4Var = this.f345002d.f52297h.f213119e;
                fl4Var.f399148d = c1Var.field_is_show_notice;
                fl4Var.f399150f = c1Var.field_left_icon;
                fl4Var.f399151g = c1Var.field_jump_url;
                fl4Var.f399149e = c1Var.field_wording;
                fl4Var.f399152h = c1Var.field_notice_id;
            }
        } else {
            m2.j("MicroMsg.WalletGetBulletinEventListener", "not bulletin data ", null);
        }
        Runnable runnable = this.f345002d.f181874d;
        if (runnable != null) {
            runnable.run();
        }
        Runnable runnable2 = this.f345002d.f52296g.f212980b;
        if (runnable2 != null) {
            runnable2.run();
        }
        this.f345002d = null;
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        WalletGetBulletinEvent walletGetBulletinEvent = (WalletGetBulletinEvent) iEvent;
        this.f345002d = walletGetBulletinEvent;
        this.f345003e = walletGetBulletinEvent.f52296g.f212979a;
        long jLongValue = ((Long) rg0.j1.u().d().m(y2.USERINFO_WALLET_BULLETIN_GET_TIME_LONG, 0L)).longValue();
        long time = new Date().getTime();
        long jLongValue2 = ((Long) rg0.j1.u().d().m(y2.USERINFO_WALLET_BULLETIN_UPDATE_INTERVAL_LONG, 600000L)).longValue();
        if (time - jLongValue > (jLongValue2 > 0 ? jLongValue2 : 600000L) || x8.K0(this.f345003e)) {
            m2.j("MicroMsg.WalletGetBulletinEventListener", "data is out of date,do NetSceneGetBannerInfo for update", null);
            jf4.g gVar = new jf4.g();
            rg0.j1.i();
            com.tencent.mm.modelbase.s1 s1Var = rg0.j1.n().f345592b;
            s1Var.a(385, this);
            s1Var.g(gVar);
            return true;
        }
        if (!x8.K0(this.f345003e)) {
            m2.j("MicroMsg.WalletGetBulletinEventListener", "get bulletin data from db", null);
            b();
            return true;
        }
        m2.e("MicroMsg.WalletGetBulletinEventListener", "mScene is null", null);
        Runnable runnable = this.f345002d.f181874d;
        if (runnable != null) {
            runnable.run();
        }
        Runnable runnable2 = this.f345002d.f52296g.f212980b;
        if (runnable2 != null) {
            runnable2.run();
        }
        this.f345002d = null;
        return true;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        m2.j("MicroMsg.WalletGetBulletinEventListener", "NetSceneGetBannerInfo resp,errType = " + i16 + ";errCode=" + i17, null);
        rg0.j1.i();
        rg0.j1.n().f345592b.s(385, this);
        rg0.j1.i();
        rg0.j1.u().d().x(y2.USERINFO_WALLET_BULLETIN_GET_TIME_LONG, Long.valueOf(new Date().getTime()));
        b();
    }
}
