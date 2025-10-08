package sc1;

import com.tencent.mm.plugin.appbrand.ui.authrize.OnWxaAuthorizeScopeModifyEvent;
import com.tencent.mm.plugin.appbrand.ui.privacy.manage.AppBrandAuthorizeScopeModifyObserver$listener$1;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import rd5.t0;
import sc1.b;

/* loaded from: classes4.dex */
public final class c implements c65.a {

    /* renamed from: d, reason: collision with root package name */
    public final di5.l f354671d;

    /* renamed from: e, reason: collision with root package name */
    public final AppBrandAuthorizeScopeModifyObserver$listener$1 f354672e;

    /* JADX WARN: Type inference failed for: r0v2, types: [com.tencent.mm.plugin.appbrand.ui.privacy.manage.AppBrandAuthorizeScopeModifyObserver$listener$1, com.tencent.mm.sdk.event.IListener] */
    public c(c65.b lifeCycleKeeper, di5.l onAuthorizeScopeModify) {
        kotlin.jvm.internal.o.g(lifeCycleKeeper, "lifeCycleKeeper");
        kotlin.jvm.internal.o.g(onAuthorizeScopeModify, "onAuthorizeScopeModify");
        this.f354671d = onAuthorizeScopeModify;
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        ?? r06 = new IListener<OnWxaAuthorizeScopeModifyEvent>(b0Var) { // from class: com.tencent.mm.plugin.appbrand.ui.privacy.manage.AppBrandAuthorizeScopeModifyObserver$listener$1
            {
                this.__eventId = -784719901;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                OnWxaAuthorizeScopeModifyEvent event = (OnWxaAuthorizeScopeModifyEvent) iEvent;
                o.g(event, "event");
                ((t0) t0.f344539d).B(new b(this.f84711d, event));
                return true;
            }
        };
        this.f354672e = r06;
        lifeCycleKeeper.keep(this);
        r06.alive();
    }

    @Override // c65.a
    public void dead() {
        m2.j("MicroMsg.AppBrandAuthorizeScopeModifyObserver", "dead", null);
        dead();
    }
}
