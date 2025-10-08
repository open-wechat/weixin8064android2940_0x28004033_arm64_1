package av;

import android.content.Context;
import com.tencent.mm.autogen.events.BeforeAggressiveCleanCacheEvent;
import com.tencent.mm.feature.brandservice.MagicDynamicCardFeatureService$preCleanFileEvent$1;
import com.tencent.mm.plugin.magicbrush.j4;
import com.tencent.mm.plugin.magicbrush.t6;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import cv.l1;
import dl.q0;
import kotlin.jvm.internal.o;

@cv4.b(dependencies = {j4.class})
/* loaded from: classes8.dex */
public final class h2 extends bv4.w {

    /* renamed from: d, reason: collision with root package name */
    public final MagicDynamicCardFeatureService$preCleanFileEvent$1 f9428d;

    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.mm.feature.brandservice.MagicDynamicCardFeatureService$preCleanFileEvent$1] */
    public h2() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f9428d = new IListener<BeforeAggressiveCleanCacheEvent>(b0Var) { // from class: com.tencent.mm.feature.brandservice.MagicDynamicCardFeatureService$preCleanFileEvent$1
            {
                this.__eventId = 1489935310;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                BeforeAggressiveCleanCacheEvent event = (BeforeAggressiveCleanCacheEvent) iEvent;
                o.g(event, "event");
                q0 q0Var = event.f51346g;
                boolean z16 = (q0Var.f213888a & 1) != 0;
                m2.j("MicroMsg.MagicDynamicCardFeatureService", "hy: received clean event, flag is " + q0Var.f213888a + ", is system " + z16, null);
                if (z16) {
                    l1.f206256a.b("cleanSystemFiles");
                }
                return false;
            }
        };
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountInitialized(context);
        alive();
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountReleased(context);
        dead();
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onCreate(context);
        t6 t6Var = (t6) ((j4) bv4.n0.c(j4.class));
        t6Var.Ia("MagicAdBrandService", e2.f9410a);
        t6Var.Ia("MagicBrandService", f2.f9414a);
        t6Var.Ia("MagicFinderCard", g2.f9423a);
    }
}
