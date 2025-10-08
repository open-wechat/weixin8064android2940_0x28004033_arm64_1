package rj2;

import ah0.v;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.SnsPostInfoEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import kotlin.jvm.internal.o;
import rj2.m;

/* loaded from: classes2.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f346589d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(p pVar) {
        super(0);
        this.f346589d = pVar;
    }

    @Override // di5.a
    public Object invoke() {
        final b0 b0Var = b0.f50648d;
        final p pVar = this.f346589d;
        return new IListener<SnsPostInfoEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.publish.FinderPublishFeatureService$snsPostListener$2$1
            {
                this.__eventId = 1901115748;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsPostInfoEvent event = (SnsPostInfoEvent) iEvent;
                o.g(event, "event");
                v.V(new m(pVar, event));
                return true;
            }
        };
    }
}
