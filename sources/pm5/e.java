package pm5;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes11.dex */
public class e extends lm5.a {

    /* renamed from: q, reason: collision with root package name */
    public int f328962q;

    /* renamed from: r, reason: collision with root package name */
    public d f328963r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f328964s;

    public e(InputStream inputStream, int i16) throws IOException {
        super(inputStream, i16);
        this.f328963r = d.NO_BLOCK;
        int i17 = 0;
        long j16 = 0;
        while (true) {
            int i18 = i();
            if (i18 == -1) {
                throw new IOException("Premature end of stream reading size");
            }
            int i19 = i17 + 1;
            j16 |= (i18 & 127) << (i17 * 7);
            if ((i18 & 128) == 0) {
                this.f328962q = (int) j16;
                return;
            }
            i17 = i19;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0127  */
    @Override // java.io.InputStream
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int read(byte[] r12, int r13, int r14) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 352
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: pm5.e.read(byte[], int, int):int");
    }
}
