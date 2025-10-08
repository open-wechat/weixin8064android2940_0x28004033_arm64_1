package rj0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public class b extends i {

    /* renamed from: b, reason: collision with root package name */
    public final h f346453b;

    public b(String str, String str2, h hVar) {
        super(str);
        this.f346453b = hVar;
    }

    @Override // rj0.i
    public tj0.f a() {
        return this.f346453b.a(this.f346460a);
    }

    @Override // rj0.i
    public void b(OutputStream stream) {
        String filePath = (String) this.f346460a;
        o.g(filePath, "filePath");
        o.g(stream, "stream");
        if (!w6.k(filePath)) {
            return;
        }
        try {
            InputStream inputStreamF = w6.F(filePath);
            if (inputStreamF == null) {
                return;
            }
            try {
                byte[] bArr = new byte[4096];
                while (true) {
                    int i16 = inputStreamF.read(bArr);
                    if (i16 == -1) {
                        ai5.b.a(inputStreamF, null);
                        return;
                    }
                    stream.write(bArr, 0, i16);
                }
            } finally {
            }
        } catch (Throwable th6) {
            ql3.f.INSTANCE.idkeyStat(1299L, 12L, 1L, false);
            m2.n("MicroMsg.Loader.DiskFunction", th6, "save failed. path:".concat(filePath), new Object[0]);
        }
    }
}
