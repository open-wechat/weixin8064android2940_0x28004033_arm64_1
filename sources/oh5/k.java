package oh5;

/* loaded from: classes7.dex */
public final class k extends Error {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(String message) {
        super(message);
        kotlin.jvm.internal.o.g(message, "message");
    }

    public /* synthetic */ k(String str, int i16, kotlin.jvm.internal.i iVar) {
        this((i16 & 1) != 0 ? "An operation is not implemented." : str);
    }
}
