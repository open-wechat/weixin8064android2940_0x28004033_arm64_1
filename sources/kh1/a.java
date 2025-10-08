package kh1;

import android.os.storage.StorageVolume;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Field;
import wk5.n0;

/* loaded from: classes10.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f289460a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static final Field f289461b;

    static {
        Field field = (Field) Class.class.getDeclaredMethod("getDeclaredField", String.class).invoke(StorageVolume.class, "mPath");
        if (field != null) {
            field.setAccessible(true);
        }
        f289461b = field;
    }

    public final long a(InputStream input, OutputStream out, d dVar, int i16) throws IOException {
        kotlin.jvm.internal.o.g(input, "input");
        kotlin.jvm.internal.o.g(out, "out");
        byte[] bArr = new byte[i16];
        int i17 = input.read(bArr);
        long j16 = 0;
        long j17 = 0;
        while (i17 >= 0) {
            out.write(bArr, 0, i17);
            long j18 = i17;
            j17 += j18;
            j16 += j18;
            if (j16 >= 10485760) {
                if (dVar != null) {
                    dVar.a(j16);
                }
                j16 = 0;
            }
            i17 = input.read(bArr);
        }
        if (j16 != 0 && dVar != null) {
            dVar.a(j16);
        }
        return j17;
    }

    public final String b(String parent, String fileName) {
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(fileName, "fileName");
        if (n0.B(parent, File.separatorChar, false, 2, null) || n0.e0(fileName, File.separatorChar, false, 2, null)) {
            return parent.concat(fileName);
        }
        return parent + File.separatorChar + fileName;
    }
}
