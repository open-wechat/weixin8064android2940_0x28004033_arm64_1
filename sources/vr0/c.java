package vr0;

import com.tencent.mm.autogen.events.BypCommonBizAIMediaGenerateCompleteEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class c extends com.tencent.mm.sdk.event.n {
    public c() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        BypCommonBizAIMediaGenerateCompleteEvent event = (BypCommonBizAIMediaGenerateCompleteEvent) iEvent;
        o.g(event, "event");
        m2.j("MicroMsg.BypCommonBizAIMediaGenerateCompleteEvent", "Received a BypCommonBizWebSearchRedDotEvent", null);
        b bVar = b.f385589a;
        boolean z16 = event.f51363g.f212978a;
        synchronized (bVar) {
            List list = (List) ((LinkedHashMap) b.f385590b).get(z16 ? a.f385586d : a.f385587e);
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((di5.a) it.next()).invoke();
                }
            }
        }
        return true;
    }
}
