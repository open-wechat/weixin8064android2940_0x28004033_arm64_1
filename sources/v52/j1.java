package v52;

import java.util.concurrent.ConcurrentHashMap;
import pp2.y6;
import wq4.rv1;

@cv4.b
/* loaded from: classes2.dex */
public final class j1 extends bv4.w implements y6 {

    /* renamed from: d, reason: collision with root package name */
    public int f378516d = 60;

    /* renamed from: e, reason: collision with root package name */
    public final ConcurrentHashMap f378517e = new ConcurrentHashMap();

    public void aa(String username, String noticeId, boolean z16) {
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(noticeId, "noticeId");
        i1 i1Var = (i1) this.f378517e.get(new h1(username, noticeId));
        rv1 rv1Var = i1Var != null ? i1Var.f378504a : null;
        if (rv1Var == null) {
            return;
        }
        rv1Var.set(1, Integer.valueOf(!z16 ? 1 : 0));
    }
}
