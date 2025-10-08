package tj1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.o;
import r53.z3;
import s53.d0;
import xj1.l;
import xj1.n;

/* loaded from: classes9.dex */
public final class c extends ql1.c implements z3 {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f364956d = oh5.h.a(a.f364954d);

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f364957e = oh5.h.a(b.f364955d);

    @Override // ql1.c
    public void b(Object obj, int i16, i8 latestMsg) {
        xj1.e conv = (xj1.e) obj;
        o.g(conv, "conv");
        o.g(latestMsg, "latestMsg");
    }

    @Override // ql1.c
    public void f(Object obj, i8 i8Var, d0 notifyInfo) {
        xj1.e conversation = (xj1.e) obj;
        o.g(conversation, "conversation");
        o.g(notifyInfo, "notifyInfo");
    }

    @Override // ql1.c
    public Object l(String sessionId) {
        o.g(sessionId, "sessionId");
        return t().O0(sessionId);
    }

    @Override // ql1.c
    public Object o(String sessionId) {
        o.g(sessionId, "sessionId");
        return ((n) ((oh5.n) this.f364956d).getValue()).x0(sessionId);
    }

    @Override // ql1.c
    public void p(String sessionId) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        o.g(sessionId, "sessionId");
        xj1.e eVarO0 = t().O0(sessionId);
        m2.j("BizFans.BizFansConversationUpdater", "[onConversationMsgEmpty] " + eVarO0.systemRowid, null);
        if (eVarO0.systemRowid > 0) {
            eVarO0.field_digest = "";
            t().update(eVarO0.systemRowid, eVarO0, false);
            t().doNotify(eVarO0.field_sessionId, 1, eVarO0);
        }
    }

    @Override // ql1.c
    public void q(Object obj) {
        xj1.e conversation = (xj1.e) obj;
        o.g(conversation, "conversation");
        if (conversation.systemRowid <= 0) {
            t().insertNotify(conversation, false);
            t().doNotify(conversation.field_sessionId, 2, conversation);
        } else {
            t().update(conversation.systemRowid, conversation, false);
            t().doNotify(conversation.field_sessionId, 1, conversation);
        }
    }

    @Override // ql1.c
    public boolean r(String sessionId) {
        o.g(sessionId, "sessionId");
        return d3.D3(sessionId);
    }

    @Override // ql1.c
    public Object s(Object obj, Object obj2, i8 lastMsgInfo, ql1.b digestData, int i16, d0 notifyInfo) {
        xj1.e conv = (xj1.e) obj;
        l sessionInfo = (l) obj2;
        o.g(conv, "conv");
        o.g(sessionInfo, "sessionInfo");
        o.g(lastMsgInfo, "lastMsgInfo");
        o.g(digestData, "digestData");
        o.g(notifyInfo, "notifyInfo");
        String str = sessionInfo.field_talker;
        int i17 = sessionInfo.field_type;
        boolean z16 = conv.systemRowid <= 0;
        int i18 = conv.field_unReadCount;
        conv.field_selfBiz = sessionInfo.field_senderUserName;
        conv.field_digest = digestData.f337987a.value;
        conv.field_digestUser = digestData.f337988b.value;
        conv.field_updateTime = lastMsgInfo.getCreateTime();
        conv.field_digestType = String.valueOf(lastMsgInfo.getType());
        conv.field_unReadCount += i16;
        conv.field_lastMsgID = lastMsgInfo.getMsgId();
        conv.field_isSend = lastMsgInfo.J0();
        conv.field_status = lastMsgInfo.S0();
        conv.field_talker = str;
        conv.field_type = i17;
        conv.field_readStatus = 0;
        m2.j("BizFans.BizFansConversationUpdater", "[updateBizFansConversation] isNew=" + z16 + " beforeUnreadCount=" + i18 + " insertCount=" + i16, null);
        return conv;
    }

    public final xj1.h t() {
        return (xj1.h) ((oh5.n) this.f364957e).getValue();
    }
}
