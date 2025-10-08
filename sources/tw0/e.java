package tw0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class e extends b {

    /* renamed from: e, reason: collision with root package name */
    public final mw0.j f367416e;

    /* renamed from: f, reason: collision with root package name */
    public final sw0.a f367417f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(String username, sw0.a storageManager, mw0.j jVar) {
        super(username);
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(storageManager, "storageManager");
        this.f367417f = storageManager;
        this.f367416e = jVar;
    }

    @Override // tw0.m
    public void run() {
        m2.j("MicroMsg.GetAllSubscribeListTask", "getAllSubscribeStatus run", null);
        String username = this.f367406a;
        d dVar = new d(this);
        kotlin.jvm.internal.o.g(username, "username");
        nw0.f fVar = new nw0.f(username, 3);
        fVar.f314853f = dVar;
        c(fVar);
    }
}
