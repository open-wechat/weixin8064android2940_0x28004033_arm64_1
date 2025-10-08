package on3;

import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;

/* loaded from: classes10.dex */
public final class i extends u {

    /* renamed from: a, reason: collision with root package name */
    public static final i f321129a = new i();

    @Override // on3.k
    public void a(long j16) {
        m2.j("MicroMsg.AiImageDefaultUploader", "cancelUploadImage-default session: " + j16, null);
    }

    @Override // on3.k
    public void b(j requestWrapper, xm3.q resultCallback) {
        kotlin.jvm.internal.o.g(requestWrapper, "requestWrapper");
        kotlin.jvm.internal.o.g(resultCallback, "resultCallback");
        ((t0) t0.f344539d).g(new h(requestWrapper, resultCallback));
    }
}
