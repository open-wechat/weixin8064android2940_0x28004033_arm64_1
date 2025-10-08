package a2;

import android.graphics.Canvas;

/* loaded from: classes11.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public static final x f752a = new x();

    public final void a(Canvas canvas, boolean z16) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        if (z16) {
            canvas.enableZ();
        } else {
            canvas.disableZ();
        }
    }
}
