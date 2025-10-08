package iw2;

import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.l7;
import com.tencent.mm.feature.emoji.api.z5;
import com.tencent.mm.feature.emoji.q0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.pointers.PString;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.p3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import r53.i3;
import r53.z3;
import rg0.j1;
import s53.d0;

/* loaded from: classes9.dex */
public final class y extends ql1.c implements z3 {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f274821d = oh5.h.a(w.f274819d);

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f274822e = oh5.h.a(v.f274818d);

    /* renamed from: f, reason: collision with root package name */
    public long f274823f;

    @Override // ql1.c
    public void b(Object obj, int i16, i8 latestMsg) {
        i conversation = (i) obj;
        kotlin.jvm.internal.o.g(conversation, "conversation");
        kotlin.jvm.internal.o.g(latestMsg, "latestMsg");
    }

    @Override // ql1.c, r53.e3, r53.z3
    public void d0(i8 i8Var, p3 p3Var, boolean z16, d0 d0Var) {
        m2.j("GameLife.ConversationUpdateCallback", "msgInfo = " + i8Var + ", conversation = " + p3Var + ", newCon = " + z16 + ", notifyInfo = " + d0Var, null);
    }

    @Override // ql1.c
    public void f(Object obj, i8 i8Var, d0 notifyInfo) {
        rn0.q qVarU;
        Map map;
        i conversation = (i) obj;
        kotlin.jvm.internal.o.g(conversation, "conversation");
        kotlin.jvm.internal.o.g(notifyInfo, "notifyInfo");
        ArrayList arrayList = notifyInfo.f351946c;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                i8 i8Var2 = (i8) it.next();
                if (i8Var2 != null && i8Var2.J0() != 1 && i8Var2.n2() && (qVarU = rn0.q.u(i8Var2.j())) != null && (map = qVarU.W1) != null) {
                    conversation.field_digestPrefix = (String) map.get(k2.d());
                }
            }
        }
        m2.j("GameLife.ConversationUpdateCallback", "[beforeConvUpdate] notifyFunc:" + notifyInfo.f351945b + " delId:" + notifyInfo.f351950g, null);
    }

    @Override // ql1.c
    public Object l(String sessionId) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        return t().G0(sessionId);
    }

    @Override // ql1.c
    public ql1.b n(i8 latestMsg) {
        String string;
        rn0.q qVarU;
        kotlin.jvm.internal.o.g(latestMsg, "latestMsg");
        PString pString = new PString();
        String strFa = null;
        if (!latestMsg.F2() || latestMsg.I0() == null) {
            if (latestMsg.n2() && (qVarU = rn0.q.u(latestMsg.X1())) != null && qVarU.f347435i == 66) {
                strFa = qVarU.f347423f;
            }
            string = strFa;
        } else {
            String strI0 = latestMsg.I0();
            if (strI0 != null && strI0.length() == 32) {
                strFa = ((q0) ((z5) n0.c(z5.class))).fa(strI0);
            }
            if (x8.K0(strFa)) {
                string = a3.f181960a.getString(R.string.f46353tf);
            } else {
                string = "[" + strFa + ']';
            }
        }
        if (string == null) {
            PString pString2 = new PString();
            PString pString3 = new PString();
            PInt pInt = new PInt();
            ((l7) ((u1) ((i3) j1.s(i3.class))).ga().w()).getClass();
            ql.a0.d(latestMsg, pString2, pString3, pInt, false);
            string = pString2.value;
        }
        pString.value = string;
        return new ql1.b(pString, new PString());
    }

    @Override // ql1.c
    public Object o(String sessionId) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        return ((ow2.k) ((oh5.n) this.f274821d).getValue()).x0(sessionId);
    }

    @Override // ql1.c
    public void p(String sessionId) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        i iVarG0 = t().G0(sessionId);
        m2.j("GameLife.ConversationUpdateCallback", "[onConversationMsgEmpty] " + iVarG0.systemRowid, null);
        if (iVarG0.systemRowid > 0) {
            iVarG0.field_digest = "";
            t().update(iVarG0.systemRowid, iVarG0, false);
            t().doNotify(iVarG0.field_talker, 8, iVarG0);
        }
    }

    @Override // ql1.c
    public void q(Object obj) {
        i conversation = (i) obj;
        kotlin.jvm.internal.o.g(conversation, "conversation");
        boolean z16 = conversation.systemRowid <= 0;
        if (z16) {
            t().insertNotify(conversation, false);
            t().doNotify("single", 2, conversation);
        } else {
            t().update(conversation.systemRowid, conversation, false);
            t().doNotify("single", 1, conversation);
        }
        m2.j("GameLife.ConversationUpdateCallback", "[updateGameLifeConversation] isNew=" + z16 + " conLastMsgId:" + this.f274823f + " sessionId=" + conversation.field_sessionId + " talker=" + conversation.field_talker + ' ' + u.a(conversation), null);
    }

    @Override // ql1.c
    public boolean r(String sessionId) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        return d3.T3(sessionId);
    }

    @Override // ql1.c, r53.e3, r53.z3
    public void r0(i8 i8Var, p3 p3Var, boolean z16, d0 d0Var) {
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00dd  */
    @Override // ql1.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object s(java.lang.Object r8, java.lang.Object r9, com.tencent.mm.storage.i8 r10, ql1.b r11, int r12, s53.d0 r13) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: iw2.y.s(java.lang.Object, java.lang.Object, com.tencent.mm.storage.i8, ql1.b, int, s53.d0):java.lang.Object");
    }

    public final t t() {
        return (t) ((oh5.n) this.f274822e).getValue();
    }
}
