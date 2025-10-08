package sz;

import com.tencent.mm.autogen.events.BannerOnInitEvent;
import com.tencent.mm.autogen.events.BannerToAddEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public class a extends com.tencent.mm.sdk.event.n {
    public a() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        m2.j("MicroMsg.ExptReportService", "%d banner on init ", Integer.valueOf(((ny1.b) bv4.n0.c(ny1.b.class)).hashCode()));
        BannerToAddEvent bannerToAddEvent = new BannerToAddEvent();
        bannerToAddEvent.f51345g.f213802c = new com.tencent.mm.plugin.expt.ui.z(((BannerOnInitEvent) iEvent).f51344g.f213729a);
        bannerToAddEvent.e();
        return false;
    }
}
