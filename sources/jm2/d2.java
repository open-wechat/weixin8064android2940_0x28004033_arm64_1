package jm2;

import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentLinkedQueue;
import wq4.al2;

/* loaded from: classes2.dex */
public final class d2 {

    /* renamed from: d, reason: collision with root package name */
    public static final d2 f281083d = new d2();

    /* renamed from: a, reason: collision with root package name */
    public final pj0.o f281084a = new pj0.o(new qj0.g(new qj0.b(100, Integer.MAX_VALUE), new qj0.h(1, 5), 1, "finder_action_follow_post_quene"));

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentLinkedQueue f281085b = new ConcurrentLinkedQueue();

    /* renamed from: c, reason: collision with root package name */
    public final Runnable f281086c = new c2(this);

    public final void a(long j16, String finderUsername, String wxUsername, int i16, al2 al2Var) {
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        kotlin.jvm.internal.o.g(wxUsername, "wxUsername");
        a2 a2Var = new a2(finderUsername, wxUsername, i16, 2, 2, al2Var, null, 64, null);
        a2Var.f281067l = Long.valueOf(j16);
        b(a2Var);
        IEvent iEventD = a2Var.d(true);
        if (iEventD != null) {
            iEventD.e();
        }
    }

    public final void b(r rVar) {
        this.f281084a.b(new f2(rVar), new b2(this));
    }

    public final void c() {
        r rVar;
        ConcurrentLinkedQueue concurrentLinkedQueue = this.f281085b;
        if (concurrentLinkedQueue.size() > 0 && (rVar = (r) concurrentLinkedQueue.poll()) != null) {
            boolean zB = rVar.b();
            m2.j("Finder.ThankActionMgr", "tryNext isValid:" + zB + " action:" + rVar + " size:" + concurrentLinkedQueue.size(), null);
            if (zB) {
                b(rVar);
            } else {
                c();
            }
        }
    }
}
