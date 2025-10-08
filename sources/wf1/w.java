package wf1;

import android.graphics.Bitmap;

/* loaded from: classes8.dex */
public interface w {
    default void a(String imageKey, Bitmap bitmap, String username) {
        kotlin.jvm.internal.o.g(imageKey, "imageKey");
        kotlin.jvm.internal.o.g(username, "username");
    }

    default void b(String imageKey, String path, String username) {
        kotlin.jvm.internal.o.g(imageKey, "imageKey");
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(username, "username");
    }
}
