package nx;

import android.content.Context;
import com.tencent.mm.autogen.events.BypCommonBizMMECCardHolderEntranceNotifyEvent;
import com.tencent.mm.feature.ecs.PluginEcs$notifyEntranceListener$1;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import sx.f;

@cv4.b
/* loaded from: classes8.dex */
public final class d1 extends bv4.w {

    /* renamed from: d, reason: collision with root package name */
    public final c1 f314929d = new c1();

    /* renamed from: e, reason: collision with root package name */
    public final PluginEcs$notifyEntranceListener$1 f314930e;

    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.mm.feature.ecs.PluginEcs$notifyEntranceListener$1] */
    public d1() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f314930e = new IListener<BypCommonBizMMECCardHolderEntranceNotifyEvent>(b0Var) { // from class: com.tencent.mm.feature.ecs.PluginEcs$notifyEntranceListener$1
            {
                this.__eventId = 1178720674;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                BypCommonBizMMECCardHolderEntranceNotifyEvent event = (BypCommonBizMMECCardHolderEntranceNotifyEvent) iEvent;
                o.g(event, "event");
                f.a(f.f359444a, 3, null, 2, null);
                return true;
            }
        };
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        m2.j("MicroMsg.PluginEcs", "onAccountInitialized", null);
        super.onAccountInitialized(context);
        this.f314929d.alive();
        alive();
        sx.f.a(sx.f.f359444a, 2, null, 2, null);
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        m2.j("MicroMsg.PluginEcs", "onAccountReleased", null);
        this.f314929d.dead();
        dead();
    }
}
