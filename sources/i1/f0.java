package i1;

import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.RippleDrawable;

/* loaded from: classes12.dex */
public final class f0 extends RippleDrawable {

    /* renamed from: d, reason: collision with root package name */
    public final boolean f266111d;

    /* renamed from: e, reason: collision with root package name */
    public a2.y f266112e;

    /* renamed from: f, reason: collision with root package name */
    public Integer f266113f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f266114g;

    public f0(boolean z16) {
        super(ColorStateList.valueOf(-16777216), null, z16 ? new ColorDrawable(-1) : null);
        this.f266111d = z16;
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.Drawable
    public Rect getDirtyBounds() {
        if (!this.f266111d) {
            this.f266114g = true;
        }
        Rect dirtyBounds = super.getDirtyBounds();
        kotlin.jvm.internal.o.f(dirtyBounds, "super.getDirtyBounds()");
        this.f266114g = false;
        return dirtyBounds;
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public boolean isProjected() {
        return this.f266114g;
    }
}
