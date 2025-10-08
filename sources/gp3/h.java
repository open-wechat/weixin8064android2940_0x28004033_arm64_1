package gp3;

/* loaded from: classes.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Exception f255155d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Exception exc) {
        super(0);
        this.f255155d = exc;
    }

    @Override // di5.a
    public Object invoke() {
        Exception exc = this.f255155d;
        return "[error] " + exc.getMessage() + ", stack: " + oh5.a.b(exc);
    }
}
