package ak;

import android.database.Cursor;
import com.tencent.mm.autogen.events.ExtVoiceFileNameToMsgIdEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dw0.g1;

/* loaded from: classes7.dex */
public class q extends com.tencent.mm.sdk.event.n {
    public q() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ExtVoiceFileNameToMsgIdEvent extVoiceFileNameToMsgIdEvent = (ExtVoiceFileNameToMsgIdEvent) iEvent;
        dw0.w0 w0Var = null;
        if (dw0.r0.ga() == null) {
            StringBuilder sb6 = new StringBuilder("SubCoreVoice.getVoiceStg() == null");
            boolean z16 = x8.f182599a;
            sb6.append(new c4());
            m2.e("MicroMsg.ExtVoiceFileNameToMsgId", sb6.toString(), null);
        }
        g1 g1VarGa = dw0.r0.ga();
        String str = extVoiceFileNameToMsgIdEvent.f51563g.f214725a;
        if (str == null) {
            g1VarGa.getClass();
        } else {
            Cursor cursorA = g1VarGa.f216632d.a("SELECT FileName, User, MsgId, NetOffset, FileNowSize, TotalLen, Status, CreateTime, LastModifyTime, ClientId, VoiceLength, MsgLocalId, Human, reserved1, reserved2, MsgSource, MsgFlag, MsgSeq, MasterBufId, checksum, VoiceFlag, VoiceInfoExt, MsgTalker FROM voiceinfo WHERE FileName= ?", new String[]{str}, 2);
            cursorA.getCount();
            if (cursorA.moveToFirst()) {
                w0Var = new dw0.w0();
                w0Var.a(cursorA);
            }
            cursorA.close();
        }
        if (w0Var == null) {
            return true;
        }
        extVoiceFileNameToMsgIdEvent.f51564h.f212291a = w0Var.f216745m;
        return true;
    }
}
