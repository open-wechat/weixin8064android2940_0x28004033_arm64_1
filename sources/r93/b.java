package r93;

import android.content.Context;
import com.tencent.mm.autogen.events.MultiTaskTabChangedEvent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public interface b {
    default Object a() {
        return null;
    }

    default boolean b() {
        return true;
    }

    default boolean c(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return ((w50.j) ((w50.i) bv4.n0.c(w50.i.class))).ga(context);
    }

    default boolean d() {
        return false;
    }

    default boolean e() {
        return false;
    }

    default int f() {
        return -1;
    }

    default void g(int i16, int i17) {
    }

    default void h(int i16) {
        m2.j("MicroMsg.MultiTaskCallback", "multiTaskTabChanged, curIndex: %s", Integer.valueOf(i16));
        MultiTaskTabChangedEvent multiTaskTabChangedEvent = new MultiTaskTabChangedEvent();
        multiTaskTabChangedEvent.f51852g.f212608a = i16;
        multiTaskTabChangedEvent.e();
    }
}
