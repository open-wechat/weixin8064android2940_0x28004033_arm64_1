package a54;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.p3;
import java.util.Objects;
import r53.z3;

/* loaded from: classes9.dex */
public final class x extends ql1.c implements z3 {
    public x() {
        ah0.v.J(null, new w(this));
    }

    @Override // ql1.c
    public void b(Object obj, int i16, i8 latestMsg) {
        y44.a conversation = (y44.a) obj;
        kotlin.jvm.internal.o.g(conversation, "conversation");
        kotlin.jvm.internal.o.g(latestMsg, "latestMsg");
    }

    @Override // ql1.c, r53.e3, r53.z3
    public void d0(i8 i8Var, p3 p3Var, boolean z16, s53.d0 d0Var) {
        Objects.toString(i8Var);
        Objects.toString(p3Var);
        Objects.toString(d0Var);
    }

    @Override // ql1.c
    public void f(Object obj, i8 i8Var, s53.d0 notifyInfo) {
        y44.a conversation = (y44.a) obj;
        kotlin.jvm.internal.o.g(conversation, "conversation");
        kotlin.jvm.internal.o.g(notifyInfo, "notifyInfo");
    }

    @Override // ql1.c
    public Object l(String sessionId) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        return e54.x.f218689d.n().G0(sessionId);
    }

    @Override // ql1.c
    public Object o(String sessionId) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        return e54.x.f218689d.r().x0(sessionId);
    }

    @Override // ql1.c
    public void p(String sessionId) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        e54.x xVar = e54.x.f218689d;
        y44.a aVarG0 = xVar.n().G0(sessionId);
        m2.j("MicroMsg.TextStatus.TextStatusConversationUpdater", "[onConversationMsgEmpty] " + aVarG0.systemRowid, null);
        if (aVarG0.systemRowid > 0) {
            aVarG0.field_digest = "";
            xVar.n().update(aVarG0.systemRowid, aVarG0, false);
            xVar.n().doNotify(aVarG0.field_sessionId, 1, aVarG0);
        }
    }

    @Override // ql1.c
    public void q(Object obj) {
        y44.a conversation = (y44.a) obj;
        kotlin.jvm.internal.o.g(conversation, "conversation");
        boolean z16 = true;
        if (conversation.systemRowid <= 0) {
            e54.x xVar = e54.x.f218689d;
            xVar.n().insertNotify(conversation, false);
            xVar.n().doNotify(conversation.field_sessionId, 2, conversation);
        } else {
            e54.x xVar2 = e54.x.f218689d;
            xVar2.n().update(conversation.systemRowid, conversation, false);
            xVar2.n().doNotify(conversation.field_sessionId, 1, conversation);
        }
        b64.r rVarDa = ((b54.x) n0.c(b54.x.class)).da(conversation.field_sessionId);
        if (rVarDa != null) {
            String str = rVarDa.field_nickname;
            if (!(str == null || wk5.n0.K(str))) {
                String str2 = rVarDa.field_smallHeadImgUrl;
                if (str2 != null && !wk5.n0.K(str2)) {
                    z16 = false;
                }
                if (!z16) {
                    return;
                }
            }
        }
        bv4.m mVarC = n0.c(b54.x.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        b54.x.aa((b54.x) mVarC, new oh5.l(conversation.field_sessionId, conversation.field_talker), null, null, false, 14, null);
    }

    @Override // ql1.c
    public boolean r(String sessionId) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        return d3.x4(sessionId);
    }

    @Override // ql1.c, r53.e3, r53.z3
    public void r0(i8 i8Var, p3 p3Var, boolean z16, s53.d0 d0Var) {
        Objects.toString(i8Var);
        Objects.toString(p3Var);
        Objects.toString(d0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00bd  */
    @Override // ql1.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object s(java.lang.Object r18, java.lang.Object r19, com.tencent.mm.storage.i8 r20, ql1.b r21, int r22, s53.d0 r23) {
        /*
            Method dump skipped, instructions count: 360
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a54.x.s(java.lang.Object, java.lang.Object, com.tencent.mm.storage.i8, ql1.b, int, s53.d0):java.lang.Object");
    }
}
