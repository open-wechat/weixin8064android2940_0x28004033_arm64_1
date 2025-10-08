package aj3;

import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import zi3.p;
import zi3.q;

/* loaded from: classes10.dex */
public class e extends n {
    public e() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        CheckResUpdateCacheFileEvent checkResUpdateCacheFileEvent = (CheckResUpdateCacheFileEvent) iEvent;
        q.f445096c.f445065a.callback(checkResUpdateCacheFileEvent);
        p.f445095b.f445065a.callback(checkResUpdateCacheFileEvent);
        return false;
    }
}
