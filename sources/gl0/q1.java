package gl0;

/* loaded from: classes10.dex */
public final class q1 extends InterruptedException {

    /* renamed from: d, reason: collision with root package name */
    public final String f254172d;

    /* renamed from: e, reason: collision with root package name */
    public final String f254173e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(String abortBy, String reason) {
        super("abortBy=" + abortBy + ", reason=" + reason);
        kotlin.jvm.internal.o.g(abortBy, "abortBy");
        kotlin.jvm.internal.o.g(reason, "reason");
        this.f254172d = abortBy;
        this.f254173e = reason;
    }
}
