package bm1;

import kotlin.Result;
import kotlinx.coroutines.q;
import oh5.f0;

/* loaded from: classes.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f16991d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f16992e;

    public f(di5.a aVar, q qVar) {
        this.f16991d = aVar;
        this.f16992e = qVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16991d.invoke();
        Result.Companion companion = Result.INSTANCE;
        this.f16992e.resumeWith(Result.m311constructorimpl(f0.f319900a));
    }
}
