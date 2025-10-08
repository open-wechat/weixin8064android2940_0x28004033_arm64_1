package wr;

import com.tencent.mm.app.h7;
import com.tencent.mm.app.n7;
import com.tencent.mm.autogen.events.GetDisasterInfoEvent;
import com.tencent.mm.sdk.event.IEvent;
import dl.sf;

/* loaded from: classes11.dex */
public class s3 extends com.tencent.mm.sdk.event.n {
    public s3() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        sf sfVar;
        GetDisasterInfoEvent getDisasterInfoEvent = (GetDisasterInfoEvent) iEvent;
        n7 n7Var = n7.f50963f;
        if (getDisasterInfoEvent == null || (sfVar = getDisasterInfoEvent.f51737g) == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WorkerProfile", "summerdiz GetDisasterInfoEvent event null ret false", null);
            return false;
        }
        int i16 = sfVar.f214087a;
        boolean z16 = sfVar.f214088b;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WorkerProfile", "summerdiz GetDisasterInfoEvent callback event noticeid[%d], manualauthSucc[%b]", Integer.valueOf(i16), Boolean.valueOf(z16));
        rg0.j1.e().j(new h7(i16, z16));
        return false;
    }
}
