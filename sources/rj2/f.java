package rj2;

/* loaded from: classes.dex */
public final class f extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f346563d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(long j16) {
        super(1);
        this.f346563d = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        oh5.l it = (oh5.l) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(((Number) it.f319907d).longValue() == this.f346563d);
    }
}
