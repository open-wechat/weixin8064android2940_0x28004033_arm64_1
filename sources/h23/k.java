package h23;

import android.animation.AnimatorSet;
import android.graphics.PointF;
import android.widget.TextView;

/* loaded from: classes10.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final String f258488a;

    /* renamed from: b, reason: collision with root package name */
    public final PointF f258489b;

    /* renamed from: c, reason: collision with root package name */
    public final float f258490c;

    /* renamed from: d, reason: collision with root package name */
    public final float f258491d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f258492e;

    /* renamed from: f, reason: collision with root package name */
    public final float f258493f;

    /* renamed from: g, reason: collision with root package name */
    public int f258494g;

    /* renamed from: h, reason: collision with root package name */
    public AnimatorSet f258495h;

    public k(String text, PointF endPos, float f16, float f17) {
        kotlin.jvm.internal.o.g(text, "text");
        kotlin.jvm.internal.o.g(endPos, "endPos");
        this.f258488a = text;
        this.f258489b = endPos;
        this.f258490c = f16;
        this.f258491d = f17;
        this.f258494g = 1;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k(String text, PointF endPos, float f16, float f17, float f18) {
        this(text, endPos, f16, f17);
        kotlin.jvm.internal.o.g(text, "text");
        kotlin.jvm.internal.o.g(endPos, "endPos");
        this.f258493f = f18;
    }
}
