package g51;

import android.graphics.RectF;

/* loaded from: classes13.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public final float f236120a;

    /* renamed from: b, reason: collision with root package name */
    public final float f236121b;

    /* renamed from: c, reason: collision with root package name */
    public final float f236122c;

    /* renamed from: d, reason: collision with root package name */
    public final float f236123d;

    public d(f fVar, RectF rectF) {
        this.f236120a = rectF.centerX() - (rectF.width() / 2.0f);
        this.f236121b = rectF.centerY() - (rectF.height() / 2.0f);
        this.f236122c = rectF.width();
        this.f236123d = rectF.height();
    }

    public d(f fVar, float f16, float f17, float f18, float f19) {
        this.f236120a = f16;
        this.f236121b = f17;
        this.f236122c = f18;
        this.f236123d = f19;
    }
}
