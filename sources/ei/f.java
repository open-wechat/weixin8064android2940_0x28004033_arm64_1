package ei;

import java.io.File;
import java.io.FileFilter;
import kotlin.jvm.internal.o;

/* loaded from: classes11.dex */
public final class f implements FileFilter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f221368a;

    public f(k kVar, long j16) {
        this.f221368a = j16;
    }

    @Override // java.io.FileFilter
    public final boolean accept(File it) {
        o.g(it, "it");
        return this.f221368a - it.lastModified() > k.f221372a;
    }
}
