package com.tencent.mm.plugin.appbrand.ui;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;

/* loaded from: classes11.dex */
public final class ga extends com.tencent.mm.plugin.appbrand.widget.a {

    /* renamed from: b, reason: collision with root package name */
    public final Resources f84511b;

    /* renamed from: c, reason: collision with root package name */
    public DisplayMetrics f84512c;

    /* renamed from: d, reason: collision with root package name */
    public Configuration f84513d;

    public ga(Resources resources, DisplayMetrics displayMetrics) {
        super(resources);
        this.f84511b = resources;
        this.f84512c = displayMetrics;
        Configuration configuration = new Configuration(resources.getConfiguration());
        this.f84513d = configuration;
        configuration.densityDpi = this.f84512c.densityDpi;
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        displayMetrics2.setTo(resources.getDisplayMetrics());
        c(configuration2, displayMetrics2, false);
    }

    public final void c(Configuration configuration, DisplayMetrics displayMetrics, boolean z16) {
        if (this.f84512c == null || z16) {
            this.f84512c = js4.e.d();
            Configuration configuration2 = new Configuration(configuration);
            this.f84513d = configuration2;
            configuration2.densityDpi = this.f84512c.densityDpi;
        }
        super.updateConfiguration(this.f84513d, this.f84512c);
        this.f84511b.updateConfiguration(configuration, displayMetrics);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.a, android.content.res.Resources
    public Configuration getConfiguration() {
        Configuration configuration = this.f84513d;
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
        DisplayMetrics displayMetrics = this.f84512c;
        return displayMetrics != null ? displayMetrics : super.getDisplayMetrics();
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i16) throws Resources.NotFoundException {
        DisplayMetrics displayMetrics;
        DisplayMetrics displayMetrics2 = this.f84512c;
        if (displayMetrics2 != null) {
            return getDrawableForDensity(i16, displayMetrics2.densityDpi);
        }
        Drawable drawable = this.f84511b.getDrawable(i16);
        if ((drawable instanceof BitmapDrawable) && (displayMetrics = this.f84512c) != null) {
            ((BitmapDrawable) drawable).setTargetDensity(displayMetrics.densityDpi);
        }
        return drawable;
    }

    @Override // android.content.res.Resources
    public Drawable getDrawableForDensity(int i16, int i17) {
        DisplayMetrics displayMetrics;
        if (i17 == 0 && (displayMetrics = this.f84512c) != null) {
            i17 = displayMetrics.densityDpi;
        }
        return this.f84511b.getDrawableForDensity(i16, i17);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.a, android.content.res.Resources
    public void updateConfiguration(Configuration configuration, DisplayMetrics displayMetrics) {
        if (this.f84512c != null) {
            c(configuration, displayMetrics, true);
        } else {
            super.updateConfiguration(configuration, displayMetrics);
        }
    }

    @Override // android.content.res.Resources
    public Drawable getDrawableForDensity(int i16, int i17, Resources.Theme theme) {
        DisplayMetrics displayMetrics;
        if (i17 == 0 && (displayMetrics = this.f84512c) != null) {
            i17 = displayMetrics.densityDpi;
        }
        return this.f84511b.getDrawableForDensity(i16, i17, theme);
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i16, Resources.Theme theme) throws Resources.NotFoundException {
        DisplayMetrics displayMetrics;
        try {
            DisplayMetrics displayMetrics2 = this.f84512c;
            if (displayMetrics2 != null) {
                return getDrawableForDensity(i16, displayMetrics2.densityDpi, theme);
            }
        } catch (NoSuchMethodError e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandUIScreenAdaptiveContextThemeWrapper", e16, "getDrawable(id, theme)", new Object[0]);
            if (theme == null) {
                return getDrawableForDensity(i16, this.f84512c.densityDpi);
            }
        }
        Drawable drawable = this.f84511b.getDrawable(i16, theme);
        if ((drawable instanceof BitmapDrawable) && (displayMetrics = this.f84512c) != null) {
            ((BitmapDrawable) drawable).setTargetDensity(displayMetrics.densityDpi);
        }
        return drawable;
    }
}
