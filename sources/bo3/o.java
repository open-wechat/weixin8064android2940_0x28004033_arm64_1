package bo3;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class o implements xm3.q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ xm3.q f17247a;

    public o(xm3.q qVar) {
        this.f17247a = qVar;
    }

    @Override // xm3.q
    public final void a(long j16, xm3.p result) {
        kotlin.jvm.internal.o.g(result, "result");
        m2.j("MicroMsg.ScanServiceImpl", "uploadImage onCallback success: %b, imagePath: %s, reqKey: %s, jumpType: %d", Boolean.valueOf(result.f425358c), result.f425362g, result.f425363h, Integer.valueOf(result.f425364i));
        xm3.q qVar = this.f17247a;
        if (qVar != null) {
            qVar.a(j16, result);
        }
    }
}
