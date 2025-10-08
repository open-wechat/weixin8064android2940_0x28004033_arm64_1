package kk3;

import android.graphics.Rect;
import wq4.t95;

/* loaded from: classes13.dex */
public abstract class x0 {
    public static final void a(Rect rect, t95 proto) {
        kotlin.jvm.internal.o.g(rect, "rect");
        kotlin.jvm.internal.o.g(proto, "proto");
        proto.f410597d.clear();
        proto.f410597d.add(Integer.valueOf(rect.left));
        proto.f410597d.add(Integer.valueOf(rect.top));
        proto.f410597d.add(Integer.valueOf(rect.right));
        proto.f410597d.add(Integer.valueOf(rect.bottom));
    }

    public static final int b(int i16) {
        return i16 % 2 != 0 ? i16 - 1 : i16;
    }
}
