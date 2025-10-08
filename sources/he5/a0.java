package he5;

/* loaded from: classes15.dex */
public class a0 implements je5.a {

    /* renamed from: a, reason: collision with root package name */
    public int f260946a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b0 f260947b;

    public a0(b0 b0Var) {
        this.f260947b = b0Var;
    }

    @Override // je5.a
    public byte readByte() {
        byte[] bArr = this.f260947b.f260949e;
        int i16 = this.f260946a;
        this.f260946a = i16 + 1;
        return bArr[i16];
    }
}
