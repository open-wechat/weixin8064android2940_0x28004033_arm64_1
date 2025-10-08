package j7;

/* loaded from: classes14.dex */
public class e3 extends d3 {

    /* renamed from: a, reason: collision with root package name */
    public float f277784a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f3 f277785b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e3(f3 f3Var, u2 u2Var) {
        super(f3Var, null);
        this.f277785b = f3Var;
        this.f277784a = 0.0f;
    }

    @Override // j7.d3
    public void b(String str) {
        this.f277784a += this.f277785b.f277800d.f277740d.measureText(str);
    }
}
