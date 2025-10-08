package js4;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public final class u extends a {

    /* renamed from: b, reason: collision with root package name */
    public final Resources f284073b;

    /* renamed from: c, reason: collision with root package name */
    public Configuration f284074c;

    /* renamed from: d, reason: collision with root package name */
    public DisplayMetrics f284075d;

    /* renamed from: e, reason: collision with root package name */
    public final int f284076e;

    public u(Resources resources, int i16, DisplayMetrics displayMetrics) {
        super(resources);
        this.f284076e = 0;
        this.f284073b = resources;
        Configuration configuration = new Configuration(resources.getConfiguration());
        this.f284074c = configuration;
        this.f284075d = displayMetrics;
        configuration.densityDpi = displayMetrics.densityDpi;
        this.f284076e = i16;
        if (i16 == 1) {
            j.b(configuration, true);
        } else if (i16 == 2) {
            j.b(configuration, false);
        }
        a(this.f284074c, this.f284075d, false);
    }

    public final void a(Configuration configuration, DisplayMetrics displayMetrics, boolean z16) {
        int i16 = this.f284076e;
        if (i16 != 0 || z16) {
            this.f284074c = new Configuration(configuration);
            this.f284075d = e.d();
            if (i16 == 1) {
                j.b(this.f284074c, true);
            } else if (i16 == 2) {
                j.b(this.f284074c, false);
            }
        }
        super.updateConfiguration(this.f284074c, this.f284075d);
    }

    @Override // js4.a, android.content.res.Resources
    public Configuration getConfiguration() {
        Configuration configuration = this.f284074c;
        return configuration != null ? configuration : super.getConfiguration();
    }

    @Override // js4.a, android.content.res.Resources
    public DisplayMetrics getDisplayMetrics() {
        DisplayMetrics displayMetrics = this.f284075d;
        return displayMetrics != null ? displayMetrics : super.getDisplayMetrics();
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i16) throws Resources.NotFoundException {
        DisplayMetrics displayMetrics;
        DisplayMetrics displayMetrics2 = this.f284075d;
        if (displayMetrics2 != null) {
            return getDrawableForDensity(i16, displayMetrics2.densityDpi);
        }
        Drawable drawable = this.f284073b.getDrawable(i16);
        if ((drawable instanceof BitmapDrawable) && (displayMetrics = this.f284075d) != null) {
            ((BitmapDrawable) drawable).setTargetDensity(displayMetrics.densityDpi);
        }
        return drawable;
    }

    @Override // android.content.res.Resources
    public Drawable getDrawableForDensity(int i16, int i17) {
        DisplayMetrics displayMetrics;
        if (i17 == 0 && (displayMetrics = this.f284075d) != null) {
            i17 = displayMetrics.densityDpi;
        }
        return this.f284073b.getDrawableForDensity(i16, i17);
    }

    @Override // js4.a, android.content.res.Resources
    public void updateConfiguration(Configuration configuration, DisplayMetrics displayMetrics) {
        if (this.f284076e != 0) {
            a(configuration, displayMetrics, true);
        } else {
            super.updateConfiguration(configuration, displayMetrics);
        }
    }

    @Override // android.content.res.Resources
    public Drawable getDrawableForDensity(int i16, int i17, Resources.Theme theme) {
        DisplayMetrics displayMetrics;
        if (i17 == 0 && (displayMetrics = this.f284075d) != null) {
            i17 = displayMetrics.densityDpi;
        }
        return this.f284073b.getDrawableForDensity(i16, i17, theme);
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i16, Resources.Theme theme) throws Resources.NotFoundException {
        DisplayMetrics displayMetrics;
        try {
            DisplayMetrics displayMetrics2 = this.f284075d;
            if (displayMetrics2 != null) {
                return getDrawableForDensity(i16, displayMetrics2.densityDpi, theme);
            }
        } catch (NoSuchMethodError e16) {
            m2.n("MicroMsg.UIModeResource", e16, "getDrawable(id, theme)", new Object[0]);
            if (theme == null) {
                return getDrawableForDensity(i16, this.f284075d.densityDpi);
            }
        }
        Drawable drawable = this.f284073b.getDrawable(i16, theme);
        if ((drawable instanceof BitmapDrawable) && (displayMetrics = this.f284075d) != null) {
            ((BitmapDrawable) drawable).setTargetDensity(displayMetrics.densityDpi);
        }
        return drawable;
    }
}
