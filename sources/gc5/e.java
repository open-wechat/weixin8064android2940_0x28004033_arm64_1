package gc5;

/* loaded from: classes13.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f237325d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ byte[] f237326e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(v vVar, byte[] bArr) {
        super(0);
        this.f237325d = vVar;
        this.f237326e = bArr;
    }

    @Override // di5.a
    public Object invoke() {
        hc5.b bVar = this.f237325d.f237452m;
        if (bVar != null) {
            bVar.d(this.f237326e);
        }
        return oh5.f0.f319900a;
    }
}
