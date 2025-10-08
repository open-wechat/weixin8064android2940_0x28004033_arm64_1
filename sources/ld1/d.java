package ld1;

import com.google.android.gms.common.util.AndroidUtilsLight;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import od1.g;

/* loaded from: classes8.dex */
public class d extends b {

    /* renamed from: b, reason: collision with root package name */
    public ByteBuffer f297543b;

    /* renamed from: c, reason: collision with root package name */
    public final Random f297544c = new Random();

    public static int i(od1.e eVar) {
        String strA = ((od1.f) eVar).a("Sec-WebSocket-Version");
        if (strA.length() > 0) {
            try {
                return new Integer(strA.trim()).intValue();
            } catch (NumberFormatException unused) {
            }
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ld1.b
    public a a(od1.a aVar, g gVar) {
        od1.f fVar = (od1.f) aVar;
        String strA = fVar.a("Sec-WebSocket-Protocol");
        od1.f fVar2 = (od1.f) gVar;
        String strA2 = fVar2.a("Sec-WebSocket-Protocol");
        boolean zK0 = x8.K0(strA);
        a aVar2 = a.NOT_MATCHED;
        if (!zK0 && !x8.K0(strA2)) {
            String[] strArrSplit = strA.split(", ");
            int length = strArrSplit.length;
            boolean z16 = false;
            int i16 = 0;
            while (true) {
                if (i16 >= length) {
                    break;
                }
                if (strA2.equals(strArrSplit[i16])) {
                    z16 = true;
                    break;
                }
                i16++;
            }
            if (!z16) {
                return aVar2;
            }
        }
        if (fVar.f317965a.containsKey("Sec-WebSocket-Key") && fVar2.f317965a.containsKey("Sec-WebSocket-Accept")) {
            if (h(fVar.a("Sec-WebSocket-Key")).equals(fVar2.a("Sec-WebSocket-Accept"))) {
                return a.MATCHED;
            }
        }
        return aVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ld1.b
    public a b(od1.a aVar) {
        int i16 = i(aVar);
        a aVar2 = a.NOT_MATCHED;
        if (i16 != 7 && i16 != 8) {
            return aVar2;
        }
        od1.f fVar = (od1.f) aVar;
        return fVar.a("Upgrade").equalsIgnoreCase("websocket") && fVar.a("Connection").toLowerCase(Locale.ENGLISH).contains("upgrade") ? a.MATCHED : aVar2;
    }

    @Override // ld1.b
    public b c() {
        return new d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ld1.b
    public od1.b d(od1.b bVar) throws Throwable {
        String strD;
        od1.f fVar = (od1.f) bVar;
        fVar.b("Upgrade", "websocket");
        fVar.b("Connection", "Upgrade");
        fVar.b("Sec-WebSocket-Version", "8");
        byte[] bArr = new byte[16];
        this.f297544c.nextBytes(bArr);
        try {
            strD = pd1.b.d(bArr, 0, 16, 0);
        } catch (IOException unused) {
            strD = null;
        }
        fVar.b("Sec-WebSocket-Key", strD);
        return bVar;
    }

    @Override // ld1.b
    public List f(ByteBuffer byteBuffer) throws md1.b {
        LinkedList linkedList = new LinkedList();
        if (this.f297543b != null) {
            try {
                byteBuffer.mark();
                int iRemaining = byteBuffer.remaining();
                int iRemaining2 = this.f297543b.remaining();
                if (iRemaining2 > iRemaining) {
                    this.f297543b.put(byteBuffer.array(), byteBuffer.position(), iRemaining);
                    byteBuffer.position(byteBuffer.position() + iRemaining);
                    return Collections.emptyList();
                }
                this.f297543b.put(byteBuffer.array(), byteBuffer.position(), iRemaining2);
                byteBuffer.position(byteBuffer.position() + iRemaining2);
                linkedList.add(j((ByteBuffer) this.f297543b.duplicate().position(0)));
                this.f297543b = null;
            } catch (c e16) {
                this.f297543b.limit();
                int i16 = e16.f297542d;
                if (i16 < 0) {
                    throw new md1.b(1002, "Negative count");
                }
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i16);
                this.f297543b.rewind();
                byteBufferAllocate.put(this.f297543b);
                this.f297543b = byteBufferAllocate;
                return f(byteBuffer);
            }
        }
        while (byteBuffer.hasRemaining()) {
            byteBuffer.mark();
            try {
                linkedList.add(j(byteBuffer));
            } catch (c e17) {
                byteBuffer.reset();
                int i17 = e17.f297542d;
                if (i17 < 0) {
                    throw new md1.b(1002, "Negative count");
                }
                ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(i17);
                this.f297543b = byteBufferAllocate2;
                byteBufferAllocate2.put(byteBuffer);
            }
        }
        return linkedList;
    }

    public final String h(String str) throws NoSuchAlgorithmException {
        try {
            byte[] bArrDigest = MessageDigest.getInstance(AndroidUtilsLight.DIGEST_ALGORITHM_SHA1).digest((str.trim() + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").getBytes());
            try {
                return pd1.b.d(bArrDigest, 0, bArrDigest.length, 0);
            } catch (IOException unused) {
                return null;
            }
        } catch (NoSuchAlgorithmException e16) {
            m2.e("MicroMsg.AppBrandNetWork.Draft_10", "not such algorithm " + e16.toString(), null);
            return "";
        }
    }

    public nd1.e j(ByteBuffer byteBuffer) throws md1.b, c {
        nd1.d dVar;
        nd1.f fVar;
        int iRemaining = byteBuffer.remaining();
        int i16 = 2;
        if (iRemaining < 2) {
            throw new c(this, 2);
        }
        byte b16 = byteBuffer.get();
        boolean z16 = (b16 >> 8) != 0;
        byte b17 = (byte) ((b16 & 127) >> 4);
        if (b17 != 0) {
            throw new md1.c("bad rsv " + ((int) b17));
        }
        byte b18 = byteBuffer.get();
        boolean z17 = (b18 & (-128)) != 0;
        int iIntValue = (byte) (b18 & 127);
        byte b19 = (byte) (b16 & 15);
        nd1.d dVar2 = nd1.d.PONG;
        nd1.d dVar3 = nd1.d.PING;
        nd1.d dVar4 = nd1.d.CLOSING;
        if (b19 == 0) {
            dVar = nd1.d.CONTINUOUS;
        } else if (b19 == 1) {
            dVar = nd1.d.TEXT;
        } else if (b19 != 2) {
            switch (b19) {
                case 8:
                    dVar = dVar4;
                    break;
                case 9:
                    dVar = dVar3;
                    break;
                case 10:
                    dVar = dVar2;
                    break;
                default:
                    throw new md1.c("unknow optcode " + ((int) b19));
            }
        } else {
            dVar = nd1.d.BINARY;
        }
        if (!z16 && (dVar == dVar3 || dVar == dVar2 || dVar == dVar4)) {
            throw new md1.c("control frames may no be fragmented");
        }
        if (iIntValue < 0 || iIntValue > 125) {
            if (dVar == dVar3 || dVar == dVar2 || dVar == dVar4) {
                throw new md1.c("more than 125 octets");
            }
            if (iIntValue != 126) {
                i16 = 10;
                if (iRemaining < 10) {
                    throw new c(this, 10);
                }
                byte[] bArr = new byte[8];
                for (int i17 = 0; i17 < 8; i17++) {
                    bArr[i17] = byteBuffer.get();
                }
                long jLongValue = new BigInteger(bArr).longValue();
                if (jLongValue > 2147483647L) {
                    m2.e("MicroMsg.AppBrandNetWork.Draft_10", "Payloadsize is to big...", null);
                } else {
                    iIntValue = (int) jLongValue;
                }
            } else {
                if (iRemaining < 4) {
                    throw new c(this, 4);
                }
                iIntValue = new BigInteger(new byte[]{0, byteBuffer.get(), byteBuffer.get()}).intValue();
                i16 = 4;
            }
        }
        int i18 = i16 + (z17 ? 4 : 0) + iIntValue;
        if (iRemaining < i18) {
            throw new c(this, i18);
        }
        if (iIntValue < 0) {
            throw new md1.b(1002, "Negative count");
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(iIntValue);
        if (z17) {
            byte[] bArr2 = new byte[4];
            byteBuffer.get(bArr2);
            for (int i19 = 0; i19 < iIntValue; i19++) {
                byteBufferAllocate.put((byte) (byteBuffer.get() ^ bArr2[i19 % 4]));
            }
        } else {
            byteBufferAllocate.put(byteBuffer.array(), byteBuffer.position(), byteBufferAllocate.limit());
            byteBuffer.position(byteBuffer.position() + byteBufferAllocate.limit());
        }
        if (dVar == dVar4) {
            fVar = new nd1.b();
        } else {
            fVar = new nd1.f();
            fVar.f310105a = z16;
            fVar.f310106b = dVar;
        }
        byteBufferAllocate.flip();
        fVar.b(byteBufferAllocate);
        return fVar;
    }
}
