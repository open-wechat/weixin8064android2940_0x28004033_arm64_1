package fj2;

/* loaded from: classes12.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f229750d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f229751e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, String str) {
        super(0);
        this.f229750d = kVar;
        this.f229751e = str;
    }

    @Override // di5.a
    public Object invoke() {
        return (dj2.m) this.f229750d.f229754f.remove(this.f229751e);
    }
}
