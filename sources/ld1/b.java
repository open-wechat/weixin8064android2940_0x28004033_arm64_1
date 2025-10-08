package ld1;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.charset.CodingErrorAction;
import java.util.List;
import od1.g;

/* loaded from: classes8.dex */
public abstract class b {

    /* renamed from: a */
    public jd1.d f297541a = null;

    static {
        pd1.c.b("<policy-file-request/>\u0000");
    }

    public static String e(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
        byte b16 = 48;
        while (true) {
            if (!byteBuffer.hasRemaining()) {
                byteBuffer.position(byteBuffer.position() - byteBufferAllocate.position());
                byteBufferAllocate = null;
                break;
            }
            byte b17 = byteBuffer.get();
            byteBufferAllocate.put(b17);
            if (b16 == 13 && b17 == 10) {
                byteBufferAllocate.limit(byteBufferAllocate.position() - 2);
                byteBufferAllocate.position(0);
                break;
            }
            b16 = b17;
        }
        if (byteBufferAllocate == null) {
            return null;
        }
        byte[] bArrArray = byteBufferAllocate.array();
        int iLimit = byteBufferAllocate.limit();
        CodingErrorAction codingErrorAction = pd1.c.f326637a;
        try {
            return new String(bArrArray, 0, iLimit, "ASCII");
        } catch (UnsupportedEncodingException e16) {
            m2.e("MicroMsg.AppBrandNetWork.Charsetfunctions", e16.toString(), null);
            return "";
        }
    }

    public abstract a a(od1.a aVar, g gVar);

    public abstract a b(od1.a aVar);

    public abstract b c();

    public abstract od1.b d(od1.b bVar);

    public abstract List f(ByteBuffer byteBuffer);

    /* JADX WARN: Multi-variable type inference failed */
    public od1.e g(ByteBuffer byteBuffer) throws md1.d {
        od1.c cVar;
        jd1.d dVar = this.f297541a;
        String strE = e(byteBuffer);
        if (strE == null) {
            throw new md1.a(byteBuffer.capacity() + 128);
        }
        String[] strArrSplit = strE.split(" ", 3);
        if (strArrSplit.length != 3) {
            throw new md1.d();
        }
        if (dVar == jd1.d.CLIENT) {
            od1.d dVar2 = new od1.d();
            dVar2.f317963b = Short.parseShort(strArrSplit[1]);
            dVar2.f317964c = strArrSplit[2];
            cVar = dVar2;
        } else {
            od1.c cVar2 = new od1.c();
            String str = strArrSplit[1];
            if (str == null) {
                m2.j("MicroMsg.AppBrandNetWork.HandshakeImpl1Client", "http resource descriptor must not be null", null);
                cVar = cVar2;
            } else {
                cVar2.f317962b = str;
                cVar = cVar2;
            }
        }
        String strE2 = e(byteBuffer);
        while (strE2 != null && strE2.length() > 0) {
            String[] strArrSplit2 = strE2.split(":", 2);
            if (strArrSplit2.length != 2) {
                throw new md1.d("not an http header");
            }
            cVar.b(strArrSplit2[0], strArrSplit2[1].replaceFirst("^ +", ""));
            strE2 = e(byteBuffer);
        }
        if (strE2 != null) {
            return cVar;
        }
        throw new md1.a();
    }
}
