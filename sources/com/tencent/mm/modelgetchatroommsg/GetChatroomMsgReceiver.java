package com.tencent.mm.modelgetchatroommsg;

import androidx.lifecycle.y;
import bv4.n0;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.GetChatRoomWrapEvent;
import com.tencent.mm.autogen.events.SilenceNotifyEvent;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.c7;
import com.tencent.mm.storage.q3;
import dv0.y1;
import ht4.o0;
import ht4.u0;
import ht4.x0;
import ht4.y0;
import java.util.HashMap;
import java.util.Map;
import r53.i3;
import rd5.t0;
import rg0.j1;
import yy0.t1;

/* loaded from: classes7.dex */
public class GetChatroomMsgReceiver extends IListener<SilenceNotifyEvent> implements x0, o0, d {

    /* renamed from: d */
    public final IListener f66793d;

    /* renamed from: e */
    public final Map f66794e;

    /* renamed from: com.tencent.mm.modelgetchatroommsg.GetChatroomMsgReceiver$2 */
    public class AnonymousClass2 extends IListener<GetChatRoomWrapEvent> {
        public AnonymousClass2(GetChatroomMsgReceiver getChatroomMsgReceiver, y yVar) {
            super(yVar);
            this.__eventId = 1329725143;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:83:0x01a4 A[Catch: all -> 0x01e0, TryCatch #0 {all -> 0x01e0, blocks: (B:73:0x0115, B:75:0x011d, B:77:0x0144, B:78:0x014b, B:82:0x016d, B:83:0x01a4, B:87:0x01b1, B:91:0x01c1, B:90:0x01bd), top: B:103:0x0107 }] */
        /* JADX WARN: Type inference failed for: r17v2 */
        /* JADX WARN: Type inference failed for: r17v3 */
        /* JADX WARN: Type inference failed for: r17v5, types: [java.lang.Long] */
        @Override // com.tencent.mm.sdk.event.IListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean callback(com.tencent.mm.sdk.event.IEvent r32) throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 510
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelgetchatroommsg.GetChatroomMsgReceiver.AnonymousClass2.callback(com.tencent.mm.sdk.event.IEvent):boolean");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GetChatroomMsgReceiver() {
        b0 b0Var = b0.f50648d;
        super(b0Var);
        AnonymousClass2 anonymousClass2 = new IListener<GetChatRoomWrapEvent>(this, b0Var) { // from class: com.tencent.mm.modelgetchatroommsg.GetChatroomMsgReceiver.2
            public AnonymousClass2(GetChatroomMsgReceiver this, y b0Var2) {
                super(b0Var2);
                this.__eventId = 1329725143;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent v16) throws Throwable {
                /*
                    Method dump skipped, instructions count: 510
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelgetchatroommsg.GetChatroomMsgReceiver.AnonymousClass2.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
        this.f66793d = anonymousClass2;
        this.f66794e = new HashMap();
        anonymousClass2.alive();
        f.d().f66800d = this;
        q3 q3VarGa = ((u1) ((i3) j1.s(i3.class))).ga();
        q3VarGa.f264851c.a(this, j1.e().a());
        ((y1) n0.c(y1.class)).da().add(this, j1.e().a());
        this.__eventId = 562497440;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        j1.e().j(new h((SilenceNotifyEvent) iEvent, null));
        return true;
    }

    @Override // ht4.x0
    public void g(int i16, y0 y0Var, Object obj) {
        if (y0Var == ((u1) ((i3) j1.s(i3.class))).ga() && (obj instanceof String) && 5 == i16) {
            ((t0) t0.f344539d).g(new g(this, obj));
        }
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, u0 u0Var) {
        if (t1.b(str)) {
            return;
        }
        try {
            long jLongValue = Long.valueOf(str).longValue();
            c7 c7Var = new c7();
            c7Var.field_originSvrId = jLongValue;
            boolean z16 = ((y1) n0.c(y1.class)).da().get(c7Var, new String[0]);
            Map map = this.f66794e;
            if (z16) {
                ((HashMap) map).put(Long.valueOf(jLongValue), c7Var);
                m2.j("MicroMsg.GetChatroomMsgReceiver", "summerbadcr dealSysCmdMsg onNotifyChange put info systemRowid[%d], svrId[%d]", Long.valueOf(c7Var.systemRowid), Long.valueOf(jLongValue));
            } else {
                ((HashMap) map).remove(Long.valueOf(jLongValue));
                m2.j("MicroMsg.GetChatroomMsgReceiver", "summerbadcr dealSysCmdMsg onNotifyChange remove info svrId[%d]", Long.valueOf(jLongValue));
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.GetChatroomMsgReceiver", e16, "summerbadcr dealSysCmdMsg onNotifyChange:", new Object[0]);
        }
    }
}
