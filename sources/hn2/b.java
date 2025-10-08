package hn2;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public final float f263426a;

    /* renamed from: b, reason: collision with root package name */
    public final Drawable f263427b;

    /* renamed from: c, reason: collision with root package name */
    public final int f263428c;

    /* renamed from: d, reason: collision with root package name */
    public final int f263429d;

    /* renamed from: e, reason: collision with root package name */
    public int f263430e;

    public b(float f16, Drawable drawable) {
        o.g(drawable, "drawable");
        this.f263426a = f16;
        this.f263427b = drawable;
        this.f263428c = 1;
        this.f263429d = -1;
    }

    public final boolean a(float f16) {
        float f17 = f16 - this.f263426a;
        if (f17 == 0.0f) {
            if (this.f263430e == 0) {
                return false;
            }
            this.f263430e = 0;
            return true;
        }
        int i16 = this.f263430e;
        int i17 = this.f263428c;
        if (i16 == 0) {
            this.f263430e = f17 > 0.0f ? i17 : this.f263429d;
        }
        if (this.f263430e == i17) {
            if (f17 < 0.0f) {
                this.f263430e = 0;
                return true;
            }
        } else if (f17 > 0.0f) {
            this.f263430e = 0;
            return true;
        }
        return false;
    }
}
