package sl1;

import bv4.n0;
import com.tencent.mm.autogen.events.BypNotifyActionEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.po;

/* loaded from: classes9.dex */
public final class g extends com.tencent.mm.sdk.event.n {
    public g() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        di5.a aVar;
        BypNotifyActionEvent event = (BypNotifyActionEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        m2.j("BypSyncNewNotifyEventListener", "Get a BypNotifyActionEvent notifyAction=" + event.f51366g.f213372a, null);
        if (event.f51366g.f213372a == 2) {
            po poVar = new po();
            poVar.parseFrom(event.f51366g.f213373b);
            m2.j("BypSyncNewNotifyEventListener", "Get a BypNotifyActionEvent sync_all_selector=" + poVar.f407541f + ", selector=" + poVar.f407539d, null);
            if (poVar.f407539d.contains(1)) {
                uv.a aVar2 = uv.a.f376162a;
                if (!uv.a.f376164c && !uv.a.f376163b) {
                    synchronized (aVar2) {
                        if (!uv.a.f376164c && !uv.a.f376163b) {
                            uv.a.f376163b = true;
                            boolean z16 = uv.a.f376165d != null;
                            if (z16 && (aVar = uv.a.f376165d) != null) {
                                aVar.invoke();
                            }
                        }
                    }
                }
            }
            if (poVar.f407541f) {
                m2.j("BypSyncNewNotifyEventListener", "sync_all_selector true", null);
                nl1.l lVar = ((nl1.d) ((ol1.t) n0.c(ol1.t.class))).f312646d;
                if (lVar == null) {
                    kotlin.jvm.internal.o.o("syncExtension");
                    throw null;
                }
                nl1.l.b(lVar, nl1.a.f312643b, nl1.g.f312653g, false, 0, 12, null);
            } else {
                nl1.l lVar2 = ((nl1.d) ((ol1.t) n0.c(ol1.t.class))).f312646d;
                if (lVar2 == null) {
                    kotlin.jvm.internal.o.o("syncExtension");
                    throw null;
                }
                LinkedList selector = poVar.f407539d;
                kotlin.jvm.internal.o.f(selector, "selector");
                nl1.l.b(lVar2, selector, nl1.g.f312653g, false, 0, 12, null);
            }
        }
        return true;
    }
}
