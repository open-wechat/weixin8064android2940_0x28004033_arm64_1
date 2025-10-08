package j7;

import android.graphics.Paint;
import android.graphics.Typeface;

/* loaded from: classes14.dex */
public class b3 {

    /* renamed from: a */
    public final r1 f277737a;

    /* renamed from: b */
    public boolean f277738b;

    /* renamed from: c */
    public boolean f277739c;

    /* renamed from: d */
    public final Paint f277740d;

    /* renamed from: e */
    public final Paint f277741e;

    /* renamed from: f */
    public f0 f277742f;

    /* renamed from: g */
    public f0 f277743g;

    /* renamed from: h */
    public boolean f277744h;

    public b3(f3 f3Var) {
        Paint paint = new Paint();
        this.f277740d = paint;
        paint.setFlags(193);
        paint.setHinting(0);
        paint.setStyle(Paint.Style.FILL);
        paint.setTypeface(Typeface.DEFAULT);
        Paint paint2 = new Paint();
        this.f277741e = paint2;
        paint2.setFlags(193);
        paint2.setHinting(0);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setTypeface(Typeface.DEFAULT);
        this.f277737a = r1.a();
    }

    public b3(f3 f3Var, b3 b3Var) {
        this.f277738b = b3Var.f277738b;
        this.f277739c = b3Var.f277739c;
        this.f277740d = new Paint(b3Var.f277740d);
        this.f277741e = new Paint(b3Var.f277741e);
        f0 f0Var = b3Var.f277742f;
        if (f0Var != null) {
            this.f277742f = new f0(f0Var);
        }
        f0 f0Var2 = b3Var.f277743g;
        if (f0Var2 != null) {
            this.f277743g = new f0(f0Var2);
        }
        this.f277744h = b3Var.f277744h;
        try {
            this.f277737a = (r1) b3Var.f277737a.clone();
        } catch (CloneNotSupportedException unused) {
            this.f277737a = r1.a();
        }
    }
}
