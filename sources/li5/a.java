package li5;

import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public final class a extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(IllegalAccessException cause) {
        super(cause);
        o.g(cause, "cause");
    }
}
