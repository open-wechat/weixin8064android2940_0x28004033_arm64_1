package s72;

import java.util.Iterator;

/* loaded from: classes13.dex */
public final class v6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f353427d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.protobuf.f f353428e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x6 f353429f;

    public v6(int i16, com.tencent.mm.protobuf.f fVar, x6 x6Var) {
        this.f353427d = i16;
        this.f353428e = fVar;
        this.f353429f = x6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object next;
        StringBuilder sb6 = new StringBuilder("update req for ");
        int i16 = this.f353427d;
        sb6.append(i16);
        sb6.append(' ');
        com.tencent.mm.protobuf.f fVar = this.f353428e;
        sb6.append(fVar);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePollingService", sb6.toString(), null);
        x6 x6Var = this.f353429f;
        Iterator it = x6Var.f353480a.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((f6) next).f352954d == i16) {
                    break;
                }
            }
        }
        f6 f6Var = next instanceof f6 ? (f6) next : null;
        if (f6Var != null) {
            kotlin.jvm.internal.o.g(fVar, "<set-?>");
            f6Var.f352955e = fVar;
        }
        Object obj = x6Var.f353481b.get(Integer.valueOf(i16));
        f6 f6Var2 = obj instanceof f6 ? (f6) obj : null;
        if (f6Var2 == null) {
            return;
        }
        kotlin.jvm.internal.o.g(fVar, "<set-?>");
        f6Var2.f352955e = fVar;
    }
}
