package nt0;

import com.tencent.mm.autogen.events.DeleteMsgEvent;
import java.util.List;

/* loaded from: classes7.dex */
public class m9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f314332d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n9 f314333e;

    public m9(long j16, n9 n9Var) {
        this.f314332d = j16;
        this.f314333e = n9Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        ql3.f fVar = ql3.f.INSTANCE;
        fVar.idkeyStat(1333L, 0L, 1L, true);
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((com.tencent.mm.plugin.fts.logic.h3) ((t7) bv4.n0.c(t7.class))).aa();
        com.tencent.mm.storage.b4 b4Var = (com.tencent.mm.storage.b4) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ma();
        long j16 = this.f314332d;
        b4Var.t0("", j16);
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().l();
        new DeleteMsgEvent().e();
        n9 n9Var = this.f314333e;
        if (n9Var != null) {
            com.tencent.mm.sdk.platformtools.x3.h(new l9(this));
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgInfoStorageLogic", "Delete all messages, synchronized part, time: %d ms", Long.valueOf(jCurrentTimeMillis2));
        fVar.idkeyStat(1333L, 6L, jCurrentTimeMillis2 / 1000, true);
        if (n9Var == null || !n9Var.a()) {
            g9.c();
            if (n9Var == null || !n9Var.a()) {
                g9.d();
                if (n9Var == null || !n9Var.a()) {
                    List listV1 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().v1("bottlemessage");
                    if (listV1 != null) {
                        for (int i16 = 0; i16 < listV1.size(); i16++) {
                            g9.e((com.tencent.mm.storage.i8) listV1.get(i16), true);
                        }
                    }
                    ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().G0("bottlemessage");
                    if (n9Var == null || !n9Var.a()) {
                        g9.b(j16, 1);
                        ((com.tencent.mm.storage.b4) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ma()).t0("", 0L);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgInfoStorageLogic", "Delete all messages, asynchronous part, time: %d ms", Long.valueOf((System.currentTimeMillis() - jCurrentTimeMillis) - jCurrentTimeMillis2));
                    }
                }
            }
        }
    }

    public String toString() {
        return super.toString() + "|deleteAllMsg";
    }
}
