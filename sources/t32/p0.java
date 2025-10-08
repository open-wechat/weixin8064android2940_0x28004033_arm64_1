package t32;

import com.tencent.mm.plugin.finder.storage.a30;
import com.tencent.mm.plugin.finder.storage.b30;
import com.tencent.mm.plugin.finder.storage.rc0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.q3;
import dz0.w6;
import java.util.LinkedList;
import pp2.u9;
import pp2.y7;
import pp2.z7;
import r53.i3;
import r53.z3;

/* loaded from: classes9.dex */
public final class p0 extends ql1.c implements z3 {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f360488d = oh5.h.a(n0.f360482d);

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f360489e = oh5.h.a(o0.f360484d);

    public p0() {
        ah0.v.J(null, new m0(this, k12.b.f285577e.A()));
    }

    @Override // ql1.c
    public void b(Object obj, int i16, i8 latestMsg) {
        t conv = (t) obj;
        kotlin.jvm.internal.o.g(conv, "conv");
        kotlin.jvm.internal.o.g(latestMsg, "latestMsg");
        if (i16 > 0) {
            z7 z7VarU = ((w6) bv4.n0.c(w6.class)).ke().U();
            int i17 = conv.field_scene;
            ((com.tencent.mm.plugin.finder.extension.reddot.b1) z7VarU).h(i17 == 1 ? null : conv.field_senderUserName, conv.field_type == 1 ? i17 == 1 ? y7.A : y7.B : i17 == 1 ? y7.C : y7.D);
        }
        int i18 = conv.field_scene;
        if (i18 == 1) {
            if (conv.field_type != 3) {
                return;
            }
            t();
            t tVarO0 = v().O0("finderaliassessionholder");
            tVarO0.field_digest = conv.field_digest;
            tVarO0.field_readStatus = 0;
            tVarO0.field_unReadCount += i16;
            tVarO0.field_updateTime = conv.field_updateTime;
            v().update(tVarO0.systemRowid, tVarO0, false);
            return;
        }
        if (i18 == 2 && conv.field_type == 1) {
            String field_senderUserName = conv.field_senderUserName;
            kotlin.jvm.internal.o.f(field_senderUserName, "field_senderUserName");
            u(field_senderUserName);
            t tVarO02 = v().O0("findersayhisessionholder");
            tVarO02.field_digest = conv.field_digest;
            tVarO02.field_readStatus = 0;
            tVarO02.field_unReadCount += i16;
            tVarO02.field_updateTime = conv.field_updateTime;
            v().update(tVarO02.systemRowid, tVarO02, false);
        }
    }

    @Override // ql1.c
    public void f(Object obj, i8 i8Var, s53.d0 notifyInfo) {
        t conversation = (t) obj;
        kotlin.jvm.internal.o.g(conversation, "conversation");
        kotlin.jvm.internal.o.g(notifyInfo, "notifyInfo");
    }

