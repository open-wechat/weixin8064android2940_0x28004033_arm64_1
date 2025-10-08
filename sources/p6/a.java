package p6;

import android.content.res.ColorStateList;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import fi5.d;
import java.util.ArrayList;
import java.util.List;
import ji5.p;
import kotlin.Result;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.r;
import o6.f;
import oh5.f0;
import w6.g;
import y6.b;

/* loaded from: classes12.dex */
public final class a extends Drawable implements Drawable.Callback, Animatable {

    /* renamed from: d, reason: collision with root package name */
    public final g f324517d;

    /* renamed from: e, reason: collision with root package name */
    public final int f324518e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f324519f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f324520g;

    /* renamed from: h, reason: collision with root package name */
    public final List f324521h;

    /* renamed from: i, reason: collision with root package name */
    public final int f324522i;

    /* renamed from: m, reason: collision with root package name */
    public final int f324523m;

    /* renamed from: n, reason: collision with root package name */
    public Drawable f324524n;

    /* renamed from: o, reason: collision with root package name */
    public final Drawable f324525o;

    /* renamed from: p, reason: collision with root package name */
    public long f324526p;

    /* renamed from: q, reason: collision with root package name */
    public int f324527q;

    /* renamed from: r, reason: collision with root package name */
    public int f324528r;

    public a(Drawable drawable, Drawable drawable2, g scale, int i16, boolean z16, boolean z17) {
        o.g(scale, "scale");
        this.f324517d = scale;
        this.f324518e = i16;
        this.f324519f = z16;
        this.f324520g = z17;
        this.f324521h = new ArrayList();
        this.f324522i = a(drawable == null ? null : Integer.valueOf(drawable.getIntrinsicWidth()), drawable2 == null ? null : Integer.valueOf(drawable2.getIntrinsicWidth()));
        this.f324523m = a(drawable == null ? null : Integer.valueOf(drawable.getIntrinsicHeight()), drawable2 == null ? null : Integer.valueOf(drawable2.getIntrinsicHeight()));
        this.f324524n = drawable == null ? null : drawable.mutate();
        Drawable drawableMutate = drawable2 != null ? drawable2.mutate() : null;
        this.f324525o = drawableMutate;
        this.f324527q = 255;
        if (!(i16 > 0)) {
            throw new IllegalArgumentException("durationMillis must be > 0.".toString());
        }
        Drawable drawable3 = this.f324524n;
        if (drawable3 != null) {
            drawable3.setCallback(this);
        }
        if (drawableMutate == null) {
            return;
        }
        drawableMutate.setCallback(this);
    }

    public final int a(Integer num, Integer num2) {
        if (!this.f324520g) {
            if (num != null && num.intValue() == -1) {
                return -1;
            }
            if (num2 != null && num2.intValue() == -1) {
                return -1;
            }
        }
        return Math.max(num == null ? -1 : num.intValue(), num2 != null ? num2.intValue() : -1);
    }

    public final void b() {
        this.f324528r = 2;
        this.f324524n = null;
        ArrayList arrayList = (ArrayList) this.f324521h;
        int size = arrayList.size() - 1;
        if (size < 0) {
            return;
        }
        int i16 = 0;
        while (true) {
            int i17 = i16 + 1;
            b bVar = (b) ((o5.a) arrayList.get(i16));
            a aVar = bVar.f430133a;
            aVar.getClass();
            ((ArrayList) aVar.f324521h).remove(bVar);
            ((r) bVar.f430134b).resumeWith(Result.m311constructorimpl(f0.f319900a));
            if (i17 > size) {
                return;
            } else {
                i16 = i17;
            }
        }
    }

