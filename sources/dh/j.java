package dh;

import java.io.File;
import java.io.FileFilter;
import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public final class j implements FileFilter {

    /* renamed from: a, reason: collision with root package name */
    public static final j f211378a = new j();

    @Override // java.io.FileFilter
    public final boolean accept(File pathname) {
        kotlin.jvm.internal.o.f(pathname, "pathname");
        return Pattern.matches("cpu[0-9]+", pathname.getName());
    }
}
