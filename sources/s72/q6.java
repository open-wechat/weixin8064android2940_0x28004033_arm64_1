package s72;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes13.dex */
public final class q6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x6 f353260d;

    public q6(x6 x6Var) {
        this.f353260d = x6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x6 x6Var = this.f353260d;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePollingService", "release before ".concat(x6Var.c()), null);
        x6Var.d().removeCallbacks(x6Var.f353488i);
        x6Var.f353487h = null;
        x6Var.f353480a.clear();
        Iterator it = x6Var.f353481b.values().iterator();
        while (it.hasNext()) {
            qp2.j jVar = ((f6) it.next()).f352959i;
            if (jVar != null) {
                jVar.e();
            }
        }
        ((ConcurrentHashMap) x6Var.f353482c).clear();
        x6Var.f353481b.clear();
        x6Var.f353483d.clear();
        ((LinkedList) x6Var.f353484e).clear();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePollingService", "releaseAll after ".concat(x6Var.c()), null);
    }
}
