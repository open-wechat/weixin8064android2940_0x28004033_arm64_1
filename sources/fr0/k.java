package fr0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.CountDownLatch;
import kotlin.Result;
import kotlin.ResultKt;
import oh5.f0;
import zj0.p0;

/* loaded from: classes13.dex */
public final class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ CountDownLatch f232931d;

    /* renamed from: e */
    public final /* synthetic */ o f232932e;

    /* renamed from: f */
    public final /* synthetic */ am0.j f232933f;

    /* renamed from: g */
    public final /* synthetic */ p0 f232934g;

    public k(CountDownLatch countDownLatch, o oVar, am0.j jVar, p0 p0Var) {
        this.f232931d = countDownLatch;
        this.f232932e = oVar;
        this.f232933f = jVar;
        this.f232934g = p0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objM311constructorimpl;
        o oVar = this.f232932e;
        p0 p0Var = this.f232934g;
        try {
            Result.Companion companion = Result.INSTANCE;
            um0.h hVar = oVar.f232942g;
            am0.j jVar = this.f232933f;
            if (hVar != null && !kotlin.jvm.internal.o.b(jVar, oVar.f232950r)) {
                o.e(oVar);
            }
            oVar.f232950r = jVar;
            oVar.f232941f = p0Var;
            if (oVar.f232942g == null) {
                o.f(oVar, p0Var, jVar);
            }
            objM311constructorimpl = Result.m311constructorimpl(f0.f319900a);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl != null) {
            m2.e("TextureVideoFrameSender", "Failed to init: " + thM314exceptionOrNullimpl, null);
            o.e(oVar);
        }
        this.f232931d.countDown();
    }
}
