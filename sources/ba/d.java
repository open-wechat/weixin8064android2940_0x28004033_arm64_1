package ba;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;

/* loaded from: classes12.dex */
public class d extends f {

    /* renamed from: h, reason: collision with root package name */
    public static final RectF f13682h = new RectF();

    /* renamed from: b, reason: collision with root package name */
    public final float f13683b;

    /* renamed from: c, reason: collision with root package name */
    public final float f13684c;

    /* renamed from: d, reason: collision with root package name */
    public final float f13685d;

    /* renamed from: e, reason: collision with root package name */
    public final float f13686e;

    /* renamed from: f, reason: collision with root package name */
    public float f13687f;

    /* renamed from: g, reason: collision with root package name */
    public float f13688g;

    public d(float f16, float f17, float f18, float f19) {
        this.f13683b = f16;
        this.f13684c = f17;
        this.f13685d = f18;
        this.f13686e = f19;
    }

    @Override // ba.f
    public void a(Matrix matrix, Path path) {
        Matrix matrix2 = this.f13691a;
        matrix.invert(matrix2);
        path.transform(matrix2);
        RectF rectF = f13682h;
        rectF.set(this.f13683b, this.f13684c, this.f13685d, this.f13686e);
        path.arcTo(rectF, this.f13687f, this.f13688g, false);
        path.transform(matrix);
    }
}
