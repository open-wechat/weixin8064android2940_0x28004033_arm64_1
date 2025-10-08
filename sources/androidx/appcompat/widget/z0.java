package androidx.appcompat.widget;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;

/* loaded from: classes12.dex */
public class z0 extends i0.a {

    /* renamed from: e, reason: collision with root package name */
    public boolean f5604e;

    public z0(Drawable drawable) {
        super(drawable);
        this.f5604e = true;
    }

    @Override // i0.a, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f5604e) {
            super.draw(canvas);
        }
    }

    @Override // i0.a, android.graphics.drawable.Drawable
    public void setHotspot(float f16, float f17) {
        if (this.f5604e) {
            super.setHotspot(f16, f17);
        }
    }

    @Override // i0.a, android.graphics.drawable.Drawable
    public void setHotspotBounds(int i16, int i17, int i18, int i19) {
        if (this.f5604e) {
            super.setHotspotBounds(i16, i17, i18, i19);
        }
    }

    @Override // i0.a, android.graphics.drawable.Drawable
    public boolean setState(int[] iArr) {
        if (this.f5604e) {
            return super.setState(iArr);
        }
        return false;
    }

    @Override // i0.a, android.graphics.drawable.Drawable
    public boolean setVisible(boolean z16, boolean z17) {
        if (this.f5604e) {
            return super.setVisible(z16, z17);
        }
        return false;
    }
}
