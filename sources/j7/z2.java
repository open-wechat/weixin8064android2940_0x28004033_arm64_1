package j7;

/* loaded from: classes14.dex */
public class z2 extends d3 {

    /* renamed from: a, reason: collision with root package name */
    public float f278056a;

    /* renamed from: b, reason: collision with root package name */
    public float f278057b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f3 f278058c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2(f3 f3Var, float f16, float f17) {
        super(f3Var, null);
        this.f278058c = f3Var;
        this.f278056a = f16;
        this.f278057b = f17;
    }

    @Override // j7.d3
    public void b(String str) {
        f3 f3Var = this.f278058c;
        if (f3Var.W()) {
            b3 b3Var = f3Var.f277800d;
            if (b3Var.f277738b) {
                f3Var.f277797a.drawText(str, this.f278056a, this.f278057b, b3Var.f277740d);
            }
            b3 b3Var2 = f3Var.f277800d;
            if (b3Var2.f277739c) {
                f3Var.f277797a.drawText(str, this.f278056a, this.f278057b, b3Var2.f277741e);
            }
        }
        this.f278056a += f3Var.f277800d.f277740d.measureText(str);
    }
}
