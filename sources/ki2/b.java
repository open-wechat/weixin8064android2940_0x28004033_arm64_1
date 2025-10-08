package ki2;

import android.graphics.drawable.GradientDrawable;
import android.text.style.ImageSpan;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class b extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final b f289902d = new b();

    public b() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        int iD = h.f289923a.d();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setBounds(0, 0, iD, 1);
        return new ImageSpan(gradientDrawable);
    }
}
