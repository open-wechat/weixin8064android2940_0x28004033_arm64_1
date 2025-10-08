package dq;

/* loaded from: classes10.dex */
public final class w extends u0 {

    /* renamed from: b, reason: collision with root package name */
    public final v f215405b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(v introInfo) {
        super(10);
        kotlin.jvm.internal.o.g(introInfo, "introInfo");
        this.f215405b = introInfo;
    }

    @Override // dq.u0
    public boolean equals(Object obj) {
        return super.equals(obj) && (obj instanceof w) && kotlin.jvm.internal.o.b(((w) obj).f215405b, this.f215405b);
    }
}
