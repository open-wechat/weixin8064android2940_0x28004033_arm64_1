package ho1;

import com.tencent.mm.autogen.events.CleanWxFileIndexEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes6.dex */
public final class j extends com.tencent.mm.sdk.event.n {
    public j() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        CleanWxFileIndexEvent event = (CleanWxFileIndexEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        n.a(i.f263661d);
        return true;
    }
}
