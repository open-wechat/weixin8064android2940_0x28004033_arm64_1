package hz0;

import com.tencent.mm.autogen.events.CloseAAUrgeNotifyEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.x8;
import dl.e3;

/* loaded from: classes10.dex */
public class f extends com.tencent.mm.sdk.event.n {
    public f() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        CloseAAUrgeNotifyEvent closeAAUrgeNotifyEvent = (CloseAAUrgeNotifyEvent) iEvent;
        if (x8.K0(closeAAUrgeNotifyEvent.f51412g.f212680a)) {
            return false;
        }
        e3 e3Var = closeAAUrgeNotifyEvent.f51412g;
        if (x8.K0(e3Var.f212681b)) {
            return false;
        }
        new jz0.d(e3Var.f212680a, e3Var.f212681b).j().i(new e(this, closeAAUrgeNotifyEvent));
        return false;
    }
}
