package hy0;

import android.view.View;
import com.tencent.mm.particles.ConfettiView;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public interface a {
    default void a(View confettiView) {
        o.g(confettiView, "confettiView");
    }

    default void b(ConfettiView confettiView) {
        o.g(confettiView, "confettiView");
    }

    default void c(View confettiView) {
        o.g(confettiView, "confettiView");
    }

    int getHeight();

    int getWidth();
}