    @Override // ql1.c
    public Object l(String sessionId) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        return v().O0(sessionId);
    }

    @Override // ql1.c
    public Object o(String sessionId) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        return ((rc0) ((oh5.n) this.f360488d).getValue()).R0(sessionId);
    }

    @Override // ql1.c
    public void p(String sessionId) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        t tVarO0 = v().O0(sessionId);
        m2.j("Finder.ConversationUpdater", "[onConversationMsgEmpty] " + tVarO0.systemRowid, null);
        if (tVarO0.systemRowid > 0) {
            tVarO0.field_digest = "";
            v().update(tVarO0.systemRowid, tVarO0, false);
            v().doNotify(tVarO0.field_sessionId, 1, tVarO0);
        }
    }

    @Override // ql1.c
    public void q(Object obj) {
        t conversation = (t) obj;
        kotlin.jvm.internal.o.g(conversation, "conversation");
        if (conversation.systemRowid <= 0) {
            v().insertNotify(conversation, false);
            v().doNotify(conversation.field_sessionId, 2, conversation);
        } else {
            v().update(conversation.systemRowid, conversation, false);
            v().doNotify(conversation.field_sessionId, 1, conversation);
        }
    }

    @Override // ql1.c
    public boolean r(String sessionId) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        return d3.O3(sessionId);
    }

    @Override // ql1.c
    public Object s(Object obj, Object obj2, i8 lastMsgInfo, ql1.b digestData, int i16, s53.d0 notifyInfo) {
        String str;
        int i17;
        String str2;
        String str3;
        int i18;
        Object[] objArr;
        t conv = (t) obj;
        x1 sessionInfo = (x1) obj2;
        kotlin.jvm.internal.o.g(conv, "conv");
        kotlin.jvm.internal.o.g(sessionInfo, "sessionInfo");
        kotlin.jvm.internal.o.g(lastMsgInfo, "lastMsgInfo");
        kotlin.jvm.internal.o.g(digestData, "digestData");
        kotlin.jvm.internal.o.g(notifyInfo, "notifyInfo");
        String str4 = sessionInfo.field_sessionId;
        String str5 = sessionInfo.field_talker;
        int i19 = sessionInfo.field_type;
        int i26 = sessionInfo.field_actionPermission;
        int i27 = sessionInfo.field_rejectMsg;
        int i28 = sessionInfo.field_disableSendMsg;
        String str6 = sessionInfo.field_senderUserName;
        int i29 = sessionInfo.field_senderRoleType;
        int i36 = sessionInfo.field_followFlag;
        boolean z16 = sessionInfo.field_disableSendmsgNeedFollow;
        if (i19 == 1 && (lastMsgInfo.J0() == 1 || kotlin.jvm.internal.o.b(str6, nt0.w1.s()))) {
            rc0 rc0Var = (rc0) ((oh5.n) this.f360488d).getValue();
            kotlin.jvm.internal.o.d(str4);
            kotlin.jvm.internal.o.d(str5);
            u9 u9Var = u9.f329597f;
            kotlin.jvm.internal.o.d(str6);
            objArr = null;
            i18 = i36;
            i17 = i29;
            str2 = str6;
            str3 = str5;
            rc0Var.S0(str4, str5, 2, 1, u9Var, i27, i28, str6, i18, z16);
            String strConcat = "[updateFinderConversation] change type to normal. sessionId=".concat(str4);
            str = "Finder.ConversationUpdater";
            m2.j(str, strConcat, null);
            i19 = 2;
            i26 = 1;
        } else {
            str = "Finder.ConversationUpdater";
            i17 = i29;
            str2 = str6;
            str3 = str5;
            i18 = i36;
            objArr = null;
        }
        boolean z17 = conv.systemRowid <= 0;
        int i37 = conv.field_unReadCount;
        conv.field_digest = digestData.f337987a.value;
        conv.field_digestUser = digestData.f337988b.value;
        conv.field_updateTime = lastMsgInfo.getCreateTime();
        conv.field_digestType = String.valueOf(lastMsgInfo.getType());
        conv.field_unReadCount += i16;
        conv.field_lastMsgID = lastMsgInfo.getMsgId();
        conv.field_isSend = lastMsgInfo.J0();
        conv.field_status = lastMsgInfo.S0();
        String str7 = str3;
        conv.field_talker = str7;
        conv.field_type = i19;
        conv.field_actionPermission = i26;
        String str8 = str2;
        conv.field_senderUserName = str8;
        conv.field_senderRoleType = i17;
        conv.field_scene = (d3.L3(str7) && (kotlin.jvm.internal.o.b(str8, nt0.w1.s()) || kotlin.jvm.internal.o.b(str8, nt0.w1.l()))) ? 1 : 2;
        conv.field_readStatus = 0;
        q12.b bVarV2 = k12.a.v2(k12.b.f285577e, false, 1, objArr);
        conv.field_senderUserNameVersion = bVarV2 != null ? bVarV2.field_username_history_version : 0;
        conv.field_followFlag = i18;
        m2.j(str, "[updateFinderConversation] isNew=" + z17 + " beforeUnreadCount=" + i37 + " insertCount=" + i16 + ' ' + b30.a(conv), objArr);
        return conv;
    }

    public final void t() {
        q3 q3VarGa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).ga();
        LinkedList linkedList = new LinkedList();
        linkedList.add("finderaliassessionholder");
        q3VarGa.m(linkedList);
        t tVarO0 = v().O0("finderaliassessionholder");
        if (tVarO0.systemRowid < 0) {
            t tVarA = a30.f119328e.a();
            tVarA.field_sessionId = "finderaliassessionholder";
            tVarA.field_talker = "finderaliassessionholder";
            tVarA.field_type = 200;
            tVarA.field_scene = 1;
            tVarA.field_unReadCount = v().S0(1, 3, "");
            v().insert(tVarA);
        }
        m2.j("Finder.ConversationUpdater", "[checkInsertHolder] " + b30.a(tVarO0), null);
    }

    public final void u(String str) {
        q3 q3VarGa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).ga();
        LinkedList linkedList = new LinkedList();
        linkedList.add("findersessionholder");
        q3VarGa.m(linkedList);
        t tVarO0 = v().O0("findersayhisessionholder");
        if (tVarO0.systemRowid < 0) {
            t tVarA = a30.f119328e.a();
            tVarA.field_sessionId = "findersayhisessionholder";
            tVarA.field_talker = "findersayhisessionholder";
            tVarA.field_placedFlag = 1000L;
            tVarA.field_type = 100;
            tVarA.field_scene = 2;
            tVarA.field_senderUserName = str;
            tVarA.field_unReadCount = v().S0(2, 1, str);
            v().insert(tVarA);
        }
        m2.j("Finder.ConversationUpdater", "[checkInsertHolder] " + b30.a(tVarO0), null);
    }

    public final a30 v() {
        return (a30) ((oh5.n) this.f360489e).getValue();
    }
}
