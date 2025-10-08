package mu1;

/* loaded from: classes10.dex */
public final class n extends p {

    /* renamed from: a, reason: collision with root package name */
    public final String f307047a;

    /* renamed from: b, reason: collision with root package name */
    public final int f307048b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(String productId, int i16) {
        super(productId, null);
        kotlin.jvm.internal.o.g(productId, "productId");
        this.f307047a = productId;
        this.f307048b = i16;
    }

    @Override // mu1.p
    public String a() {
        return this.f307047a;
    }
}
