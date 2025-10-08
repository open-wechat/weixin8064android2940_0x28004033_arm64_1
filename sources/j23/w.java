package j23;

import com.tencent.mm.plugin.magicbrush.MBBuildConfig;

/* loaded from: classes8.dex */
public interface w {
    default void b() {
    }

    default void e(String envId, String msg) {
        kotlin.jvm.internal.o.g(envId, "envId");
        kotlin.jvm.internal.o.g(msg, "msg");
    }

    default void i(int i16) {
    }

    default void onCreated() {
    }

    default void onDestroy() {
    }

    default void s(x dispatcher) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
    }

    MBBuildConfig t();
}
