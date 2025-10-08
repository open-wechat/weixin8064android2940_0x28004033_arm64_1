package lj3;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import com.tencent.wcdb.core.Database;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class b extends a {

    /* renamed from: e, reason: collision with root package name */
    public final long f298361e;

    /* renamed from: f, reason: collision with root package name */
    public int f298362f;

    /* renamed from: g, reason: collision with root package name */
    public final List f298363g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Bitmap[] bitmapArr, long j16, Matrix matrix) {
        super(matrix);
        o.g(matrix, "matrix");
        this.f298361e = j16;
        this.f298363g = new ArrayList();
        if (bitmapArr == null) {
            return;
        }
        Iterator itA = kotlin.jvm.internal.c.a(bitmapArr);
        while (true) {
            kotlin.jvm.internal.b bVar = (kotlin.jvm.internal.b) itA;
            if (!bVar.hasNext()) {
                return;
            }
            Bitmap bitmap = (Bitmap) bVar.next();
            if (bitmap != null) {
                ((ArrayList) this.f298363g).add(bitmap);
            }
        }
    }

    @Override // lj3.a
    public void b() {
    }

    @Override // lj3.a
    public void c(Canvas canvas, Paint paint) {
        o.g(canvas, "canvas");
        o.g(paint, "paint");
        List list = this.f298363g;
        if (((ArrayList) list).isEmpty()) {
            return;
        }
        Bitmap bitmap = (Bitmap) ((ArrayList) list).get(this.f298362f);
        canvas.save();
        canvas.concat(this.f298357a);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        canvas.restore();
    }

    @Override // lj3.a
    public void d() {
    }

    @Override // lj3.a
    public long e() {
        List list = this.f298363g;
        if (((ArrayList) list).isEmpty()) {
            return Database.DictDefaultMatchValue;
        }
        int i16 = this.f298362f + 1;
        this.f298362f = i16;
        this.f298362f = i16 % list.size();
        return this.f298361e;
    }
}
