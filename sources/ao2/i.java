package ao2;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.o;
import oe2.o1;
import oe2.p1;
import oe2.z3;
import oh5.f0;

/* loaded from: classes3.dex */
public final class i extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    public final String f8262a;

    /* renamed from: b, reason: collision with root package name */
    public final int f8263b;

    /* renamed from: c, reason: collision with root package name */
    public final String f8264c;

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f8265d;

    /* renamed from: e, reason: collision with root package name */
    public Bitmap f8266e;

    /* renamed from: f, reason: collision with root package name */
    public int f8267f;

    /* renamed from: g, reason: collision with root package name */
    public o1 f8268g;

    public i(String url, int i16, View view) {
        o.g(url, "url");
        this.f8262a = url;
        this.f8263b = i16;
        this.f8264c = "Finder.UrlBitmapDrawable";
        this.f8265d = new WeakReference(view);
        this.f8267f = 255;
        if (view != null) {
            view.setTag(i16, url);
        }
        this.f8268g = o1.f319037s;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        f0 f0Var;
        o.g(canvas, "canvas");
        Bitmap bitmap = this.f8266e;
        WeakReference weakReference = this.f8265d;
        String str = this.f8264c;
        String str2 = this.f8262a;
        if (bitmap != null) {
            Rect bounds = getBounds();
            Paint paint = new Paint();
            paint.setAlpha(this.f8267f);
            canvas.drawBitmap(bitmap, (Rect) null, bounds, paint);
            StringBuilder sb6 = new StringBuilder("draw, view:");
            View view = (View) weakReference.get();
            sb6.append(view != null ? Integer.valueOf(view.hashCode()) : null);
            sb6.append(", drawableAlpha=");
            sb6.append(this.f8267f);
            sb6.append(" rect:");
            sb6.append(getBounds());
            sb6.append(", ");
            sb6.append(str2);
            m2.j(str, sb6.toString(), null);
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            StringBuilder sb7 = new StringBuilder("start load, view:");
            View view2 = (View) weakReference.get();
            sb7.append(view2 != null ? Integer.valueOf(view2.hashCode()) : null);
            sb7.append(", ");
            sb7.append(str2);
            m2.j(str, sb7.toString(), null);
            p1 p1Var = p1.f319052a;
            gj0.c cVarB = p1Var.e().b(new z3(str2, f40.f119621e), p1Var.h(this.f8268g));
            h hVar = new h(this, this);
            cVarB.getClass();
            cVarB.f247285d = hVar;
            cVarB.a();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i16) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
