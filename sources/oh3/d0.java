package oh3;

import com.tencent.mm.autogen.events.QueryRecordMsgMediaListEvent;
import com.tencent.mm.sdk.event.IEvent;
import dl.gp;
import java.util.Iterator;
import wq4.zk0;

/* loaded from: classes7.dex */
public class d0 extends com.tencent.mm.sdk.event.n {
    public d0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        QueryRecordMsgMediaListEvent queryRecordMsgMediaListEvent = (QueryRecordMsgMediaListEvent) iEvent;
        gp gpVar = queryRecordMsgMediaListEvent.f51985g;
        String str = gpVar.f212949a;
        long j16 = gpVar.f212950b;
        String str2 = gpVar.f212951c;
        Iterator it = g2.A(str).f409735f.iterator();
        String str3 = "";
        while (it.hasNext()) {
            str3 = str3 + g2.t((zk0) it.next(), str2, j16, 1) + ":";
        }
        queryRecordMsgMediaListEvent.f51986h.f213059a = str3;
        return true;
    }
}
