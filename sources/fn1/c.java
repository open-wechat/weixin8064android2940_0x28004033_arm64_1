package fn1;

import com.tencent.mm.sdk.platformtools.m2;
import hn1.d;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.h2;
import kotlinx.coroutines.l;
import kotlinx.coroutines.p1;
import ph5.v;

/* loaded from: classes13.dex */
public final class c {

    /* renamed from: d */
    public int f231947d;

    /* renamed from: e */
    public int f231948e;

    /* renamed from: a */
    public final gn1.b f231944a = new gn1.b();

    /* renamed from: b */
    public final d f231945b = new hn1.c();

    /* renamed from: c */
    public final in1.b f231946c = new in1.a();

    /* renamed from: f */
    public final List f231949f = new ArrayList();

    public final void a() {
        hn1.c cVar = (hn1.c) this.f231945b;
        cVar.f263422b = false;
        ((ArrayList) cVar.f263421a).clear();
        if (cVar.f263423c != null && cVar.f263422b) {
            l.d(h2.f293122d, p1.f293216c, null, new hn1.b(cVar, null), 2, null);
        }
        in1.a aVar = (in1.a) this.f231946c;
        aVar.getClass();
        aVar.f271226a = false;
        Thread.sleep(50L);
        gn1.b bVar = this.f231944a;
        if (bVar.f254662a == gn1.c.f254666f) {
            Socket socket = bVar.f254663b;
            o.d(socket);
            socket.close();
            bVar.f254662a = gn1.c.f254664d;
            bVar.f254663b = new Socket();
        }
    }

    public final int b(byte b16, byte[] data, byte b17) throws IOException {
        o.g(data, "data");
        int length = data.length + 12;
        byte[] bArr = new byte[12];
        bArr[0] = (byte) 105;
        bArr[1] = (byte) 2;
        bArr[2] = (byte) (length & 255);
        bArr[3] = (byte) ((length >>> 8) & 255);
        bArr[4] = (byte) ((length >>> 16) & 255);
        bArr[5] = (byte) ((length >>> 24) & 255);
        bArr[6] = (byte) 12;
        bArr[7] = (byte) 0;
        bArr[8] = b16;
        if (b16 == 1) {
            int i16 = this.f231948e + 1;
            this.f231948e = i16;
            bArr[9] = (byte) (i16 & 255);
            bArr[10] = (byte) ((i16 >>> 8) & 255);
        }
        if (b16 == 2) {
            int i17 = this.f231947d + 1;
            this.f231947d = i17;
            bArr[9] = (byte) (i17 & 255);
            bArr[10] = (byte) ((i17 >>> 8) & 255);
        }
        bArr[11] = b17;
        byte[] bArrW = v.w(bArr, data);
        in1.a aVar = (in1.a) this.f231946c;
        aVar.getClass();
        try {
        } catch (Exception unused) {
            m2.e("MicroMsg.RemoteWriter", "error happened in send data", null);
        }
        if (!aVar.f271226a) {
            return 0;
        }
        Socket socket = aVar.f271228c;
        if (socket == null || !socket.isConnected()) {
            m2.e("MicroMsg.RemoteWriter", "socket not connected", null);
            return -1;
        }
        OutputStream outputStream = aVar.f271227b;
        if (outputStream != null) {
            outputStream.write(bArrW);
        }
        OutputStream outputStream2 = aVar.f271227b;
        if (outputStream2 == null) {
            return 0;
        }
        outputStream2.flush();
        return 0;
    }
}
