package t24;

import com.tencent.mm.autogen.events.ExtVoiceTransformTextResultEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.e9;
import dw0.r0;
import dw0.w0;

/* loaded from: classes7.dex */
public class l extends n {
    public l() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ExtVoiceTransformTextResultEvent extVoiceTransformTextResultEvent = (ExtVoiceTransformTextResultEvent) iEvent;
        if (extVoiceTransformTextResultEvent == null) {
            return false;
        }
        e9 e9Var = extVoiceTransformTextResultEvent.f51568g;
        if (x8.K0(e9Var.f212688a)) {
            m2.e("MicroMsg.VoiceTransformResultClickEventListener", "fileName is null", null);
            return false;
        }
        w0 w0VarT0 = r0.ga().t0(e9Var.f212688a);
        if (w0VarT0 == null) {
            m2.e("MicroMsg.VoiceTransformResultClickEventListener", "voiceInfo is null", null);
            return false;
        }
        k.a(w0VarT0.f216736d, 0, 0, 0, e9Var.f212689b);
        return true;
    }
}