    public final void c(Drawable drawable, Rect targetBounds) {
        o.g(drawable, "drawable");
        o.g(targetBounds, "targetBounds");
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            drawable.setBounds(targetBounds);
            return;
        }
        int iWidth = targetBounds.width();
        int iHeight = targetBounds.height();
        double d16 = f.d(intrinsicWidth, intrinsicHeight, iWidth, iHeight, this.f324517d);
        double d17 = 2;
        int iA = d.a((iWidth - (intrinsicWidth * d16)) / d17);
        int iA2 = d.a((iHeight - (d16 * intrinsicHeight)) / d17);
        drawable.setBounds(targetBounds.left + iA, targetBounds.top + iA2, targetBounds.right - iA, targetBounds.bottom - iA2);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int iSave;
        Drawable drawable;
        o.g(canvas, "canvas");
        int i16 = this.f324528r;
        if (i16 == 0) {
            Drawable drawable2 = this.f324524n;
            if (drawable2 == null) {
                return;
            }
            drawable2.setAlpha(this.f324527q);
            iSave = canvas.save();
            try {
                drawable2.draw(canvas);
                return;
            } finally {
            }
        }
        Drawable drawable3 = this.f324525o;
        if (i16 == 2) {
            if (drawable3 == null) {
                return;
            }
            drawable3.setAlpha(this.f324527q);
            iSave = canvas.save();
            try {
                drawable3.draw(canvas);
                return;
            } finally {
            }
        }
        double dUptimeMillis = (SystemClock.uptimeMillis() - this.f324526p) / this.f324518e;
        double d16 = p.d(dUptimeMillis, 0.0d, 1.0d);
        int i17 = this.f324527q;
        int i18 = (int) (d16 * i17);
        if (this.f324519f) {
            i17 -= i18;
        }
        boolean z16 = dUptimeMillis >= 1.0d;
        if (!z16 && (drawable = this.f324524n) != null) {
            drawable.setAlpha(i17);
            iSave = canvas.save();
            try {
                drawable.draw(canvas);
            } finally {
            }
        }
        if (drawable3 != null) {
            drawable3.setAlpha(i18);
            iSave = canvas.save();
            try {
                drawable3.draw(canvas);
            } finally {
            }
        }
        if (z16) {
            b();
        } else {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f324527q;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        int i16 = this.f324528r;
        if (i16 == 0) {
            Drawable drawable = this.f324524n;
            if (drawable == null) {
                return null;
            }
            return drawable.getColorFilter();
        }
        Drawable drawable2 = this.f324525o;
        if (i16 != 1) {
            if (i16 == 2 && drawable2 != null) {
                return drawable2.getColorFilter();
            }
            return null;
        }
        ColorFilter colorFilter = drawable2 == null ? null : drawable2.getColorFilter();
        if (colorFilter != null) {
            return colorFilter;
        }
        Drawable drawable3 = this.f324524n;
        if (drawable3 == null) {
            return null;
        }
        return drawable3.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f324523m;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f324522i;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f324524n;
        int i16 = this.f324528r;
        if (i16 == 0) {
            if (drawable == null) {
                return -2;
            }
            return drawable.getOpacity();
        }
        Drawable drawable2 = this.f324525o;
        if (i16 == 2) {
            if (drawable2 == null) {
                return -2;
            }
            return drawable2.getOpacity();
        }
        if (drawable != null && drawable2 != null) {
            return Drawable.resolveOpacity(drawable.getOpacity(), drawable2.getOpacity());
        }
        if (drawable != null) {
            return drawable.getOpacity();
        }
        if (drawable2 != null) {
            return drawable2.getOpacity();
        }
        return -2;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable who) {
        o.g(who, "who");
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f324528r == 1;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect bounds) {
        o.g(bounds, "bounds");
        Drawable drawable = this.f324524n;
        if (drawable != null) {
            c(drawable, bounds);
        }
        Drawable drawable2 = this.f324525o;
        if (drawable2 == null) {
            return;
        }
        c(drawable2, bounds);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i16) {
        Drawable drawable = this.f324524n;
        boolean level = drawable == null ? false : drawable.setLevel(i16);
        Drawable drawable2 = this.f324525o;
        return level || (drawable2 == null ? false : drawable2.setLevel(i16));
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] state) {
        o.g(state, "state");
        Drawable drawable = this.f324524n;
        boolean state2 = drawable == null ? false : drawable.setState(state);
        Drawable drawable2 = this.f324525o;
        return state2 || (drawable2 == null ? false : drawable2.setState(state));
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable who, Runnable what, long j16) {
        o.g(who, "who");
        o.g(what, "what");
        scheduleSelf(what, j16);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i16) {
        boolean z16 = false;
        if (i16 >= 0 && i16 <= 255) {
            z16 = true;
        }
        if (!z16) {
            throw new IllegalArgumentException(o.m("Invalid alpha: ", Integer.valueOf(i16)).toString());
        }
        this.f324527q = i16;
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f324524n;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        }
        Drawable drawable2 = this.f324525o;
        if (drawable2 == null) {
            return;
        }
        drawable2.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i16) {
        Drawable drawable = this.f324524n;
        if (drawable != null) {
            drawable.setTint(i16);
        }
        Drawable drawable2 = this.f324525o;
        if (drawable2 == null) {
            return;
        }
        drawable2.setTint(i16);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintBlendMode(BlendMode blendMode) {
        Drawable drawable = this.f324524n;
        if (drawable != null) {
            drawable.setTintBlendMode(blendMode);
        }
        Drawable drawable2 = this.f324525o;
        if (drawable2 == null) {
            return;
        }
        drawable2.setTintBlendMode(blendMode);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f324524n;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
        }
        Drawable drawable2 = this.f324525o;
        if (drawable2 == null) {
            return;
        }
        drawable2.setTintList(colorStateList);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f324524n;
        if (drawable != null) {
            drawable.setTintMode(mode);
        }
        Drawable drawable2 = this.f324525o;
        if (drawable2 == null) {
            return;
        }
        drawable2.setTintMode(mode);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Object obj = this.f324524n;
        Animatable animatable = obj instanceof Animatable ? (Animatable) obj : null;
        if (animatable != null) {
            animatable.start();
        }
        Object obj2 = this.f324525o;
        Animatable animatable2 = obj2 instanceof Animatable ? (Animatable) obj2 : null;
        if (animatable2 != null) {
            animatable2.start();
        }
        if (this.f324528r != 0) {
            return;
        }
        this.f324528r = 1;
        this.f324526p = SystemClock.uptimeMillis();
        ArrayList arrayList = (ArrayList) this.f324521h;
        int size = arrayList.size() - 1;
        if (size >= 0) {
            int i16 = 0;
            while (true) {
                int i17 = i16 + 1;
                ((o5.a) arrayList.get(i16)).getClass();
                if (i17 > size) {
                    break;
                } else {
                    i16 = i17;
                }
            }
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        Object obj = this.f324524n;
        Animatable animatable = obj instanceof Animatable ? (Animatable) obj : null;
        if (animatable != null) {
            animatable.stop();
        }
        Object obj2 = this.f324525o;
        Animatable animatable2 = obj2 instanceof Animatable ? (Animatable) obj2 : null;
        if (animatable2 != null) {
            animatable2.stop();
        }
        if (this.f324528r != 2) {
            b();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable who, Runnable what) {
        o.g(who, "who");
        o.g(what, "what");
        unscheduleSelf(what);
    }
}
