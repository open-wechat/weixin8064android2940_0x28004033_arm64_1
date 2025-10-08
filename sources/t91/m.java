package t91;

import kotlin.Result;

/* loaded from: classes8.dex */
public final class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ z f362664d;

    /* renamed from: e */
    public final /* synthetic */ kotlinx.coroutines.q f362665e;

    /* renamed from: f */
    public final /* synthetic */ di5.a f362666f;

    public m(z zVar, kotlinx.coroutines.q qVar, di5.a aVar) {
        this.f362664d = zVar;
        this.f362665e = qVar;
        this.f362666f = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.f362664d.f362733h.get()) {
            this.f362666f.invoke();
            return;
        }
        Result.Companion companion = Result.INSTANCE;
        this.f362665e.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
    }
}
