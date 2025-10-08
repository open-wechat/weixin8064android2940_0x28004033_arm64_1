package hz0;

import com.tencent.mm.autogen.events.ReceiveAANewXmlEvent;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.oj;
import dl.up;
import r53.i3;
import rg0.j1;

/* loaded from: classes4.dex */
public class d0 extends com.tencent.mm.sdk.event.n {
    public d0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ReceiveAANewXmlEvent receiveAANewXmlEvent = (ReceiveAANewXmlEvent) iEvent;
        Object[] objArr = new Object[5];
        objArr[0] = Boolean.valueOf(receiveAANewXmlEvent.f51999g.f214281b == null);
        objArr[1] = Integer.valueOf(receiveAANewXmlEvent.f51999g.f214280a);
        up upVar = receiveAANewXmlEvent.f51999g;
        objArr[2] = upVar.f214282c;
        objArr[3] = upVar.f214283d;
        objArr[4] = upVar.f214284e;
        m2.j("ReceiveAANewXmlEventListener", "receiveAANewXmlEventListener, content==null: %s, type: %s, fromUser: %s, toUser: %s, paymsgid: %s", objArr);
        up upVar2 = receiveAANewXmlEvent.f51999g;
        int i16 = upVar2.f214280a;
        if (i16 == 18) {
            iz0.o.c(upVar2.f214281b, upVar2.f214283d, receiveAANewXmlEvent);
        } else {
            if (i16 == 19) {
                String str = upVar2.f214281b;
                String str2 = upVar2.f214283d;
                String str3 = upVar2.f214284e;
                synchronized (iz0.o.class) {
                    try {
                        if (!x8.K0(str) && !x8.K0(str2) && !x8.K0(str3)) {
                            m2.j("MicroMsg.AAUtil", "checkIfInsertPaySysMsg, chatroom: %s, payMsgId: %s", str2, str3);
                            String strReplace = str.replace("\"#037AFF\"", "\"" + (oj.C() ? "#7D90A9" : "#576B95") + "\"");
                            kz0.a aVarX0 = fz0.e.fa().x0(str3);
                            if (aVarX0 == null || !aVarX0.field_insertmsg) {
                                m2.j("MicroMsg.AAUtil", "checkIfInsertPaySysMsg, insert new msg", null);
                                iz0.o.n(strReplace, str2, aVarX0, str3, false);
                            } else {
                                i8 i8VarCh = sn0.g0.ch(aVarX0.field_chatroom, aVarX0.field_msgId);
                                Object[] objArr2 = new Object[2];
                                objArr2[0] = Long.valueOf(aVarX0.field_msgId);
                                objArr2[1] = Long.valueOf(i8VarCh != null ? i8VarCh.getMsgId() : -1L);
                                m2.j("MicroMsg.AAUtil", "checkIfInsertPaySysMsg, update old one, msgId: %s, dbMsginfo.id: %s", objArr2);
                                if (i8VarCh != null) {
                                    i8VarCh.g1(strReplace);
                                    ((u1) ((i3) j1.s(i3.class))).Ka().vb(aVarX0.field_msgId, i8VarCh, true);
                                }
                            }
                        }
                    } catch (Exception e16) {
                        m2.e("MicroMsg.AAUtil", "checkIfInsertPaySysMsg error: %s", e16.getMessage());
                    }
                }
            } else if (i16 == 21) {
                String str4 = upVar2.f214281b;
                String str5 = upVar2.f214283d;
                String str6 = upVar2.f214284e;
                m2.j("MicroMsg.AAUtil", "insertUrgePaySysMsg, toUser: %s, paymsgid: %s", str5, str6);
                if (!x8.K0(str4)) {
                    kz0.a aVarX02 = fz0.e.fa().x0(str6);
                    if (aVarX02 == null || !aVarX02.field_insertmsg) {
                        m2.j("MicroMsg.AAUtil", "insert new urge msg", null);
                        iz0.o.n(str4, str5, aVarX02, str6, true);
                    } else {
                        i8 i8VarCh2 = sn0.g0.ch(aVarX02.field_chatroom, aVarX02.field_msgId);
                        Object[] objArr3 = new Object[2];
                        objArr3[0] = Long.valueOf(aVarX02.field_msgId);
                        objArr3[1] = Long.valueOf(i8VarCh2 != null ? i8VarCh2.getMsgId() : -1L);
                        m2.j("MicroMsg.AAUtil", "update old one, msgId: %s, dbMsginfo.id: %s", objArr3);
                        if (i8VarCh2 != null) {
                            i8VarCh2.g1(str4);
                            ((u1) ((i3) j1.s(i3.class))).Ka().vb(aVarX02.field_msgId, i8VarCh2, true);
                        }
                    }
                }
            }
        }
        return false;
    }
}
