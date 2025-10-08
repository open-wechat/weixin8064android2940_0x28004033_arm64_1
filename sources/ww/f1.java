package ww;

import android.content.Context;
import com.tencent.mm.autogen.events.BypCommonBizMMTypingTicketNotifyEvent;
import com.tencent.mm.feature.common.MMTypingFeatureService$typingNotifyListener$1;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import kotlin.jvm.internal.o;
import rg0.j1;
import ww.f1;

@cv4.b
/* loaded from: classes4.dex */
public final class f1 extends bv4.w implements hs.e0 {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f417685d = oh5.h.a(d1.f417673d);

    /* renamed from: e, reason: collision with root package name */
    public final MMTypingFeatureService$typingNotifyListener$1 f417686e;

    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.mm.feature.common.MMTypingFeatureService$typingNotifyListener$1] */
    public f1() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f417686e = new IListener<BypCommonBizMMTypingTicketNotifyEvent>(b0Var) { // from class: com.tencent.mm.feature.common.MMTypingFeatureService$typingNotifyListener$1
            {
                this.__eventId = -1889773009;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                BypCommonBizMMTypingTicketNotifyEvent event = (BypCommonBizMMTypingTicketNotifyEvent) iEvent;
                o.g(event, "event");
                long jT = j1.u().d().t(y2.USERINFO_BYP_INFO_KEY_LONG_SYNC, 0L);
                m2.j("MMTypingFeatureService", "typingNotifyListener callback!! docgi syncKey=" + jT, null);
                f1.aa(this.f62178d, jT, 3);
                return true;
            }
        };
    }

    public static final void aa(f1 f1Var, long j16, int i16) {
        f1Var.getClass();
        LifecycleScope lifecycleScope = rg0.j1.b().f345549g.f345451e;
        if (lifecycleScope != null) {
            us4.i.d(lifecycleScope, null, new c1(j16, i16, f1Var, null), 1, null);
        }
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
        if (a3.q()) {
            tf1.k kVar = (tf1.k) bv4.n0.c(tf1.k.class);
            ((sf1.i) kVar).f355233d.x(new e1(this));
        }
    }
}
