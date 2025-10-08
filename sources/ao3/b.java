package ao3;

import com.tencent.mm.sdk.platformtools.m2;
import xn3.a0;

/* loaded from: classes13.dex */
public final class b implements g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f8269a;

    public b(f fVar) {
        this.f8269a = fVar;
    }

    @Override // ao3.g
    public void d(a0 result) {
        kotlin.jvm.internal.o.g(result, "result");
        m2.j("MicroMsg.AiScanImageGetProductTask", "getProductTask onRetrievalSuccess", null);
        f fVar = this.f8269a;
        fVar.f8276e.d(result);
        fVar.f8276e.g(fVar);
    }

    @Override // ao3.g
    public void e(xn3.n request) {
        kotlin.jvm.internal.o.g(request, "request");
        this.f8269a.f8276e.e(request);
    }

    @Override // ao3.k
    public void g(l task) {
        kotlin.jvm.internal.o.g(task, "task");
    }

    @Override // ao3.k
    public void h(l task) {
        kotlin.jvm.internal.o.g(task, "task");
    }

    @Override // ao3.k
    public void j(l task) {
        kotlin.jvm.internal.o.g(task, "task");
        f fVar = this.f8269a;
        fVar.f8276e.j(fVar);
    }

    @Override // ao3.g
    public void k(a0 result, int i16, long j16, int i17, String str) {
        kotlin.jvm.internal.o.g(result, "result");
        m2.e("MicroMsg.AiScanImageGetProductTask", "getProductTask onRetrievalFailed source: " + i16 + ", session: " + j16 + ", errCode: " + i17 + ", errMsg: " + str, null);
        f fVar = this.f8269a;
        fVar.f8276e.k(result, i16, j16, i17, str);
        fVar.f8276e.g(fVar);
    }
}
