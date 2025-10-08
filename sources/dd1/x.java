package dd1;

/* loaded from: classes8.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f210236d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(String str) {
        super(0);
        this.f210236d = str;
    }

    @Override // di5.a
    public Object invoke() {
        String url = this.f210236d;
        kotlin.jvm.internal.o.g(url, "url");
        return new w(this.f210236d, url, j71.g.m(url), null, null, null);
    }
}
