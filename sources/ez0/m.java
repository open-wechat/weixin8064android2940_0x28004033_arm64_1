package ez0;

import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: classes10.dex */
public final class m extends a {

    /* renamed from: w, reason: collision with root package name */
    public long f224674w;

    public final void b(RandomAccessFile source, byte[] atomHead) throws IOException {
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(atomHead, "atomHead");
        byte[] bArr = new byte[4];
        c.h(source, 12L);
        source.read(bArr);
        this.f224674w = c.e(bArr, 0);
        source.read(bArr);
        c.e(bArr, 0);
    }
}
