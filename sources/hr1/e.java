package hr1;

import com.tencent.mm.autogen.events.KvReportEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import dl.ki;

/* loaded from: classes11.dex */
public class e extends n {
    public e() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ki kiVar = ((KvReportEvent) iEvent).f51807g;
        String str = kiVar.f213419b;
        int i16 = (int) kiVar.f213418a;
        a.b bVarC = a.b.c();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!bVarC.f17a) {
            return false;
        }
        j6.a.f().a(str, "", jCurrentTimeMillis, 0, i16);
        return false;
    }
}
