package gh;

import java.io.File;
import java.io.FileFilter;
import java.util.regex.Pattern;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class b implements FileFilter {

    /* renamed from: a, reason: collision with root package name */
    public static final b f247100a = new b();

    @Override // java.io.FileFilter
    public final boolean accept(File pathname) {
        o.f(pathname, "pathname");
        return Pattern.matches("cpu[0-9]+", pathname.getName());
    }
}
