package com.tencent.mm.plugin.finder.service;

import android.content.Context;
import android.os.SystemClock;
import com.tencent.mm.plugin.finder.storage.a30;
import dz0.w6;
import pp2.k5;

@cv4.b
/* loaded from: classes7.dex */
public final class w1 extends bv4.w implements k5 {
    public w1() {
        ee5.b.a("FinderConversationNotify");
    }

    public int aa(String sessionId) throws Throwable {
        if (sessionId == null || sessionId.length() == 0) {
            return 0;
        }
        if (!com.tencent.mm.storage.d3.O3(sessionId)) {
            throw new RuntimeException("sessionId[" + sessionId + "] is not session");
        }
        a30 a30VarJc = ((w6) bv4.n0.c(w6.class)).Jc();
        a30VarJc.getClass();
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        lt4.i0 i0Var = gl.v3.B;
        lt4.a UNREADCOUNT = gl.v3.D;
        kotlin.jvm.internal.o.f(UNREADCOUNT, "UNREADCOUNT");
        lt4.d0 d0VarH = i0Var.h(UNREADCOUNT);
        d0VarH.f300465d = gl.v3.C.j(sessionId);
        d0VarH.f300464c = "Finder.ConversationStorage";
        lt4.g0 g0VarA = d0VarH.a();
        long jUptimeMillis = SystemClock.uptimeMillis();
        int iM = g0VarA.m(a30VarJc.f119331d);
        String name = Thread.currentThread().getName();
        kotlin.jvm.internal.o.f(name, "getName(...)");
        String sql = g0VarA.f300524a;
        kotlin.jvm.internal.o.g(sql, "sql");
        new t32.r("FinderConversationStorage.getUnreadCount#sessionId", wk5.i0.s(sql, ',', ';', false, 4, null), SystemClock.uptimeMillis() - jUptimeMillis, name, 0L).a();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ConversationStorage", "[getUnreadCount] sessionId=" + sessionId + ' ' + iM, null);
        return iM;
    }

    public boolean da(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        if (com.tencent.mm.storage.d3.O3(str)) {
            return ((w6) bv4.n0.c(w6.class)).Jc().O0(str).field_placedFlag > 0;
        }
        throw new RuntimeException("sessionId[" + str + "] is not session");
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onCreate(context);
        x90.x.f421567j1.add(v1.f118798a);
    }
}
