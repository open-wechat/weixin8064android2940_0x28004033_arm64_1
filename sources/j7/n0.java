package j7;

import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes14.dex */
public abstract class n0 extends y1 implements w1 {

    /* renamed from: h, reason: collision with root package name */
    public List f277872h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    public Boolean f277873i;

    /* renamed from: j, reason: collision with root package name */
    public Matrix f277874j;

    /* renamed from: k, reason: collision with root package name */
    public o0 f277875k;

    /* renamed from: l, reason: collision with root package name */
    public String f277876l;

    @Override // j7.w1
    public List f() {
        return this.f277872h;
    }

    @Override // j7.w1
    public void i(a2 a2Var) throws g3 {
        if (a2Var instanceof h1) {
            this.f277872h.add(a2Var);
            return;
        }
        throw new g3("Gradient elements cannot contain " + a2Var + " elements.");
    }
}
