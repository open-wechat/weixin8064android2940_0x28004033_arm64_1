package lj3;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import com.tencent.wcdb.core.Database;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class c extends a {

    /* renamed from: e, reason: collision with root package name */
    public final Bitmap f298364e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Bitmap bitmap, Matrix matrix) {
        super(matrix);
        o.g(matrix, "matrix");
        this.f298364e = bitmap;
    }

    @Override // lj3.a
    public void b() {
    }

    @Override // lj3.a
    public void c(Canvas canvas, Paint paint) {
        o.g(canvas, "canvas");
        o.g(paint, "paint");
        if (g()) {
            canvas.save();
            canvas.concat(this.f298357a);
            Bitmap bitmap = this.f298364e;
            o.d(bitmap);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
            canvas.restore();
        }
    }

    @Override // lj3.a
    public void d() {
    }

    @Override // lj3.a
    public long e() {
        return Database.DictDefaultMatchValue;
    }
}
