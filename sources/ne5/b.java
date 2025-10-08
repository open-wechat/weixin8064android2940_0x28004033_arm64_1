package ne5;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes10.dex */
public abstract class b {
    public static final boolean a(InputStream inputStream, byte[] bArr, int i16, int i17) throws IOException {
        int i18 = 0;
        while (i18 < i17) {
            int i19 = inputStream.read(bArr, i16 + i18, i17 - i18);
            if (i19 < 0) {
                return false;
            }
            i18 += i19;
        }
        return true;
    }
}
