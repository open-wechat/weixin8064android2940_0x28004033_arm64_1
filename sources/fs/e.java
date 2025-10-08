package fs;

import com.tencent.mm.autogen.events.GetAppSettingEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import qd3.p;

/* loaded from: classes9.dex */
public class e extends n {
    public e() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        p.ya().b(((GetAppSettingEvent) iEvent).f51726g.f213031a);
        return false;
    }
}
