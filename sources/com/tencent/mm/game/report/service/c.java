package com.tencent.mm.game.report.service;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.modelbase.c3;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.storage.y2;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import rg0.j1;
import rg0.m;
import vn.w0;
import wd0.g;

/* loaded from: classes8.dex */
public final class c {

    /* renamed from: b, reason: collision with root package name */
    public static long f64210b;

    /* renamed from: d, reason: collision with root package name */
    public static boolean f64212d;

    /* renamed from: a, reason: collision with root package name */
    public static final c f64209a = new c();

    /* renamed from: c, reason: collision with root package name */
    public static final LinkedList f64211c = new LinkedList();

    public final synchronized void a(Bundle bundle) {
        if (bundle != null) {
            if (a3.q()) {
                wd0.a aVar = new wd0.a();
                if (bundle.getInt("cmd", 0) == 1) {
                    if (f64210b == 0) {
                        Object objM = j1.u().d().m(y2.USERINFO_GAME_CHAT_UNREAD_MSG_SEQ_LONG_SYNC, 1000L);
                        o.e(objM, "null cannot be cast to non-null type kotlin.Long");
                        f64210b = x8.r1((Long) objM);
                    }
                    g gVar = new g();
                    long j16 = f64210b + 1;
                    f64210b = j16;
                    gVar.f390575e = j16;
                    gVar.f390574d = w0.p();
                    gVar.f390576f = bundle.getBoolean("has_unread_msg", false);
                    aVar.f390560d = gVar;
                    c cVar = f64209a;
                    synchronized (cVar) {
                        if (!j1.b().m() || m.s()) {
                            m2.s("MicroMsg.GameChatReport", "report, account not ready", null);
                        } else {
                            f64211c.add(aVar);
                            cVar.b();
                        }
                    }
                }
            } else {
                d0.d(z9.f182649a, bundle, a.class, null);
            }
        }
    }

    public final synchronized void b() {
        com.tencent.mm.modelbase.o oVarA = null;
        if (f64212d) {
            m2.j("MicroMsg.GameChatReport", "tryDoScene isBusy", null);
            return;
        }
        LinkedList linkedList = f64211c;
        if (x8.L0(linkedList)) {
            m2.j("MicroMsg.GameChatReport", "waitingList is null", null);
            return;
        }
        wd0.a aVar = (wd0.a) linkedList.remove(0);
        if (aVar != null) {
            f64212d = true;
            l lVar = new l();
            lVar.f66576c = "/cgi-bin/mmgame-bin/gamegamelifeappsvr/chatreport";
            lVar.f66577d = 4352;
            lVar.f66578e = 0;
            lVar.f66579f = 0;
            lVar.f66574a = aVar;
            lVar.f66575b = new wd0.b();
            oVarA = lVar.a();
            c3.d(oVarA, new b(aVar), false);
        }
        if (oVarA == null) {
            b();
        }
    }
}
