package j7;

import android.graphics.Path;

/* loaded from: classes14.dex */
public class y2 extends z2 {

    /* renamed from: d, reason: collision with root package name */
    public final Path f278046d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f3 f278047e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2(f3 f3Var, Path path, float f16, float f17) {
        super(f3Var, f16, f17);
        this.f278047e = f3Var;
        this.f278046d = path;
    }

    @Override // j7.z2, j7.d3
    public void b(String str) {
        f3 f3Var = this.f278047e;
        if (f3Var.W()) {
            b3 b3Var = f3Var.f277800d;
            if (b3Var.f277738b) {
                f3Var.f277797a.drawTextOnPath(str, this.f278046d, this.f278056a, this.f278057b, b3Var.f277740d);
            }
            b3 b3Var2 = f3Var.f277800d;
            if (b3Var2.f277739c) {
                f3Var.f277797a.drawTextOnPath(str, this.f278046d, this.f278056a, this.f278057b, b3Var2.f277741e);
            }
        }
        this.f278056a += f3Var.f277800d.f277740d.measureText(str);
    }
}
