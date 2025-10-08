package j12;

import android.os.SystemClock;
import bv4.n0;
import cl2.e0;
import com.tencent.mm.app.l2;
import com.tencent.mm.plugin.finder.extension.reddot.b1;
import com.tencent.mm.plugin.finder.profile.uic.n2;
import com.tencent.mm.plugin.finder.storage.a30;
import com.tencent.mm.plugin.finder.storage.rc0;
import com.tencent.mm.plugin.finder.storage.v20;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dz0.d2;
import dz0.pa;
import dz0.w6;
import gl.d4;
import gl.v4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import lt4.d0;
import lt4.g0;
import lt4.h0;
import lt4.i0;
import nt0.g9;
import pp2.f5;
import pp2.y7;
import r53.i3;
import rg0.j1;
import sf2.f4;
import t32.x1;
import xu4.a0;

/* loaded from: classes9.dex */
public final class i implements p12.b, l2, p12.c {

    /* renamed from: d, reason: collision with root package name */
    public long f276003d;

    @Override // p12.c
    public void a(String newDefaultUsername, String rawDefaultUsername) {
        kotlin.jvm.internal.o.g(newDefaultUsername, "newDefaultUsername");
        kotlin.jvm.internal.o.g(rawDefaultUsername, "rawDefaultUsername");
    }

    public final void b(String source) {
        kotlin.jvm.internal.o.g(source, "source");
        m2.j("Finder.AccountLogicHandler", "[doFinderInit] source=" + source + " lastFinderInitTime=" + this.f276003d, null);
        this.f276003d = System.currentTimeMillis();
        kotlinx.coroutines.l.d(((w6) n0.c(w6.class)).T, null, null, new g(source, this, null), 3, null);
        uv.a.f376164c = true;
    }

    public void c(q12.b account, String source) {
        LinkedList linkedList;
        q12.b bVarR0;
        kotlin.jvm.internal.o.g(account, "account");
        kotlin.jvm.internal.o.g(source, "source");
        if (kotlin.jvm.internal.o.b("FINDER_RE_INIT", source)) {
            m2.j("Finder.AccountLogicHandler", "[onDeleted] Source from reInit return", null);
            return;
        }
        String str = account.field_username;
        n2.f117144s.remove(str);
        b32.g gVar = b32.h.f11556a;
        if (!x8.K0(str)) {
            b32.c cVarA = gVar.a();
            cVarA.getClass();
            cVarA.f11535a.remove(str);
            ((u1) ((i3) j1.s(i3.class))).fa().k0(str);
            String str2 = "DELETE FROM FinderContact WHERE username = " + a0.q(str);
            ((d2) ((pa) n0.c(pa.class))).getClass();
            v20 v20VarYc = ((w6) n0.c(w6.class)).yc();
            if ((v20VarYc != null ? v20VarYc.execSQL("FinderContact", str2) : false) && v20VarYc != null) {
                v20VarYc.doNotify("FinderContact", 5, v20VarYc);
            }
        }
        e0.f24671e.a(1).f24663c.getList(0).clear();
        f4 f4Var = new f4();
        f4Var.field_username = str;
        f4Var.field_type = 1;
        if (!((w6) n0.c(w6.class)).Ad().insert(f4Var)) {
            m2.e("Finder.AccountLogicHandler", "insert DeletingInfo failure. finderUsername=" + str + " source=" + source, null);
            return;
        }
        rc0 rc0VarPe = ((w6) n0.c(w6.class)).pe();
        a30 a30VarJc = ((w6) n0.c(w6.class)).Jc();
        rc0VarPe.getClass();
        if ((str.length() == 0) || (bVarR0 = k12.b.f285577e.r0(str, true)) == null) {
            linkedList = null;
        } else {
            linkedList = new LinkedList();
            long jUptimeMillis = SystemClock.uptimeMillis();
            i0 i0Var = v4.f253099s;
            LinkedList linkedList2 = new LinkedList();
            LinkedList linkedList3 = new LinkedList();
            LinkedList linkedList4 = new LinkedList();
            lt4.a aVar = v4.f253100t;
            String field_finder_version_username_history = bVarR0.field_finder_version_username_history;
            kotlin.jvm.internal.o.f(field_finder_version_username_history, "field_finder_version_username_history");
            h0 h0VarL = aVar.l(wk5.n0.b0(field_finder_version_username_history, new String[]{";"}, false, 0, 6, null));
            d0 d0VarG = v4.f253099s.g(linkedList2);
            d0VarG.f300465d = h0VarL;
            d0VarG.f300467f = linkedList3;
            d0VarG.f300468g = linkedList4;
            g0 g0VarA = d0VarG.a();
            List listK = g0VarA.k(rc0VarPe.f120339d, x1.class);
            if (true ^ ((ArrayList) listK).isEmpty()) {
                linkedList.addAll(listK);
            }
            String name = Thread.currentThread().getName();
            kotlin.jvm.internal.o.f(name, "getName(...)");
            String sql = g0VarA.toString();
            kotlin.jvm.internal.o.g(sql, "sql");
            new t32.r("FinderSessionInfoStorage.getSessionInfoBySenderUserName", wk5.i0.s(sql, ',', ';', false, 4, null), SystemClock.uptimeMillis() - jUptimeMillis, name, 0L).a();
        }
        StringBuilder sb6 = new StringBuilder("[deleteMyLocalAccountData] finderUsername=");
        sb6.append(str);
        sb6.append(" sessionInfoList.size:");
        sb6.append(linkedList != null ? Integer.valueOf(linkedList.size()) : null);
        m2.j("Finder.AccountLogicHandler", sb6.toString(), null);
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                String field_sessionId = ((x1) it.next()).field_sessionId;
                kotlin.jvm.internal.o.f(field_sessionId, "field_sessionId");
                t32.t tVarO0 = a30VarJc.O0(field_sessionId);
                boolean zDeleteNotify = a30VarJc.deleteNotify(tVarO0.systemRowid, false);
                m2.j("Finder.AccountLogicHandler", "[deleteMyLocalAccountData] finderUsername=" + str + " delete conv begin[" + zDeleteNotify + "]... " + tVarO0.f360518y1 + ' ' + tVarO0.field_sessionId, null);
                if (zDeleteNotify) {
                    g9.h(tVarO0.field_sessionId, new h(str, tVarO0));
                }
                String field_sessionId2 = tVarO0.field_sessionId;
                kotlin.jvm.internal.o.f(field_sessionId2, "field_sessionId");
                rc0VarPe.x0(field_sessionId2, false);
                rc0VarPe.doNotify(tVarO0.field_sessionId, 6, tVarO0);
                m2.j("Finder.AccountLogicHandler", "[deleteMyLocalAccountData] finderUsername=" + str + " delete conv end... " + tVarO0.f360518y1 + ' ' + tVarO0.field_sessionId, null);
            }
        }
        ((w6) n0.c(w6.class)).Ad().delete(f4Var, d4.COL_USERNAME);
        ((b1) ((w6) ((f5) n0.c(f5.class))).ke().U()).d(str, y7.F);
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        if (!si2.a.f356514a.a() || System.currentTimeMillis() - this.f276003d < 86400000) {
            return;
        }
        b("onAppForeground");
    }
}
