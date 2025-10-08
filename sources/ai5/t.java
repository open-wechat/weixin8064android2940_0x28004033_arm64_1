package ai5;

import java.io.File;

/* loaded from: classes6.dex */
public final class t extends e {
    /* JADX WARN: Illegal instructions before constructor call */
    public t(File file, File file2, String str, int i16, kotlin.jvm.internal.i iVar) {
        file2 = (i16 & 2) != 0 ? null : file2;
        str = (i16 & 4) != 0 ? null : str;
        kotlin.jvm.internal.o.g(file, "file");
        super(file, file2, str);
    }
}
