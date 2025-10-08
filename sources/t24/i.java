package t24;

import com.tencent.mm.autogen.events.ExtVoiceTransformTextClickEvent;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.d9;
import dw0.r0;
import dw0.w0;

/* loaded from: classes7.dex */
public class i extends n {
    public i() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ExtVoiceTransformTextClickEvent extVoiceTransformTextClickEvent = (ExtVoiceTransformTextClickEvent) iEvent;
        if (extVoiceTransformTextClickEvent == null) {
            return false;
        }
        d9 d9Var = extVoiceTransformTextClickEvent.f51567g;
        if (x8.K0(d9Var.f212582a)) {
            m2.e("MicroMsg.VoiceTransformTextClickEventListener", "fileName is null", null);
            return false;
        }
        w0 w0VarT0 = r0.ga().t0(d9Var.f212582a);
        if (w0VarT0 == null) {
            m2.e("MicroMsg.VoiceTransformTextClickEventListener", "voiceInfo is null", null);
            return false;
        }
        int i16 = d9Var.f212583b;
        if (i16 == 1 || i16 == 2) {
            String str = w0VarT0.f216736d;
            int i17 = d9Var.f212584c;
            m2.j("MicroMsg.VoiceTransformTextReporter", "reportTransformTextClick voiceId: %s, clickScene: %d", str, Integer.valueOf(i17));
            g0.INSTANCE.c(14220, Integer.valueOf(i17), 0, 0, 0, 0, 0, 0, str);
        } else if (i16 == 3) {
            String str2 = w0VarT0.f216736d;
            int i18 = d9Var.f212584c;
            m2.j("MicroMsg.VoiceTransformTextReporter", "reportTransformTextDoubleClick voiceId: %s, clickScene: %d", str2, Integer.valueOf(i18));
            g0.INSTANCE.c(14220, 0, Integer.valueOf(i18), 0, 0, 0, 0, 0, str2);
        }
        return true;
    }
}
