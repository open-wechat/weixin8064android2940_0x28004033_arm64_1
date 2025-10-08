package fi2;

import android.graphics.BlurMaskFilter;

/* loaded from: classes3.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final b f229511d = new b();

    public b() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        return new BlurMaskFilter(50.0f, BlurMaskFilter.Blur.NORMAL);
    }
}
