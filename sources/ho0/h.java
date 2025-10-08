package ho0;

import java.util.List;

/* loaded from: classes12.dex */
public final class h implements c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f263534a;

    public h(k kVar) {
        this.f263534a = kVar;
    }

    @Override // ho0.c
    public void a(String requestId, List textResult, boolean z16) {
        kotlin.jvm.internal.o.g(requestId, "requestId");
        kotlin.jvm.internal.o.g(textResult, "textResult");
        if (qr0.k.a()) {
            this.f263534a.f263548b.a(requestId, textResult, z16);
        } else {
            qr0.k.b(new e(this, requestId, textResult, z16));
        }
    }

    @Override // ho0.c
    public void b(String requestId, u state) {
        kotlin.jvm.internal.o.g(requestId, "requestId");
        kotlin.jvm.internal.o.g(state, "state");
        if (qr0.k.a()) {
            this.f263534a.f263548b.b(requestId, state);
        } else {
            qr0.k.b(new f(this, requestId, state));
        }
    }

    @Override // ho0.c
    public void c(String requestId, List textResult, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(requestId, "requestId");
        kotlin.jvm.internal.o.g(textResult, "textResult");
        if (qr0.k.a()) {
            this.f263534a.f263548b.c(requestId, textResult, z16, z17);
        } else {
            qr0.k.b(new g(this, requestId, textResult, z16, z17));
        }
    }
}
