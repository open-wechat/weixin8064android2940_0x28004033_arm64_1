package ut;

import com.tencent.mm.autogen.events.BannerOnInitEvent;
import com.tencent.mm.autogen.events.BannerToAddEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes7.dex */
public class a extends com.tencent.mm.sdk.event.n {
    public a() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        BannerOnInitEvent bannerOnInitEvent = (BannerOnInitEvent) iEvent;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BackupEventListener", "receive BannerOnInitEvent.", null);
        BannerToAddEvent bannerToAddEvent = new BannerToAddEvent();
        com.tencent.mm.plugin.backup.bakoldlogic.bakoldpcui.e eVar = new com.tencent.mm.plugin.backup.bakoldlogic.bakoldpcui.e(bannerOnInitEvent.f51344g.f213729a);
        dl.p0 p0Var = bannerToAddEvent.f51345g;
        p0Var.f213802c = eVar;
        p0Var.f213800a = false;
        bannerToAddEvent.e();
        BannerToAddEvent bannerToAddEvent2 = new BannerToAddEvent();
        dl.o0 o0Var = bannerOnInitEvent.f51344g;
        jg1.d dVar = new jg1.d(o0Var.f213729a);
        dl.p0 p0Var2 = bannerToAddEvent2.f51345g;
        p0Var2.f213802c = dVar;
        p0Var2.f213800a = false;
        bannerToAddEvent2.e();
        BannerToAddEvent bannerToAddEvent3 = new BannerToAddEvent();
        jg1.q qVar = new jg1.q(o0Var.f213729a);
        dl.p0 p0Var3 = bannerToAddEvent3.f51345g;
        p0Var3.f213802c = qVar;
        p0Var3.f213800a = false;
        bannerToAddEvent3.e();
        BannerToAddEvent bannerToAddEvent4 = new BannerToAddEvent();
        sg1.z zVar = new sg1.z(o0Var.f213729a);
        dl.p0 p0Var4 = bannerToAddEvent4.f51345g;
        p0Var4.f213802c = zVar;
        p0Var4.f213800a = false;
        bannerToAddEvent4.e();
        return false;
    }
}
