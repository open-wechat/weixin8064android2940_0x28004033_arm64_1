package ml4;

import com.tencent.mm.autogen.events.BannerOnInitEvent;
import com.tencent.mm.autogen.events.BannerToAddEvent;
import com.tencent.mm.plugin.wenote.ui.nativenote.z1;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes7.dex */
public class a extends com.tencent.mm.sdk.event.n {
    public a() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        BannerToAddEvent bannerToAddEvent = new BannerToAddEvent();
        bannerToAddEvent.f51345g.f213802c = new z1(((BannerOnInitEvent) iEvent).f51344g.f213729a);
        bannerToAddEvent.e();
        return false;
    }
}
