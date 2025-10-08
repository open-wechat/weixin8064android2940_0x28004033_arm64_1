package ez0;

import com.tencent.mm.pointers.PInt;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.x1;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import io.flutter.embedding.android.KeyboardMap;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.util.Arrays;
import java.util.Random;

/* loaded from: classes10.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static final int f224638a;

    /* renamed from: b, reason: collision with root package name */
    public static final int f224639b;

    /* renamed from: c, reason: collision with root package name */
    public static final int f224640c;

    /* renamed from: d, reason: collision with root package name */
    public static final int f224641d;

    /* renamed from: e, reason: collision with root package name */
    public static final int f224642e;

    /* renamed from: f, reason: collision with root package name */
    public static final int f224643f;

    static {
        d(new byte[]{102, 114, 101, 101});
        d(new byte[]{106, 117, 110, 107});
        f224638a = d(new byte[]{109, 100, 97, 116});
        f224639b = d(new byte[]{109, 111, 111, 118});
        d(new byte[]{112, 110, 111, 116});
        d(new byte[]{115, 107, 105, 112});
        d(new byte[]{119, 105, 100, 101});
        d(new byte[]{80, 73, 67, 84});
        f224640c = d(new byte[]{102, 116, 121, 112});
        d(new byte[]{117, 117, 105, 100});
        f224641d = d(new byte[]{99, 109, 111, 118});
        f224642e = d(new byte[]{115, 116, 99, 111});
        f224643f = d(new byte[]{99, 111, 54, 52});
    }

    public static boolean a(String str, String str2) throws Throwable {
        Throwable th6;
        InputStream inputStreamE;
        Exception e16;
        InputStream inputStreamE2;
        byte[] bArr;
        x1 x1VarM;
        x1 x1VarM2;
        z7 z7VarA = z7.a(str);
        String str3 = z7VarA.f199965f;
        if (str3 != null) {
            String strK = e8.k(str3, false, false);
            if (!str3.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z7 z7VarA2 = z7.a(str2);
        String str4 = z7VarA2.f199965f;
        if (str4 != null) {
            String strK2 = e8.k(str4, false, false);
            if (!str4.equals(strK2)) {
                z7VarA2 = new z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
            }
        }
        InputStream inputStream = null;
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        long j16 = 0;
        long j17 = (z2VarO.a() && (x1VarM2 = z2VarO.f199952a.m(z2VarO.f199953b)) != null) ? x1VarM2.f199919c : 0L;
        z2 z2VarO2 = a3.f199467a.o(z7VarA2, null);
        if (z2VarO2.a() && (x1VarM = z2VarO2.f199952a.m(z2VarO2.f199953b)) != null) {
            j16 = x1VarM.f199919c;
        }
        if (j17 != j16) {
            m2.s("MicroMsg.FastStart", "check size not right", null);
            return false;
        }
        long jA = new b().a(str);
        k kVar = new k();
        kVar.a(str, jA);
        int i16 = kVar.f224669f;
        long jA2 = new b().a(str2);
        k kVar2 = new k();
        kVar2.a(str2, jA2);
        int i17 = kVar2.f224669f;
        if (i17 != i16) {
            m2.s("MicroMsg.FastStart", "check duration not right", null);
            return false;
        }
        int iNextInt = new Random().nextInt(i17 - 1) + 1;
        int i18 = iNextInt + 1;
        if (i18 <= i17) {
            i17 = i18;
        }
        PInt pInt = new PInt();
        PInt pInt2 = new PInt();
        kVar.b(iNextInt, i17, pInt, pInt2);
        PInt pInt3 = new PInt();
        PInt pInt4 = new PInt();
        kVar2.b(iNextInt, i17, pInt3, pInt4);
        if (pInt4.value != pInt2.value) {
            m2.s("MicroMsg.FastStart", "check len not right", null);
            return false;
        }
        try {
            inputStreamE2 = w6.E(z7VarA, a3.f199467a.o(z7VarA, z2VarO));
        } catch (Exception e17) {
            e16 = e17;
            inputStreamE2 = null;
            inputStreamE = null;
        } catch (Throwable th7) {
            th6 = th7;
            inputStreamE = null;
            e(inputStream);
            e(inputStreamE);
            throw th6;
        }
        try {
            inputStreamE2.skip(pInt.value);
            bArr = new byte[4096];
            inputStreamE2.read(bArr);
            inputStreamE = w6.E(z7VarA2, a3.f199467a.o(z7VarA2, z2VarO2));
        } catch (Exception e18) {
            e16 = e18;
            inputStreamE = null;
        } catch (Throwable th8) {
            th6 = th8;
            inputStreamE = null;
            inputStream = inputStreamE2;
            e(inputStream);
            e(inputStreamE);
            throw th6;
        }
        try {
            try {
                inputStreamE.skip(pInt3.value);
                byte[] bArr2 = new byte[4096];
                inputStreamE2.read(bArr2);
                if (Arrays.equals(bArr, bArr2)) {
                    m2.s("MicroMsg.FastStart", "check data not right", null);
                    e(inputStreamE2);
                    e(inputStreamE);
                    return false;
                }
            } catch (Throwable th9) {
                th6 = th9;
                inputStream = inputStreamE2;
                e(inputStream);
                e(inputStreamE);
                throw th6;
            }
        } catch (Exception e19) {
            e16 = e19;
            m2.s("MicroMsg.FastStart", "fast start error: " + e16.toString(), null);
            e(inputStreamE2);
            e(inputStreamE);
            return true;
        }
        e(inputStreamE2);
        e(inputStreamE);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009c  */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.tencent.mm.vfs.z7] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.nio.channels.FileChannel] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r5v3, types: [com.tencent.mm.vfs.b3] */
    /* JADX WARN: Type inference failed for: r6v13, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v14, types: [java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean b(java.lang.String r11, java.lang.String r12, com.tencent.mm.pointers.PInt r13) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "fast start error: "
            com.tencent.mm.vfs.z7 r1 = com.tencent.mm.vfs.z7.a(r11)
            r2 = 0
            java.lang.String r3 = r1.f199965f
            if (r3 == 0) goto L24
            java.lang.String r7 = com.tencent.mm.vfs.e8.k(r3, r2, r2)
            boolean r3 = r3.equals(r7)
            if (r3 != 0) goto L24
            com.tencent.mm.vfs.z7 r3 = new com.tencent.mm.vfs.z7
            java.lang.String r5 = r1.f199963d
            java.lang.String r6 = r1.f199964e
            java.lang.String r8 = r1.f199966g
            java.lang.String r9 = r1.f199967h
            r4 = r3
            r4.<init>(r5, r6, r7, r8, r9)
            r1 = r3
        L24:
            com.tencent.mm.vfs.z7 r3 = com.tencent.mm.vfs.z7.a(r12)
            java.lang.String r4 = r3.f199965f
            if (r4 == 0) goto L45
            java.lang.String r8 = com.tencent.mm.vfs.e8.k(r4, r2, r2)
            boolean r4 = r4.equals(r8)
            if (r4 != 0) goto L45
            com.tencent.mm.vfs.z7 r4 = new com.tencent.mm.vfs.z7
            java.lang.String r6 = r3.f199963d
            java.lang.String r7 = r3.f199964e
            java.lang.String r9 = r3.f199966g
            java.lang.String r10 = r3.f199967h
            r5 = r4
            r5.<init>(r6, r7, r8, r9, r10)
            r3 = r4
        L45:
            r4 = 0
            com.tencent.mm.vfs.b3 r5 = com.tencent.mm.vfs.a3.f199467a     // Catch: java.lang.Throwable -> L7b java.lang.Exception -> L7d
            com.tencent.mm.vfs.z2 r5 = r5.o(r1, r4)     // Catch: java.lang.Throwable -> L7b java.lang.Exception -> L7d
            java.nio.channels.ReadableByteChannel r1 = com.tencent.mm.vfs.w6.G(r1, r5)     // Catch: java.lang.Throwable -> L7b java.lang.Exception -> L7d
            java.nio.channels.FileChannel r1 = (java.nio.channels.FileChannel) r1     // Catch: java.lang.Throwable -> L7b java.lang.Exception -> L7d
            com.tencent.mm.vfs.b3 r5 = com.tencent.mm.vfs.a3.f199467a     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L77
            com.tencent.mm.vfs.z2 r5 = r5.o(r3, r4)     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L77
            java.nio.channels.WritableByteChannel r6 = com.tencent.mm.vfs.w6.M(r3, r5, r2)     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L73
            java.nio.channels.FileChannel r6 = (java.nio.channels.FileChannel) r6     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L73
            boolean r2 = c(r1, r6, r13)     // Catch: java.lang.Exception -> L6f java.lang.Throwable -> Lb0
            if (r2 == 0) goto L68
            boolean r2 = a(r11, r12)     // Catch: java.lang.Exception -> L6f java.lang.Throwable -> Lb0
        L68:
            e(r1)
            e(r6)
            goto L9a
        L6f:
            r11 = move-exception
            goto L84
        L71:
            r11 = move-exception
            goto L75
        L73:
            r11 = move-exception
            goto L79
        L75:
            r6 = r4
            goto Lb1
        L77:
            r11 = move-exception
            r5 = r4
        L79:
            r6 = r4
            goto L84
        L7b:
            r11 = move-exception
            goto L7f
        L7d:
            r11 = move-exception
            goto L81
        L7f:
            r6 = r4
            goto Lb2
        L81:
            r1 = r4
            r5 = r1
            r6 = r5
        L84:
            java.lang.String r12 = "MicroMsg.FastStart"
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lb0
            r13.<init>(r0)     // Catch: java.lang.Throwable -> Lb0
            java.lang.String r11 = r11.toString()     // Catch: java.lang.Throwable -> Lb0
            r13.append(r11)     // Catch: java.lang.Throwable -> Lb0
            java.lang.String r11 = r13.toString()     // Catch: java.lang.Throwable -> Lb0
            com.tencent.mm.sdk.platformtools.m2.s(r12, r11, r4)     // Catch: java.lang.Throwable -> Lb0
            goto L68
        L9a:
            if (r2 != 0) goto Laf
            com.tencent.mm.vfs.b3 r11 = com.tencent.mm.vfs.a3.f199467a
            com.tencent.mm.vfs.z2 r11 = r11.o(r3, r5)
            boolean r12 = r11.a()
            if (r12 == 0) goto Laf
            com.tencent.mm.vfs.q2 r12 = r11.f199952a
            java.lang.String r11 = r11.f199953b
            r12.e(r11)
        Laf:
            return r2
        Lb0:
            r11 = move-exception
        Lb1:
            r4 = r1
        Lb2:
            e(r4)
            e(r6)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: ez0.e.b(java.lang.String, java.lang.String, com.tencent.mm.pointers.PInt):boolean");
    }

    public static boolean c(FileChannel fileChannel, FileChannel fileChannel2, PInt pInt) throws Exception {
        long jPosition;
        int i16 = 8;
        ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(8).order(ByteOrder.BIG_ENDIAN);
        long jPosition2 = 0;
        boolean z16 = false;
        boolean z17 = false;
        int i17 = 0;
        long j16 = 0;
        ByteBuffer byteBufferOrder2 = null;
        do {
            byteBufferOrder.clear();
            int i18 = fileChannel.read(byteBufferOrder);
            byteBufferOrder.flip();
            boolean z18 = true;
            boolean z19 = i18 == byteBufferOrder.capacity();
            int i19 = f224639b;
            if (z19) {
                j16 = byteBufferOrder.getInt() & KeyboardMap.kValueMask;
                i17 = byteBufferOrder.getInt();
                if (i17 == f224640c) {
                    int iF = f(j16);
                    byteBufferOrder2 = ByteBuffer.allocateDirect(iF).order(ByteOrder.BIG_ENDIAN);
                    byteBufferOrder.rewind();
                    byteBufferOrder2.put(byteBufferOrder);
                    if (fileChannel.read(byteBufferOrder2) < iF - 8) {
                        z17 = true;
                    } else {
                        byteBufferOrder2.flip();
                        jPosition2 = fileChannel.position();
                        z17 = true;
                    }
                } else if (i17 == i19) {
                    jPosition = fileChannel.position() - 8;
                    if (!z16) {
                        pInt.value = 1;
                        return false;
                    }
                } else {
                    if (i17 == f224638a) {
                        z16 = true;
                    }
                    if (j16 == 1) {
                        byteBufferOrder.clear();
                        byteBufferOrder.clear();
                        int i26 = fileChannel.read(byteBufferOrder);
                        byteBufferOrder.flip();
                        if (i26 == byteBufferOrder.capacity()) {
                            long j17 = byteBufferOrder.getLong();
                            if (j17 < 0) {
                                throw new Exception("uint64 value is too large");
                            }
                            fileChannel.position((fileChannel.position() + j17) - 16);
                            j16 = j17;
                        }
                    } else {
                        fileChannel.position((fileChannel.position() + j16) - 8);
                    }
                }
                long j18 = jPosition;
                if (z17 || !z18) {
                    m2.s("MicroMsg.FastStart", "it can not find moov or ftyp", null);
                    return false;
                }
                if (i17 != i19 || j18 < 0) {
                    m2.s("MicroMsg.FastStart", "it can not find moov atom", null);
                    return false;
                }
                int iF2 = f(j16);
                ByteBuffer byteBufferOrder3 = ByteBuffer.allocateDirect(iF2).order(ByteOrder.BIG_ENDIAN);
                byteBufferOrder3.clear();
                int i27 = fileChannel.read(byteBufferOrder3, j18);
                byteBufferOrder3.flip();
                if (!(i27 == byteBufferOrder3.capacity())) {
                    m2.s("MicroMsg.FastStart", "failed to read moov atom", null);
                    return false;
                }
                if (byteBufferOrder3.getInt(12) == f224641d) {
                    m2.s("MicroMsg.FastStart", "this utility does not support compressed moov atoms yet", null);
                    return false;
                }
                while (byteBufferOrder3.remaining() >= i16) {
                    int iPosition = byteBufferOrder3.position();
                    int i28 = byteBufferOrder3.getInt(iPosition + 4);
                    int i29 = f224643f;
                    int i36 = f224642e;
                    if (i28 == i36 || i28 == i29) {
                        ByteBuffer byteBuffer = byteBufferOrder2;
                        long j19 = j18;
                        if ((byteBufferOrder3.getInt(iPosition) & KeyboardMap.kValueMask) > byteBufferOrder3.remaining()) {
                            m2.s("MicroMsg.FastStart", "bad atom size", null);
                            return false;
                        }
                        boolean z26 = false;
                        byteBufferOrder3.position(iPosition + 12);
                        if (byteBufferOrder3.remaining() < 4) {
                            m2.s("MicroMsg.FastStart", "malformed atom", null);
                            return false;
                        }
                        int iF3 = f(byteBufferOrder3.getInt());
                        if (i28 == i36) {
                            if (byteBufferOrder3.remaining() < iF3 * 4) {
                                m2.s("MicroMsg.FastStart", "bad atom size/element count", null);
                                return false;
                            }
                            int i37 = 0;
                            while (i37 < iF3) {
                                int i38 = byteBufferOrder3.getInt(byteBufferOrder3.position());
                                int i39 = i38 + iF2;
                                if (i38 < 0 && i39 >= 0) {
                                    return z26;
                                }
                                byteBufferOrder3.putInt(i39);
                                i37++;
                                z26 = false;
                            }
                        } else if (i28 == i29) {
                            if (byteBufferOrder3.remaining() < iF3 * 8) {
                                m2.s("MicroMsg.FastStart", "bad atom size/element count", null);
                                return false;
                            }
                            for (int i46 = 0; i46 < iF3; i46++) {
                                byteBufferOrder3.putLong(byteBufferOrder3.getLong(byteBufferOrder3.position()) + iF2);
                            }
                        }
                        byteBufferOrder2 = byteBuffer;
                        j18 = j19;
                        i16 = 8;
                    } else {
                        byteBufferOrder3.position(byteBufferOrder3.position() + 1);
                    }
                }
                long j26 = j18;
                ByteBuffer byteBuffer2 = byteBufferOrder2;
                fileChannel.position(jPosition2);
                if (byteBuffer2 != null) {
                    byteBuffer2.rewind();
                    fileChannel2.write(byteBuffer2);
                }
                byteBufferOrder3.rewind();
                fileChannel2.write(byteBufferOrder3);
                fileChannel.transferTo(jPosition2, j26 - jPosition2, fileChannel2);
                long j27 = iF2;
                fileChannel.transferTo(j26 + j27, (fileChannel.size() - j26) - j27, fileChannel2);
                return true;
            }
            jPosition = -1;
            z18 = false;
            long j182 = jPosition;
            if (z17) {
            }
            m2.s("MicroMsg.FastStart", "it can not find moov or ftyp", null);
            return false;
        } while (j16 >= 8);
        m2.s("MicroMsg.FastStart", "atom size less 8, it error mp4.", null);
        return false;
    }

    public static int d(byte[] bArr) {
        return ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).getInt();
    }

    public static void e(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
                m2.s("MicroMsg.FastStart", "Failed to close file: ", null);
            }
        }
    }

    public static int f(long j16) throws Exception {
        if (j16 > 2147483647L || j16 < 0) {
            throw new Exception("uint32 value is too large");
        }
        return (int) j16;
    }
}
