package fs1;

import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import vj.y6;

/* loaded from: classes14.dex */
public class l {

    /* renamed from: a */
    public final BufferedInputStream f233019a;

    /* renamed from: b */
    public final ByteArrayOutputStream f233020b = new ByteArrayOutputStream();

    public l(InputStream inputStream, es1.a aVar) {
        this.f233019a = new BufferedInputStream(inputStream, 1024);
    }

    public void a(k kVar) throws IOException {
        byte b16;
        long jA;
        byte[] bArr;
        String str;
        int i16;
        do {
            BufferedInputStream bufferedInputStream = this.f233019a;
            byte bA = a.a(bufferedInputStream);
            boolean z16 = (bA & 128) != 0;
            b16 = (byte) (bA & 15);
            byte bA2 = a.a(bufferedInputStream);
            boolean z17 = (bA2 & 128) != 0;
            int iA = (byte) (bA2 & (-129));
            if (iA <= 125) {
                jA = iA;
            } else if (iA == 126) {
                iA = ((a.a(bufferedInputStream) & 255) << 8) | (a.a(bufferedInputStream) & 255);
                jA = iA;
            } else {
                if (iA != 127) {
                    throw new IOException("Unexpected length byte: " + iA);
                }
                jA = 0;
                for (int i17 = 0; i17 < 8; i17++) {
                    jA = (jA << 8) | (a.a(bufferedInputStream) & 255);
                }
            }
            if (z17) {
                int i18 = 4;
                bArr = new byte[4];
                int i19 = 0;
                while (i18 > 0) {
                    int i26 = bufferedInputStream.read(bArr, i19, i18);
                    if (i26 == -1) {
                        throw new EOFException();
                    }
                    i18 -= i26;
                    i19 += i26;
                }
            } else {
                bArr = null;
            }
            int i27 = (int) jA;
            byte[] bArr2 = new byte[i27];
            int i28 = 0;
            int i29 = i27;
            while (i29 > 0) {
                int i36 = bufferedInputStream.read(bArr2, i28, i29);
                if (i36 == -1) {
                    throw new EOFException();
                }
                i29 -= i36;
                i28 += i36;
            }
            int i37 = 0;
            int i38 = 0;
            int i39 = i27;
            while (true) {
                int i46 = i39 - 1;
                if (i39 > 0) {
                    bArr2[i37] = (byte) (bArr[i38 % bArr.length] ^ bArr2[i37]);
                    i37++;
                    i39 = i46;
                    i38++;
                } else {
                    this.f233020b.write(bArr2, 0, i27);
                    if (z16) {
                        byte[] byteArray = this.f233020b.toByteArray();
                        int length = byteArray.length;
                        o oVar = (o) kVar;
                        oVar.getClass();
                        if (b16 == 1) {
                            q qVar = oVar.f233022a;
                            es1.a aVar = qVar.f233026c;
                            String str2 = new String(byteArray, 0, length);
                            es1.k kVar2 = (es1.k) aVar;
                            synchronized (kVar2) {
                                y6 y6Var = (y6) kVar2.f223620g.get(qVar.f233027d);
                                if (y6Var == null) {
                                    m2.e("MicroMsg.DevTools.DevToolsService", "onMessage without attachable", null);
                                } else {
                                    int i47 = es1.e.f223604a[kVar2.f223619f.c(str2).ordinal()];
                                    if (i47 == 1) {
                                        String str3 = kVar2.f223619f.f223631b;
                                        int i48 = m.f233021a;
                                        try {
                                            byte[] bytes = str3.getBytes(rv.f32703b);
                                            qVar.a(b.a((byte) 1, bytes, bytes.length));
                                        } catch (UnsupportedEncodingException e16) {
                                            throw new RuntimeException(e16);
                                        }
                                    } else if (i47 == 2 || i47 != 3) {
                                        y6Var.e(str2);
                                    } else {
                                        y6Var.c(str2);
                                    }
                                }
                            }
                        } else if (b16 != 2) {
                            switch (b16) {
                                case 8:
                                    if (length >= 2) {
                                        i16 = (byteArray[1] & 255) | ((byteArray[0] & 255) << 8);
                                        str = length > 2 ? new String(byteArray, 2, length - 2) : null;
                                    } else {
                                        str = "Unparseable close frame";
                                        i16 = 1006;
                                    }
                                    if (!oVar.f233022a.f233029f) {
                                        oVar.f233022a.c(1000, "Received close frame");
                                    }
                                    oVar.f233022a.b(i16, str);
                                    break;
                                case 9:
                                    oVar.f233022a.a(b.a((byte) 10, byteArray, length));
                                    break;
                                case 10:
                                    break;
                                default:
                                    oVar.f233022a.d(new IOException("Unsupported frame opcode=" + ((int) b16)));
                                    break;
                            }
                        } else {
                            oVar.f233022a.f233026c.getClass();
                        }
                        this.f233020b.reset();
                    }
                }
            }
        } while (b16 != 8);
    }
}
