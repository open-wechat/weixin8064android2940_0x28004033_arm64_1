package dz0;

/* loaded from: classes3.dex */
public final class t3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Exception f217388d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t3(Exception exc) {
        super(0);
        this.f217388d = exc;
    }

    @Override // di5.a
    public Object invoke() {
        String message = this.f217388d.getMessage();
        return message == null ? "" : message;
    }
}
