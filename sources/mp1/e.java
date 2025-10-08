package mp1;

import com.tencent.mm.autogen.events.VoipCallEvent;
import com.tencent.mm.autogen.events.VoipEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import dl.t00;

/* loaded from: classes11.dex */
public class e extends n {
    public e() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        VoipCallEvent voipCallEvent = (VoipCallEvent) iEvent;
        if (voipCallEvent instanceof VoipCallEvent) {
            t00 t00Var = voipCallEvent.f52282g;
            VoipEvent voipEvent = new VoipEvent();
            voipEvent.f52286g.f214525b = 2;
            voipEvent.e();
            t00Var.f214138a = voipEvent.f52287h.f214616b || gp.b.H();
        }
        return false;
    }
}
