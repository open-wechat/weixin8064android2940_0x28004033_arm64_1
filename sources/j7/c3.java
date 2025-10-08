package j7;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;

/* loaded from: classes14.dex */
public class c3 extends d3 {

    /* renamed from: a, reason: collision with root package name */
    public float f277761a;

    /* renamed from: b, reason: collision with root package name */
    public final float f277762b;

    /* renamed from: c, reason: collision with root package name */
    public final RectF f277763c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f3 f277764d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3(f3 f3Var, float f16, float f17) {
        super(f3Var, null);
        this.f277764d = f3Var;
        this.f277763c = new RectF();
        this.f277761a = f16;
        this.f277762b = f17;
    }

    @Override // j7.d3
    public boolean a(l2 l2Var) {
        if (!(l2Var instanceof m2)) {
            return true;
        }
        m2 m2Var = (m2) l2Var;
        a2 a2VarH = l2Var.f277728a.h(m2Var.f277867n);
        if (a2VarH == null) {
            String.format("TextPath path reference '%s' not found", m2Var.f277867n);
            return false;
        }
        z0 z0Var = (z0) a2VarH;
        Path path = new x2(z0Var.f278051o).f278034a;
        Matrix matrix = z0Var.f277908n;
        if (matrix != null) {
            path.transform(matrix);
        }
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        this.f277763c.union(rectF);
        return false;
    }

    @Override // j7.d3
    public void b(String str) {
        f3 f3Var = this.f277764d;
        if (f3Var.W()) {
            Rect rect = new Rect();
            f3Var.f277800d.f277740d.getTextBounds(str, 0, str.length(), rect);
            RectF rectF = new RectF(rect);
            rectF.offset(this.f277761a, this.f277762b);
            this.f277763c.union(rectF);
        }
        this.f277761a += f3Var.f277800d.f277740d.measureText(str);
    }
}
