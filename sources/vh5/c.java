package vh5;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class c implements Continuation {

    /* renamed from: d, reason: collision with root package name */
    public static final c f381883d = new c();

    @Override // kotlin.coroutines.Continuation
    public th5.l getContext() {
        throw new IllegalStateException("This continuation is already complete".toString());
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object obj) {
        throw new IllegalStateException("This continuation is already complete".toString());
    }

    public String toString() {
        return "This continuation is already complete";
    }
}
