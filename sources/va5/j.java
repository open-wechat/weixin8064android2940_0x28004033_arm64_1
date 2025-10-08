package va5;

/* loaded from: classes5.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f380709d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar) {
        super(0);
        this.f380709d = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder();
        k kVar = this.f380709d;
        sb6.append(((e) kVar.f380710a).f380706b);
        sb6.append("&imageInfo=");
        sb6.append(kVar.f380711b);
        return sb6.toString();
    }
}
