package tn;

/* loaded from: classes3.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f365943d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f365944e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(boolean z16, di5.a aVar) {
        super(0);
        this.f365943d = z16;
        this.f365944e = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(!this.f365943d || ((Boolean) this.f365944e.invoke()).booleanValue());
    }
}
