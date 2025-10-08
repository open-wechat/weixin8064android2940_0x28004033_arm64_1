package s83;

import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes6.dex */
public final class g implements tw4.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicInteger f353830a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f353831b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f353832c;

    public g(AtomicInteger atomicInteger, i iVar, b bVar) {
        this.f353830a = atomicInteger;
        this.f353831b = iVar;
        this.f353832c = bVar;
    }

    @Override // tw4.d
    public final void onComplete(boolean z16) {
        b bVar = this.f353832c;
        if (!z16 && this.f353830a.getAndIncrement() < 1) {
            tw4.f.c(this.f353831b.getActivity(), new f(bVar));
        } else if (bVar != null) {
            bVar.onComplete(z16);
        }
    }
}
