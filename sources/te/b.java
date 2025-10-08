package te;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;

/* loaded from: classes11.dex */
public final class b extends com.tencent.mm.plugin.appbrand.widget.a {

    /* renamed from: b */
    public final Resources f363791b;

    /* renamed from: c */
    public DisplayMetrics f363792c;

    /* renamed from: d */
    public Configuration f363793d;

    /* renamed from: e */
    public final /* synthetic */ d f363794e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar, Resources resources, DisplayMetrics displayMetrics) {
        super(resources);
        this.f363794e = dVar;
        this.f363791b = resources;
        this.f363792c = displayMetrics;
        Configuration configuration = new Configuration(resources.getConfiguration());
        this.f363793d = configuration;
        configuration.densityDpi = this.f363792c.densityDpi;
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        displayMetrics2.setTo(resources.getDisplayMetrics());
        c(configuration2, displayMetrics2, false);
    }

    public final void c(Configuration configuration, DisplayMetrics displayMetrics, boolean z16) {
        if (this.f363792c == null || z16) {
            this.f363792c = this.f363794e.f363798c.a(displayMetrics, configuration);
            Configuration configuration2 = new Configuration(configuration);
            this.f363793d = configuration2;
            configuration2.densityDpi = this.f363792c.densityDpi;
        }
        super.updateConfiguration(this.f363793d, this.f363792c);
        this.f363791b.updateConfiguration(configuration, displayMetrics);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.a, android.content.res.Resources
    public Configuration getConfiguration() {
        Configuration configuration = this.f363793d;
        return configuration != null ? configuration : super.getConfiguration();
    }

    @Override // android.content.res.Resources
    public int getDimensionPixelOffset(int i16) {
        return a(i16);
    }

    @Override // android.content.res.Resources
    public int getDimensionPixelSize(int i16) {
        return b(i16);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.a, android.content.res.Resources
    public DisplayMetrics getDisplayMetrics() {
        DisplayMetrics displayMetrics = this.f363792c;
        return displayMetrics != null ? displayMetrics : super.getDisplayMetrics();
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i16) throws Resources.NotFoundException {
        DisplayMetrics displayMetrics;
        DisplayMetrics displayMetrics2 = this.f363792c;
        if (displayMetrics2 != null) {
            return getDrawableForDensity(i16, displayMetrics2.densityDpi);
        }
        Drawable drawable = this.f363791b.getDrawable(i16);
        if ((drawable instanceof BitmapDrawable) && (displayMetrics = this.f363792c) != null) {
            ((BitmapDrawable) drawable).setTargetDensity(displayMetrics.densityDpi);
        }
        return drawable;
    }

    @Override // android.content.res.Resources
    public Drawable getDrawableForDensity(int i16, int i17) {
        DisplayMetrics displayMetrics;
        if (i17 == 0 && (displayMetrics = this.f363792c) != null) {
            i17 = displayMetrics.densityDpi;
        }
        return this.f363791b.getDrawableForDensity(i16, i17);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.a, android.content.res.Resources
    public void updateConfiguration(Configuration configuration, DisplayMetrics displayMetrics) {
        if (this.f363792c != null) {
            c(configuration, displayMetrics, true);
        } else {
            super.updateConfiguration(configuration, displayMetrics);
        }
    }

    @Override // android.content.res.Resources
    public Drawable getDrawableForDensity(int i16, int i17, Resources.Theme theme) {
        DisplayMetrics displayMetrics;
        if (i17 == 0 && (displayMetrics = this.f363792c) != null) {
            i17 = displayMetrics.densityDpi;
        }
        return this.f363791b.getDrawableForDensity(i16, i17, theme);
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i16, Resources.Theme theme) throws Resources.NotFoundException {
        DisplayMetrics displayMetrics;
        DisplayMetrics displayMetrics2 = this.f363792c;
        if (displayMetrics2 != null) {
            return getDrawableForDensity(i16, displayMetrics2.densityDpi, theme);
        }
        Drawable drawable = this.f363791b.getDrawable(i16, theme);
        if ((drawable instanceof BitmapDrawable) && (displayMetrics = this.f363792c) != null) {
            ((BitmapDrawable) drawable).setTargetDensity(displayMetrics.densityDpi);
        }
        return drawable;
    }
}
