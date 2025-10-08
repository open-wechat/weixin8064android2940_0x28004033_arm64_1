package com.tencent.mm.modelgetchatroommsg;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.g2;
import com.tencent.mm.storage.h2;
import r53.i3;
import rg0.j1;
import s53.o;

/* loaded from: classes7.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f66805d;

    public g(GetChatroomMsgReceiver getChatroomMsgReceiver, Object obj) {
        this.f66805d = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        o oVarAa = ((u1) ((i3) j1.s(i3.class))).aa();
        String str = (String) this.f66805d;
        h2 h2Var = (h2) oVarAa;
        if (h2Var.n(str)) {
            g2 g2VarI = h2Var.i(str);
            mn.d dVar = g2VarI.field_seqBlockInfo;
            if (dVar != null) {
                dVar.f305937d.clear();
            }
            g2VarI.field_lastLocalSeq = g2VarI.field_lastPushSeq;
            g2VarI.field_lastLocalCreateTime = g2VarI.field_lastPushCreateTime;
            m2.j("MicroMsg.GetChatroomMsgReceiver", "[onNotifyChange] username:" + str + " ret:" + h2Var.o(g2VarI) + " chatroomMsgSeq:" + g2VarI.toString(), null);
        }
    }
}
