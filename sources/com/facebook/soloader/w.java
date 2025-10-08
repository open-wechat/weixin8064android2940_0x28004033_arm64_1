package com.facebook.soloader;

import io.flutter.embedding.android.KeyboardMap;
import java.io.FileInputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.ClosedByInterruptException;

/* loaded from: classes11.dex */
public abstract class w {
    public static String[] a(g gVar) throws ClosedByInterruptException {
        if (!(gVar instanceof h)) {
            return b(gVar);
        }
        h hVar = (h) gVar;
        int i16 = 0;
        while (true) {
            try {
                return b(hVar);
            } catch (ClosedByInterruptException e16) {
                i16++;
                if (i16 > 4) {
                    throw e16;
                }
                Thread.interrupted();
                hVar.getClass();
                FileInputStream fileInputStream = new FileInputStream(hVar.f25661d);
                hVar.f25662e = fileInputStream;
                hVar.f25663f = fileInputStream.getChannel();
            }
        }
    }

    public static String[] b(g gVar) {
        long jD;
        long jD2;
        long j16;
        long jD3;
        int i16;
        int i17;
        long jD4;
        long j17;
        int i18;
        long jD5;
        long jD6;
        int i19;
        long jD7;
        long jD8;
        long jD9;
        long jD10;
        int i26 = 8;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        long jD11 = d(gVar, byteBufferAllocate, 0L);
        if (jD11 != 1179403647) {
            throw new v("file is not ELF: 0x" + Long.toHexString(jD11));
        }
        e(gVar, byteBufferAllocate, 1, 4L);
        boolean z16 = ((short) (byteBufferAllocate.get() & 255)) == 1;
        e(gVar, byteBufferAllocate, 1, 5L);
        if (((short) (byteBufferAllocate.get() & 255)) == 2) {
            byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        }
        if (z16) {
            jD = d(gVar, byteBufferAllocate, 28L);
        } else {
            e(gVar, byteBufferAllocate, 8, 32L);
            jD = byteBufferAllocate.getLong();
        }
        long jC = z16 ? c(gVar, byteBufferAllocate, 44L) : c(gVar, byteBufferAllocate, 56L);
        int iC = c(gVar, byteBufferAllocate, z16 ? 42L : 54L);
        if (jC == 65535) {
            if (z16) {
                jD10 = d(gVar, byteBufferAllocate, 32L);
            } else {
                e(gVar, byteBufferAllocate, 8, 40L);
                jD10 = byteBufferAllocate.getLong();
            }
            jC = z16 ? d(gVar, byteBufferAllocate, jD10 + 28) : d(gVar, byteBufferAllocate, jD10 + 44);
        }
        long j18 = jD;
        long j19 = 0;
        while (true) {
            if (j19 >= jC) {
                jD2 = 0;
                break;
            }
            if ((z16 ? d(gVar, byteBufferAllocate, j18 + 0) : d(gVar, byteBufferAllocate, j18 + 0)) != 2) {
                j18 += iC;
                j19++;
            } else if (z16) {
                jD2 = d(gVar, byteBufferAllocate, j18 + 4);
            } else {
                e(gVar, byteBufferAllocate, 8, j18 + 8);
                jD2 = byteBufferAllocate.getLong();
            }
        }
        long j26 = 0;
        if (jD2 == 0) {
            throw new v("ELF file does not contain dynamic linking information");
        }
        long j27 = jD2;
        long j28 = 0;
        int i27 = 0;
        while (true) {
            if (z16) {
                j16 = jD2;
                jD3 = d(gVar, byteBufferAllocate, j27 + j26);
            } else {
                j16 = jD2;
                e(gVar, byteBufferAllocate, i26, j27 + j26);
                jD3 = byteBufferAllocate.getLong();
            }
            if (jD3 == 1) {
                if (i27 == Integer.MAX_VALUE) {
                    throw new v("malformed DT_NEEDED section");
                }
                i27++;
                i16 = iC;
            } else if (jD3 == 5) {
                if (z16) {
                    i16 = iC;
                    i17 = i27;
                    jD4 = d(gVar, byteBufferAllocate, j27 + 4);
                } else {
                    i16 = iC;
                    i17 = i27;
                    e(gVar, byteBufferAllocate, 8, j27 + 8);
                    jD4 = byteBufferAllocate.getLong();
                }
                j28 = jD4;
                i27 = i17;
            } else {
                i16 = iC;
            }
            j27 += z16 ? 8L : 16L;
            j26 = 0;
            if (jD3 != 0) {
                jD2 = j16;
                iC = i16;
                i26 = 8;
            } else {
                if (j28 == 0) {
                    throw new v("Dynamic section string-table not found");
                }
                int i28 = 0;
                while (true) {
                    if (i28 >= jC) {
                        j17 = 0;
                        break;
                    }
                    if ((z16 ? d(gVar, byteBufferAllocate, jD + j26) : d(gVar, byteBufferAllocate, jD + j26)) == 1) {
                        if (z16) {
                            jD7 = d(gVar, byteBufferAllocate, jD + 8);
                            i19 = 8;
                        } else {
                            i19 = 8;
                            e(gVar, byteBufferAllocate, 8, jD + 16);
                            jD7 = byteBufferAllocate.getLong();
                        }
                        if (z16) {
                            jD8 = d(gVar, byteBufferAllocate, jD + 20);
                        } else {
                            e(gVar, byteBufferAllocate, i19, jD + 40);
                            jD8 = byteBufferAllocate.getLong();
                        }
                        if (jD7 <= j28 && j28 < jD8 + jD7) {
                            if (z16) {
                                jD9 = d(gVar, byteBufferAllocate, jD + 4);
                            } else {
                                e(gVar, byteBufferAllocate, 8, jD + 8);
                                jD9 = byteBufferAllocate.getLong();
                            }
                            j17 = jD9 + (j28 - jD7);
                        }
                    }
                    int i29 = i16;
                    jD += i29;
                    i28++;
                    i16 = i29;
                    j26 = 0;
                }
                long j29 = 0;
                if (j17 == 0) {
                    throw new v("did not find file offset of DT_STRTAB table");
                }
                String[] strArr = new String[i27];
                int i36 = 0;
                while (true) {
                    long j36 = j16 + j29;
                    if (z16) {
                        jD5 = d(gVar, byteBufferAllocate, j36);
                        i18 = 8;
                    } else {
                        i18 = 8;
                        e(gVar, byteBufferAllocate, 8, j36);
                        jD5 = byteBufferAllocate.getLong();
                    }
                    if (jD5 == 1) {
                        if (z16) {
                            jD6 = d(gVar, byteBufferAllocate, j16 + 4);
                        } else {
                            e(gVar, byteBufferAllocate, i18, j16 + 8);
                            jD6 = byteBufferAllocate.getLong();
                        }
                        long j37 = jD6 + j17;
                        StringBuilder sb6 = new StringBuilder();
                        while (true) {
                            long j38 = j37 + 1;
                            e(gVar, byteBufferAllocate, 1, j37);
                            short s16 = (short) (byteBufferAllocate.get() & 255);
                            if (s16 == 0) {
                                break;
                            }
                            sb6.append((char) s16);
                            j37 = j38;
                        }
                        strArr[i36] = sb6.toString();
                        if (i36 == Integer.MAX_VALUE) {
                            throw new v("malformed DT_NEEDED section");
                        }
                        i36++;
                    }
                    j16 += z16 ? 8L : 16L;
                    if (jD5 == 0) {
                        if (i36 == i27) {
                            return strArr;
                        }
                        throw new v("malformed DT_NEEDED section");
                    }
                    j29 = 0;
                }
            }
        }
    }

    public static int c(g gVar, ByteBuffer byteBuffer, long j16) {
        e(gVar, byteBuffer, 2, j16);
        return byteBuffer.getShort() & 65535;
    }

    public static long d(g gVar, ByteBuffer byteBuffer, long j16) {
        e(gVar, byteBuffer, 4, j16);
        return byteBuffer.getInt() & KeyboardMap.kValueMask;
    }

    public static void e(g gVar, ByteBuffer byteBuffer, int i16, long j16) {
        int iP;
        byteBuffer.position(0);
        byteBuffer.limit(i16);
        while (byteBuffer.remaining() > 0 && (iP = gVar.p(byteBuffer, j16)) != -1) {
            j16 += iP;
        }
        if (byteBuffer.remaining() > 0) {
            throw new v("ELF file truncated");
        }
        byteBuffer.position(0);
    }
}
