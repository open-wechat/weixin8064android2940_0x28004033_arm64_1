package g63;

import android.content.Context;
import b30.a;
import bv4.n0;
import bv4.w;
import com.tencent.matrix.lifecycle.supervisor.AppUIForegroundOwner;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.BypCommonBizMMECCardHolderEntranceNotifyEvent;
import com.tencent.mm.autogen.events.BypCommonBizMMECRedDotNotifyEvent;
import com.tencent.mm.plugin.mmec.service.PluginMMEcFeatureService$notifyEntranceListener$1;
import com.tencent.mm.plugin.mmec.service.PluginMMEcFeatureService$notifyRedDotListener$1;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import f63.b;
import f63.d;
import g63.q;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.o;
import rg0.j1;
import u01.v0;
import u01.w0;
import u01.x0;
import urgen.ur_C563.UR_379F;
import wq4.dr;
import z20.e;

@cv4.b
/* loaded from: classes8.dex */
public final class q extends w implements d50.j {

    /* renamed from: n, reason: collision with root package name */
    public static final long f236228n;

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f236229o = 0;

    /* renamed from: d, reason: collision with root package name */
    public final q3 f236230d = new q3("MMEcInit-Handler");

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f236231e = oh5.h.a(p.f236227d);

    /* renamed from: f, reason: collision with root package name */
    public final PluginMMEcFeatureService$notifyEntranceListener$1 f236232f;

    /* renamed from: g, reason: collision with root package name */
    public final PluginMMEcFeatureService$notifyRedDotListener$1 f236233g;

    /* renamed from: h, reason: collision with root package name */
    public long f236234h;

    /* renamed from: i, reason: collision with root package name */
    public final dr f236235i;

    /* renamed from: m, reason: collision with root package name */
    public final CopyOnWriteArraySet f236236m;

    static {
        int i16 = xk5.a.f424571f;
        f236228n = xk5.a.d(xk5.c.d(6, xk5.d.f424577i), xk5.d.f424574f);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.tencent.mm.plugin.mmec.service.PluginMMEcFeatureService$notifyEntranceListener$1] */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.tencent.mm.plugin.mmec.service.PluginMMEcFeatureService$notifyRedDotListener$1] */
    public q() {
        AppUIForegroundOwner.INSTANCE.addLifecycleCallback(new l(this));
        final b0 b0Var = b0.f50648d;
        this.f236232f = new IListener<BypCommonBizMMECCardHolderEntranceNotifyEvent>(b0Var) { // from class: com.tencent.mm.plugin.mmec.service.PluginMMEcFeatureService$notifyEntranceListener$1
            {
                this.__eventId = 1178720674;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                BypCommonBizMMECCardHolderEntranceNotifyEvent event = (BypCommonBizMMECCardHolderEntranceNotifyEvent) iEvent;
                o.g(event, "event");
                int i16 = q.f236229o;
                q qVar = this.f139968d;
                qVar.f236230d.post(new g63.o(false, qVar, "notify"));
                return true;
            }
        };
        this.f236233g = new IListener<BypCommonBizMMECRedDotNotifyEvent>(b0Var) { // from class: com.tencent.mm.plugin.mmec.service.PluginMMEcFeatureService$notifyRedDotListener$1
            {
                this.__eventId = 82275100;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                BypCommonBizMMECRedDotNotifyEvent event = (BypCommonBizMMECRedDotNotifyEvent) iEvent;
                o.g(event, "event");
                int i16 = q.f236229o;
                d dVarAa = this.f139969d.aa();
                byte[] bufferCtx = event.f51364g.f213114a;
                o.f(bufferCtx, "bufferCtx");
                dVarAa.getClass();
                StringBuilder sb6 = new StringBuilder("[onRedDotNotify] bufferCtx=");
                sb6.append(bufferCtx.length);
                sb6.append(" isAfterMMEcInit=");
                sb6.append(dVarAa.f226100a);
                sb6.append(" pendingSyncList=");
                ConcurrentLinkedQueue concurrentLinkedQueue = dVarAa.f226101b;
                sb6.append(concurrentLinkedQueue.size());
                m2.j("MMEcRedDotHandler", sb6.toString(), null);
                if (!dVarAa.f226100a) {
                    concurrentLinkedQueue.add(new b(bufferCtx));
                    return true;
                }
                w0 w0VarAa = ((a) ((e) n0.c(e.class))).aa();
                if (w0VarAa == null) {
                    return true;
                }
                UR_379F.UR_6FB1(((x0) w0VarAa).getCppPointer(), 11L, 5L, bufferCtx);
                return true;
            }
        };
        this.f236235i = new dr();
        this.f236236m = new CopyOnWriteArraySet();
    }

    public final f63.d aa() {
        return (f63.d) ((oh5.n) this.f236231e).getValue();
    }

    public final void da(dr drVar) {
        String strV = j1.u().d().v(y2.USERINFO_MMEC_NEW_CARD_ENTRANCE_STRING, "");
        if (strV != null) {
            try {
                drVar.parseFrom(x8.h(strV));
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
    }

    public final String fa(dr drVar) {
        kotlin.jvm.internal.o.g(drVar, "<this>");
        StringBuilder sb6 = new StringBuilder("[show_type=");
        sb6.append(drVar.f397520d);
        sb6.append(" need_preload=");
        sb6.append(drVar.f397522f);
        sb6.append(" jump_info=");
        sb6.append(drVar.f397521e != null);
        sb6.append(']');
        return sb6.toString();
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountInitialized(context);
        alive();
        alive();
        dr drVar = this.f236235i;
        da(drVar);
        m2.j("PluginMMEcFeatureService", "[onAccountInitialized] " + fa(drVar), null);
        this.f236230d.post(new o(false, this, "onAccountInitialized"));
        z20.e eVar = (z20.e) n0.c(z20.e.class);
        f63.d handler = aa();
        ((b30.a) eVar).getClass();
        kotlin.jvm.internal.o.g(handler, "handler");
        v0.f368756a.add(handler);
        ((b30.a) ((z20.e) n0.c(z20.e.class))).da();
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountReleased(context);
        dead();
        dead();
        z20.e eVar = (z20.e) n0.c(z20.e.class);
        f63.d handler = aa();
        ((b30.a) eVar).getClass();
        kotlin.jvm.internal.o.g(handler, "handler");
        v0.f368756a.remove(handler);
        this.f236230d.removeCallbacksAndMessages(null);
    }
}
