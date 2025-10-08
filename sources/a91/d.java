package a91;

import com.tencent.mm.autogen.events.ChangeLanguageEvent;
import com.tencent.mm.plugin.appbrand.task.s0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class d extends n {
    public d() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ChangeLanguageEvent event = (ChangeLanguageEvent) iEvent;
        o.g(event, "event");
        String language = event.f51378g.f214436a;
        o.f(language, "language");
        s0.f83978h.a().M(new a(language));
        return false;
    }
}
