package bn1;

import android.app.Activity;
import com.tencent.mm.autogen.events.BannerOnInitEvent;
import com.tencent.mm.autogen.events.BannerToAddEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class a extends n {
    public a() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        BannerOnInitEvent event = (BannerOnInitEvent) iEvent;
        o.g(event, "event");
        BannerToAddEvent bannerToAddEvent = new BannerToAddEvent();
        Activity activity = event.f51344g.f213729a;
        o.f(activity, "activity");
        bannerToAddEvent.f51345g.f213802c = new xm1.b(activity);
        bannerToAddEvent.e();
        return false;
    }
}
