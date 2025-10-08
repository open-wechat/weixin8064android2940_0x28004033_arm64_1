package xb4;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import com.tencent.mm.plugin.vlog.ui.plugin.timecrop.TimeCropSliderSeekBar;

/* loaded from: classes12.dex */
public class d extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    public boolean f422233a = false;

    /* renamed from: b, reason: collision with root package name */
    public final Drawable f422234b;

    /* renamed from: c, reason: collision with root package name */
    public final Drawable f422235c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TimeCropSliderSeekBar f422236d;

    public d(TimeCropSliderSeekBar timeCropSliderSeekBar, Drawable drawable, Drawable drawable2) {
        this.f422236d = timeCropSliderSeekBar;
        this.f422234b = drawable;
        this.f422235c = drawable2;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f422233a ? this.f422234b : this.f422235c;
        if (!getBounds().equals(drawable.getBounds())) {
            drawable.setBounds(getBounds());
        }
        drawable.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i16) {
        this.f422234b.setAlpha(i16);
        this.f422235c.setAlpha(i16);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f422234b.setColorFilter(colorFilter);
        this.f422235c.setColorFilter(colorFilter);
    }
}
