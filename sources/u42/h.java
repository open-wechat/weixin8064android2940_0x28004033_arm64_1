package u42;

import android.content.Intent;
import kotlin.jvm.internal.o;
import wq4.g21;
import wq4.v61;
import wq4.zg0;

/* loaded from: classes3.dex */
public interface h {
    default void c2(g21 resp) {
        o.g(resp, "resp");
    }

    default void e2(Intent intent, zg0 enterLiveParams) {
        o.g(intent, "intent");
        o.g(enterLiveParams, "enterLiveParams");
    }

    default void onLiveEnd() {
    }

    default void onLiveMsg(g21 resp) {
        o.g(resp, "resp");
    }

    default void onLiveStart(v61 v61Var) {
    }

    default void x3(v61 resp) {
        o.g(resp, "resp");
    }
}
