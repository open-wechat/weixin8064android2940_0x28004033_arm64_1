package j7;

import android.graphics.Path;

/* loaded from: classes14.dex */
public class a3 extends d3 {

    /* renamed from: a, reason: collision with root package name */
    public float f277730a;

    /* renamed from: b, reason: collision with root package name */
    public final float f277731b;

    /* renamed from: c, reason: collision with root package name */
    public final Path f277732c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f3 f277733d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3(f3 f3Var, float f16, float f17, Path path) {
        super(f3Var, null);
        this.f277733d = f3Var;
        this.f277730a = f16;
        this.f277731b = f17;
        this.f277732c = path;
    }

    @Override // j7.d3
    public boolean a(l2 l2Var) {
        if (!(l2Var instanceof m2)) {
            return true;
        }
        String.format("Using <textPath> elements in a clip path is not supported.", new Object[0]);
        return false;
    }

    @Override // j7.d3
    public void b(String str) {
        f3 f3Var = this.f277733d;
        if (f3Var.W()) {
            Path path = new Path();
            f3Var.f277800d.f277740d.getTextPath(str, 0, str.length(), this.f277730a, this.f277731b, path);
            this.f277732c.addPath(path);
        }
        this.f277730a += f3Var.f277800d.f277740d.measureText(str);
    }
}
