package sv0;

import com.tencent.mm.plugin.imgenc.MMIMAGEENCJNI;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.io.FilterOutputStream;
import java.io.IOException;

/* loaded from: classes6.dex */
public class b extends FilterOutputStream {

    /* renamed from: d, reason: collision with root package name */
    public final a f359309d;

    public b(r6 r6Var, long j16) {
        super(w6.J(r6Var.f199852d, r6Var.J(), false));
        this.f359309d = new a(j16);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        super.close();
        a aVar = this.f359309d;
        if (aVar != null) {
            m2.j("MicroMsg.EncEngine", "free mNativePtr: " + aVar.f359308b + " hashcode " + aVar.hashCode(), null);
            MMIMAGEENCJNI.free(aVar.f359308b);
            aVar.f359308b = 0L;
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i16, int i17) throws IOException {
        a aVar = this.f359309d;
        if (aVar.f359308b == 0) {
            StringBuilder sb6 = new StringBuilder("transFor ");
            boolean z16 = x8.f182599a;
            sb6.append(c4.b(true));
            m2.j("MicroMsg.EncEngine", sb6.toString(), null);
        }
        long j16 = i17;
        MMIMAGEENCJNI.transFor(aVar.f359308b, bArr, aVar.f359307a, j16);
        aVar.f359307a += j16;
        super.write(bArr, i16, i17);
    }
}
