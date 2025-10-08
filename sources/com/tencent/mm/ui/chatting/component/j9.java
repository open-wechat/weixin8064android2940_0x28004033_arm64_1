package com.tencent.mm.ui.chatting.component;

import android.database.Cursor;
import com.tencent.mm.autogen.events.GetChatRoomWrapEvent;
import com.tencent.tav.coremedia.TimeUtil;

/* loaded from: classes7.dex */
public class j9 extends de5.b {

    /* renamed from: e, reason: collision with root package name */
    public final String f187592e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k9 f187593f;

    public j9(k9 k9Var, String str, g9 g9Var) {
        this.f187593f = k9Var;
        this.f187592e = str;
    }

    public final void e(s53.e0 e0Var, long j16, long j17) {
        long jA = nt0.kc.a() - 259200000;
        String strD = qp4.m1.d(TimeUtil.YYYY2MM2DD_HH1MM1SS, jA / 1000);
        com.tencent.mm.storage.k8 k8Var = (com.tencent.mm.storage.k8) e0Var;
        k8Var.getClass();
        com.tencent.mm.storage.i8 i8Var = new com.tencent.mm.storage.i8();
        StringBuilder sb6 = new StringBuilder("SELECT * FROM ");
        String str = this.f187592e;
        sb6.append(k8Var.ya(str));
        sb6.append(" WHERE");
        sb6.append(k8Var.Ba(str));
        sb6.append("AND createTime < ");
        sb6.append(jA);
        sb6.append(" AND isSend = 0 ORDER BY createTime DESC  LIMIT 1");
        Cursor cursorA = k8Var.f183579r.a(sb6.toString(), null, 0);
        if (cursorA == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgInfoStorage", "get inc msg create time error, cursor is null", null);
        } else if (cursorA.moveToLast()) {
            i8Var.convertFrom(cursorA);
            cursorA.close();
        } else {
            cursorA.close();
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgInfoStorage", "get result fail", null);
        }
        long jS0 = 0;
        if (i8Var.getMsgId() == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.GetChatroomComponent", "[handleFoundGetChatroom] getUpIncReceivedMsg is null!", null);
            long jE0 = ((com.tencent.mm.storage.b4) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ma()).e0(str);
            com.tencent.mm.storage.b4 b4Var = (com.tencent.mm.storage.b4) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ma();
            if (str == null) {
                b4Var.getClass();
            } else {
                jS0 = b4Var.s0("SELECT max(lastSeq) FROM DeletedConversationInfo WHERE userName=? OR userName=''", new String[]{str});
            }
            i8Var.h1(jE0);
            i8Var.u1(jS0);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GetChatroomComponent", "[handleFoundGetChatroom] talker:%s seq:[%s:%s] time:[%s:%s] fromTimeFormat:%s recMsgTimeFormat:%s", this.f187592e, Long.valueOf(j16), Long.valueOf(i8Var.L0()), Long.valueOf(j17), Long.valueOf(i8Var.getCreateTime()), strD, qp4.m1.d(TimeUtil.YYYY2MM2DD_HH1MM1SS, i8Var.getCreateTime() / 1000));
        GetChatRoomWrapEvent getChatRoomWrapEvent = new GetChatRoomWrapEvent();
        dl.lf lfVar = getChatRoomWrapEvent.f51730g;
        lfVar.f213504a = str;
        lfVar.f213507d = i8Var.L0();
        lfVar.f213508e = i8Var.getCreateTime();
        lfVar.f213505b = j16;
        lfVar.f213506c = j17;
        getChatRoomWrapEvent.e();
    }

    @Override // de5.g
    public String getKey() {
        return "CheckGetChatroomTask";
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f187592e;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            com.tencent.mm.storage.p3 p3VarP = ((com.tencent.mm.storage.q3) nt0.n8.b().s()).p(str);
            com.tencent.mm.storage.k8 k8VarKa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka();
            k9 k9Var = this.f187593f;
            if (p3VarP == null || k8VarKa == null) {
                Object[] objArr = new Object[2];
                objArr[0] = Boolean.valueOf(p3VarP == null);
                objArr[1] = str;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GetChatroomComponent", "[CheckGetChatroomTask$run] null == conv?%s talker:%s", objArr);
                k9Var.f187656h.sendEmptyMessage(2);
                return;
            }
            long jV0 = p3VarP.V0();
            long jF0 = p3VarP.F0();
            k9Var.getClass();
            if (p3VarP.g2(67108864)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.GetChatroomComponent", "has check! %s", str);
                k9Var.f187656h.sendEmptyMessage(2);
                return;
            }
            p3VarP.f2(67108864);
            ((com.tencent.mm.storage.q3) nt0.n8.b().s()).Y(p3VarP, str);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            com.tencent.mm.storage.i8 i8VarD6 = k8VarKa.d6(str, " and msgSeq != 0 and flag & 2 != 0");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GetChatroomComponent", "seq:%s getLastMsg cost:%sms filter:%s", Long.valueOf(i8VarD6.L0()), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2), " and msgSeq != 0 and flag & 2 != 0");
            if (i8VarD6.getMsgId() > 0 || p3VarP.f1() > 0) {
                com.tencent.mm.storage.i8 i8VarA7 = k8VarKa.a7(str);
                e(k8VarKa, jV0, jF0);
                k9Var.f187656h.sendEmptyMessage(8);
                if (i8VarA7 == null || i8VarA7.L0() == jV0) {
                    k9Var.f187656h.sendEmptyMessage(4);
                } else {
                    k9Var.f187656h.sendEmptyMessage(1);
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GetChatroomComponent", "[CheckGetChatroomTask$run] found get chatroom![%s]", str);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GetChatroomComponent", "[CheckGetChatroomTask$run] not found get chatroom![%s]", str);
                k9Var.f187656h.sendEmptyMessage(2);
            }
        } finally {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GetChatroomComponent", "[CheckGetChatroomTask$run] cost:%sms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        }
    }
}
