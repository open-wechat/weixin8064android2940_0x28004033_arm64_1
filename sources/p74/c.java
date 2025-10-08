package p74;

import b94.d1;
import b94.e1;
import b94.f1;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.TingFloatBallAddedChangedEvent;
import com.tencent.mm.plugin.ting.floatball.TingMinimizeManagerJava$floatballEventListener$1;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.unit_rc.BaseObject;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.o;
import urgen.ur_0025.UR_EEA5;

/* loaded from: classes9.dex */
public final class c extends BaseObject implements f1 {

    /* renamed from: d, reason: collision with root package name */
    public final CopyOnWriteArraySet f325663d = new CopyOnWriteArraySet();

    /* renamed from: e, reason: collision with root package name */
    public final TingMinimizeManagerJava$floatballEventListener$1 f325664e;

    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.mm.plugin.ting.floatball.TingMinimizeManagerJava$floatballEventListener$1] */
    public c() {
        final b0 b0Var = b0.f50648d;
        this.f325664e = new IListener<TingFloatBallAddedChangedEvent>(b0Var) { // from class: com.tencent.mm.plugin.ting.floatball.TingMinimizeManagerJava$floatballEventListener$1
            {
                this.__eventId = 1371600873;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                TingFloatBallAddedChangedEvent event = (TingFloatBallAddedChangedEvent) iEvent;
                o.g(event, "event");
                Iterator it = this.f164691d.f325663d.iterator();
                while (it.hasNext()) {
                    d1 d1Var = (d1) it.next();
                    UR_EEA5.UR_DF9F(((e1) d1Var).getCppPointer(), event.f52235g.f214686a);
                }
                return false;
            }
        };
    }
}
