package h93;

import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public interface b extends d05.g {
    default boolean F4(int i16) {
        return false;
    }

    default void G4(kt4.c event) {
        o.g(event, "event");
    }

    a K();

    default boolean e6(MultiTaskInfo info, MultiTaskInfo multiTaskInfo) {
        o.g(info, "info");
        return true;
    }
}
