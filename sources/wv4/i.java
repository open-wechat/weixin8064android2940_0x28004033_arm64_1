package wv4;

import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public interface i {
    void a(int i16, int i17, String str, String str2, int i18);

    default void b(String projectId, String name, int i16) {
        o.g(projectId, "projectId");
        o.g(name, "name");
    }

    void c(String str, String str2, int i16);
}
