package c75;

import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes4.dex */
public interface u {
    default boolean F(View itemView, MotionEvent event, c item, int i16) {
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(event, "event");
        kotlin.jvm.internal.o.g(item, "item");
        return false;
    }

    default void G(View itemView, c data, int i16) {
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(data, "data");
    }

    default boolean y(View itemView, c data, int i16) {
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(data, "data");
        return false;
    }
}
