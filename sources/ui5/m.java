package ui5;

/* loaded from: classes14.dex */
public abstract class m {
    public static final k a(k first, k second) {
        kotlin.jvm.internal.o.g(first, "first");
        kotlin.jvm.internal.o.g(second, "second");
        return first.isEmpty() ? second : second.isEmpty() ? first : new r(first, second);
    }
}
