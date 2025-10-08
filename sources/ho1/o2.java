package ho1;

import com.tencent.mm.autogen.events.WxFileIndexDirtyEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes7.dex */
public final class o2 extends com.tencent.mm.sdk.event.n {
    public o2() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        WxFileIndexDirtyEvent event = (WxFileIndexDirtyEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        long j16 = event.f52340g.f214697a;
        if (j16 <= 0) {
            return true;
        }
        vl1.x.f384279a.p(j16);
        return true;
    }
}
