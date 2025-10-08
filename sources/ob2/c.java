package ob2;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import h72.p;
import kotlin.jvm.internal.o;
import tb2.e;
import zd2.n4;
import zd2.r4;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a */
    public final LiveRoomControllerStore f317655a;

    /* renamed from: b */
    public final e f317656b;

    /* renamed from: c */
    public int f317657c;

    /* renamed from: d */
    public String f317658d;

    /* renamed from: e */
    public final e4 f317659e;

    public c(LiveRoomControllerStore store, e buContext) {
        o.g(store, "store");
        o.g(buContext, "buContext");
        this.f317655a = store;
        this.f317656b = buContext;
        this.f317658d = "";
        this.f317659e = new e4("LiveMiltstoneBubble::Timer", (d4) new b(this), true);
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(wq4.ws1 r13) {
        /*
            Method dump skipped, instructions count: 464
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ob2.c.a(wq4.ws1):void");
    }

    public final void b(String str) {
        m2.j("MilestoneDistractManager", str + ":endTimer remainTimeSecond:" + this.f317657c + ", timerLotteryId:" + this.f317658d, null);
        this.f317659e.d();
    }

    public final void c(int i16) {
        b("onTimerEnd remainTimeSecond: " + i16);
        e eVar = this.f317656b;
        n4 n4VarC3 = ((r4) eVar.a(r4.class)).C3();
        if (n4VarC3 != null && n4VarC3.f443955a == 1) {
            n4 n4VarC32 = ((r4) eVar.a(r4.class)).C3();
            if (n4VarC32 != null) {
                n4VarC32.f443955a = 2;
            }
            n4 n4VarC33 = ((r4) eVar.a(r4.class)).C3();
            if (n4VarC33 != null) {
                p.a(this.f317655a, n4VarC33, true, false, false);
            }
        }
    }
}
