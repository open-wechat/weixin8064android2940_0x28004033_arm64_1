package lt;

import bv4.n0;
import com.tencent.mm.autogen.events.ResendVoiceMsgEvent;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import dw0.r0;
import dw0.w0;
import dw0.x0;
import ht.o0;
import java.util.HashMap;
import jt.c1;
import r53.i3;
import rg0.j1;
import sn0.g0;

/* loaded from: classes7.dex */
public class e extends n {
    public e() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        w0 w0VarJ;
        i8 i8Var = ((ResendVoiceMsgEvent) iEvent).f52054g.f214600a;
        int msgId = (int) i8Var.getMsgId();
        String strV0 = i8Var.V0();
        HashMap map = x0.f216760a;
        i8 i8VarCh = g0.ch(strV0, msgId);
        if (i8VarCh != null && i8VarCh.getMsgId() != 0) {
            ((o0) ((c1) n0.c(c1.class))).da(i8VarCh);
            if (!x8.K0(((o0) ((c1) n0.c(c1.class))).da(i8VarCh)) && (w0VarJ = x0.j(((o0) ((c1) n0.c(c1.class))).da(i8VarCh))) != null && !x8.K0(w0VarJ.f216734b)) {
                w0VarJ.f216741i = 3;
                w0VarJ.f216738f = 0;
                w0VarJ.f216742j = System.currentTimeMillis() / 1000;
                w0VarJ.f216743k = System.currentTimeMillis() / 1000;
                w0VarJ.f216733a = 8648;
                x0.w(w0VarJ);
                if (w0VarJ.f216745m == 0 || x8.K0(w0VarJ.f216735c)) {
                    m2.e("MicroMsg.VoiceLogic", " failed msg id:" + w0VarJ.f216745m + " user:" + w0VarJ.f216735c, null);
                } else {
                    i8VarCh.C1(1);
                    ((u1) ((i3) j1.s(i3.class))).Ka().vb(i8VarCh.getMsgId(), i8VarCh, true);
                    r0.fa().e();
                }
            }
        }
        return false;
    }
}
