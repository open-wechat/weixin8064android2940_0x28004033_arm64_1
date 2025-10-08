package kt4;

import at4.g;
import com.tencent.mm.sdk.event.pending.StoragePendingEventNotifier;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import oh5.h;
import oh5.n;
import ph5.b0;
import ph5.d0;

/* loaded from: classes6.dex */
public final class e extends g implements ws4.b {

    /* renamed from: a */
    public final oh5.g f294031a = h.a(new d(this));

    @Override // at4.g
    /* renamed from: a */
    public void notify(c event) {
        o.g(event, "event");
        StoragePendingEventNotifier storagePendingEventNotifier = (StoragePendingEventNotifier) ((n) this.f294031a).getValue();
        storagePendingEventNotifier.getClass();
        storagePendingEventNotifier.a().sendMessage(storagePendingEventNotifier.a().obtainMessage(1, 1, 0, event));
    }

    @Override // at4.g
    public String getLogTag() {
        return "MicroMsg.Mvvm.StorageObserverOwner@" + hashCode();
    }

    @Override // ws4.b
    public void handleEvent(List eventList) {
        c cVar;
        o.g(eventList, "eventList");
        if (eventList.size() == 1) {
            cVar = (c) eventList.get(0);
        } else {
            if (m2.g() <= 1) {
                getLogTag();
                ArrayList arrayList = new ArrayList(d0.q(eventList, 10));
                Iterator it = eventList.iterator();
                while (it.hasNext()) {
                    arrayList.add(((c) it.next()).f294026b);
                }
                arrayList.toString();
            }
            b bVar = b.f294019b;
            c cVar2 = new c(b.f294023f, "BATCH_PENDING_KEY", getLogTag());
            cVar2.f294029e = new HashMap();
            Iterator it5 = eventList.iterator();
            while (it5.hasNext()) {
                c cVar3 = (c) it5.next();
                HashMap map = cVar2.f294029e;
                if (map != null) {
                }
            }
            cVar = cVar2;
        }
        super.notify(b0.c(cVar));
    }

    @Override // at4.g
    public void notify(List eventList) {
        o.g(eventList, "eventList");
        b bVar = b.f294019b;
        c cVar = new c(b.f294023f, "BATCH_PENDING_KEY", getLogTag());
        cVar.f294029e = new HashMap();
        Iterator it = eventList.iterator();
        while (it.hasNext()) {
            c cVar2 = (c) it.next();
            HashMap map = cVar.f294029e;
            if (map != null) {
            }
        }
        notify(cVar);
    }
}
