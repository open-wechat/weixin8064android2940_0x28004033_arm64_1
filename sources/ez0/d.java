package ez0;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public final class d extends a {

    /* renamed from: w, reason: collision with root package name */
    public final List f224636w;

    /* renamed from: x, reason: collision with root package name */
    public final List f224637x;

    public d(int i16, long j16, int i17, long j17) {
        super(i16, j16, i17, j17);
        this.f224636w = new ArrayList();
        this.f224637x = new ArrayList();
    }

    public final void b(RandomAccessFile source, byte[] atomHead) throws IOException {
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(atomHead, "atomHead");
        if (source.read(atomHead) >= 8) {
            c.e(atomHead, 0);
            if (c.e(atomHead, 4) == a.f224619m) {
                byte[] bArr = new byte[4];
                source.read(bArr);
                byte b16 = bArr[0];
                source.read(bArr);
                int iE = c.e(bArr, 0);
                if (b16 == 1) {
                    bArr = new byte[8];
                }
                for (int i16 = 0; i16 < iE; i16++) {
                    List list = this.f224637x;
                    List list2 = this.f224636w;
                    if (b16 == 1) {
                        source.read(bArr);
                        ((ArrayList) list2).add(Long.valueOf(c.f(bArr, 0)));
                        source.read(bArr);
                        ((ArrayList) list).add(Long.valueOf(c.f(bArr, 0)));
                    } else {
                        source.read(bArr);
                        ((ArrayList) list2).add(Long.valueOf(c.e(bArr, 0)));
                        source.read(bArr);
                        ((ArrayList) list).add(Long.valueOf(c.e(bArr, 0)));
                    }
                    c.h(source, 4L);
                }
            }
        }
    }
}
