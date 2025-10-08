package ao2;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import oe2.o1;
import oe2.p1;
import oe2.z3;
import oh5.f0;

/* loaded from: classes3.dex */
public final class f extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    public final String f8252a;

    /* renamed from: b, reason: collision with root package name */
    public final String f8253b;

    /* renamed from: c, reason: collision with root package name */
    public Bitmap f8254c;

    /* renamed from: d, reason: collision with root package name */
    public final int f8255d;

    /* renamed from: e, reason: collision with root package name */
    public ColorFilter f8256e;

    /* renamed from: f, reason: collision with root package name */
    public final o1 f8257f;

    public f(String url) {
        o.g(url, "url");
        this.f8252a = url;
        this.f8253b = "Finder.UrlBitmapDrawable";
        this.f8255d = 255;
        this.f8257f = o1.f319037s;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        f0 f0Var;
        o.g(canvas, "canvas");
        Bitmap bitmap = this.f8254c;
        String str = this.f8253b;
        String str2 = this.f8252a;
        if (bitmap != null) {
            Rect bounds = getBounds();
            Paint paint = new Paint();
            int i16 = this.f8255d;
            paint.setAlpha(i16);
            ColorFilter colorFilter = this.f8256e;
            if (colorFilter != null) {
                paint.setColorFilter(colorFilter);
            }
            canvas.drawBitmap(bitmap, (Rect) null, bounds, paint);
            m2.j(str, "draw, drawableAlpha=" + i16 + " rect:" + getBounds() + ", " + str2, null);
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.j(str, "start load, " + str2, null);
            p1 p1Var = p1.f319052a;
            gj0.c cVarB = p1Var.e().b(new z3(str2, f40.f119621e), p1Var.h(this.f8257f));
            e eVar = new e(this, this);
            cVarB.getClass();
            cVarB.f247285d = eVar;
            cVarB.a();
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof f) && o.b(((f) obj).f8252a, this.f8252a);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -1;
    }

    public int hashCode() {
        return this.f8252a.hashCode();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i16) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f8256e = colorFilter;
        invalidateSelf();
    }
}
