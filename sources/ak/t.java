package ak;

import com.tencent.mm.autogen.events.ExtVoiceMsgIdToFileNameEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.c9;

/* loaded from: classes9.dex */
public class t extends com.tencent.mm.sdk.event.n {
    public t() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ExtVoiceMsgIdToFileNameEvent extVoiceMsgIdToFileNameEvent = (ExtVoiceMsgIdToFileNameEvent) iEvent;
        if (dw0.r0.ga() == null) {
            StringBuilder sb6 = new StringBuilder("SubCoreVoice.getVoiceStg()");
            boolean z16 = x8.f182599a;
            sb6.append(new c4());
            m2.e("MicroMsg.ExtVoiceMsgIdToFileName", sb6.toString(), null);
            extVoiceMsgIdToFileNameEvent.f51566h.f212471a = "";
        }
        dw0.w0 w0VarG0 = dw0.r0.ga().G0(extVoiceMsgIdToFileNameEvent.f51565g.f212389b, (int) r2.f212388a);
        c9 c9Var = extVoiceMsgIdToFileNameEvent.f51566h;
        if (w0VarG0 == null) {
            c9Var.f212471a = "";
            return true;
        }
        c9Var.f212471a = w0VarG0.f216734b;
        return true;
    }
}
