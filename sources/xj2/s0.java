package xj2;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.replay.FinderLiveReplayPresenter$feedChangeListener$1;
import com.tencent.mm.plugin.finder.replay.FinderLiveReplayViewCallback;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import dl.ka;
import kotlin.jvm.internal.o;
import xj2.o1;
import xj2.q;
import xj2.s0;
import xj2.t1;

/* loaded from: classes3.dex */
public final class s0 implements p {

    /* renamed from: d, reason: collision with root package name */
    public final Activity f424226d;

    /* renamed from: e, reason: collision with root package name */
    public final Intent f424227e;

    /* renamed from: f, reason: collision with root package name */
    public BaseFeedLoader f424228f;

    /* renamed from: g, reason: collision with root package name */
    public q f424229g;

    /* renamed from: h, reason: collision with root package name */
    public final FinderLiveReplayPresenter$feedChangeListener$1 f424230h;

    /* JADX WARN: Type inference failed for: r3v1, types: [com.tencent.mm.plugin.finder.replay.FinderLiveReplayPresenter$feedChangeListener$1] */
    public s0(Activity context, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(intent, "intent");
        this.f424226d = context;
        this.f424227e = intent;
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f424230h = new IListener<FeedUpdateEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.replay.FinderLiveReplayPresenter$feedChangeListener$1
            {
                this.__eventId = 439877283;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                q qVar;
                FeedUpdateEvent event = (FeedUpdateEvent) iEvent;
                o.g(event, "event");
                ka kaVar = event.f51600g;
                int i16 = kaVar.f213390b;
                s0 s0Var = this.f117982d;
                if (i16 != 14) {
                    if (i16 != 24 || (qVar = s0Var.f424229g) == null) {
                        return false;
                    }
                    FinderLiveReplayViewCallback finderLiveReplayViewCallback = (FinderLiveReplayViewCallback) qVar;
                    finderLiveReplayViewCallback.f117987h.post(new o1(finderLiveReplayViewCallback, kaVar.f213389a));
                    return false;
                }
                long j16 = kaVar.f213389a;
                q qVar2 = s0Var.f424229g;
                if (qVar2 == null) {
                    return false;
                }
                FinderLiveReplayViewCallback finderLiveReplayViewCallback2 = (FinderLiveReplayViewCallback) qVar2;
                finderLiveReplayViewCallback2.f117987h.post(new t1(finderLiveReplayViewCallback2, j16));
                return false;
            }
        };
    }

    @Override // gj2.a
    public void onDetach() {
        s65.u uVar;
        BaseFeedLoader baseFeedLoader;
        q qVar = this.f424229g;
        if (qVar != null && (uVar = (s65.u) ((oh5.n) ((FinderLiveReplayViewCallback) qVar).f117989m).getValue()) != null && (baseFeedLoader = this.f424228f) != null) {
            baseFeedLoader.unregister(uVar);
        }
        dead();
    }
}
