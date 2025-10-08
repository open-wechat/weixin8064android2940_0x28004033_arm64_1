package jr;

import android.os.SystemClock;
import com.tencent.mm.autogen.events.UpdateFindEntryEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public class j extends com.tencent.mm.sdk.event.n {
    public j() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        x01.e eVarValueOf;
        x01.f fVarFa = x01.f.fa();
        List list = ((UpdateFindEntryEvent) iEvent).f52256g.f214189a;
        fVarFa.getClass();
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Iterator it = list.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            try {
                eVarValueOf = x01.e.valueOf((String) it.next());
            } catch (IllegalArgumentException unused) {
            }
            if (eVarValueOf == null) {
                eVarValueOf = null;
            }
            if (eVarValueOf != null) {
                i16 |= 1 << eVarValueOf.f419123d;
            }
        }
        fVarFa.f419124d = i16;
        m2.j("MicroMsg.AiRedDotData", "noteFindEntry [%d] [%s] cost[%d]", Integer.valueOf(i16), list, Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        return false;
    }
}
