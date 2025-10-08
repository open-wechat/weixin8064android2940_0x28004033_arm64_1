package og;

import java.util.concurrent.Callable;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final /* synthetic */ class i$$a implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f319446d;

    public /* synthetic */ i$$a(di5.a aVar) {
        this.f319446d = aVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        di5.a cb6 = this.f319446d;
        o.g(cb6, "$cb");
        return cb6.invoke();
    }
}
