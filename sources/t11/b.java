package t11;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import gl.pc;
import hi5.e;
import ht4.e0;
import ht4.i0;
import ht4.l0;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class b extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f360228e;

    /* renamed from: d, reason: collision with root package name */
    public final i0 f360229d;

    static {
        e0 e0Var = c.f360230p;
        f360228e = c.f360231q;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(i0 db6) {
        super(db6, c.f360230p, "WxaSecurityStorageInfo", pc.f251878g);
        o.g(db6, "db");
        e0 e0Var = c.f360230p;
        this.f360229d = db6;
    }

    public final byte[] x0(int i16) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            InputStream inputStreamF = w6.F("/dev/urandom");
            try {
                byte[] bArr = new byte[i16];
                int i17 = 0;
                do {
                    int i18 = inputStreamF.read(bArr, i17, i16 - i17);
                    if (i18 < 0) {
                        m2.e("MicroMsg.SecretMMKVStorage.AppBrandStorageSecurityInfoDB", "EOF of /dev/urandom ?!", null);
                        ai5.b.a(inputStreamF, null);
                        return null;
                    }
                    i17 += i18;
                } while (i17 < i16);
                ai5.b.a(inputStreamF, null);
                return bArr;
            } finally {
            }
        } catch (IOException e16) {
            m2.n("MicroMsg.SecretMMKVStorage.AppBrandStorageSecurityInfoDB", e16, " generate salt by [/dev/urandom] faild,  use Random#nextBytes instead", new Object[0]);
            byte[] bArr2 = new byte[i16];
            e.f262034d.i(bArr2);
            return bArr2;
        }
    }
}
