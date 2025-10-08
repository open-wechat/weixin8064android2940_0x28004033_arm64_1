package rm1;

import com.tencent.mm.plugin.card.ui.v2.CardTicketListUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class o1 implements j11.z0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CardTicketListUI f347060a;

    public o1(CardTicketListUI cardTicketListUI) {
        this.f347060a = cardTicketListUI;
    }

    @Override // j11.z0
    public void a() {
        m2.j("MicroMsg.CardTicketListUI", "onAppBrandProcessDied", null);
        int i16 = CardTicketListUI.C;
        this.f347060a.P6(true);
    }

    @Override // j11.z0
    public void b() {
        m2.j("MicroMsg.CardTicketListUI", "onAppBrandPreconditionError", null);
    }

    @Override // j11.z0
    public void c(String str) {
        m2.j("MicroMsg.CardTicketListUI", "onTriggerHalfScreenShare", null);
    }

    @Override // j11.z0
    public void d() {
        m2.j("MicroMsg.CardTicketListUI", "onAppBrandUIEnter", null);
    }

    @Override // j11.z0
    public void e(boolean z16) {
        m2.j("MicroMsg.CardTicketListUI", "onAppBrandUIExit(isFinish=" + z16 + ')', null);
        int i16 = CardTicketListUI.C;
        this.f347060a.P6(true);
    }
}
