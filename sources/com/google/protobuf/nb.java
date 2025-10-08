package com.google.protobuf;

import com.tencent.tavkit.component.TAVPlayer;
import java.nio.ByteBuffer;

/* loaded from: classes14.dex */
public final class nb extends kb {
    public static int f(byte[] bArr, int i16, long j16, int i17) {
        if (i17 == 0) {
            kb kbVar = ob.f26987a;
            if (i16 > -12) {
                return -1;
            }
            return i16;
        }
        if (i17 == 1) {
            return ob.c(i16, ib.h(bArr, j16));
        }
        if (i17 == 2) {
            return ob.d(i16, ib.h(bArr, j16), ib.h(bArr, j16 + 1));
        }
        throw new AssertionError();
    }

    @Override // com.google.protobuf.kb
    public String a(byte[] bArr, int i16, int i17) throws y6 {
        if ((i16 | i17 | ((bArr.length - i16) - i17)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i16), Integer.valueOf(i17)));
        }
        int i18 = i16 + i17;
        char[] cArr = new char[i17];
        int i19 = 0;
        while (i16 < i18) {
            byte bH = ib.h(bArr, i16);
            if (!(bH >= 0)) {
                break;
            }
            i16++;
            cArr[i19] = (char) bH;
            i19++;
        }
        int i26 = i19;
        while (i16 < i18) {
            int i27 = i16 + 1;
            byte bH2 = ib.h(bArr, i16);
            if (bH2 >= 0) {
                int i28 = i26 + 1;
                cArr[i26] = (char) bH2;
                i16 = i27;
                while (true) {
                    i26 = i28;
                    if (i16 >= i18) {
                        break;
                    }
                    byte bH3 = ib.h(bArr, i16);
                    if (!(bH3 >= 0)) {
                        break;
                    }
                    i16++;
                    i28 = i26 + 1;
                    cArr[i26] = (char) bH3;
                }
            } else {
                if (!(bH2 < -32)) {
                    if (bH2 < -16) {
                        if (i27 >= i18 - 1) {
                            throw y6.c();
                        }
                        int i29 = i27 + 1;
                        jb.c(bH2, ib.h(bArr, i27), ib.h(bArr, i29), cArr, i26);
                        i16 = i29 + 1;
                        i26++;
                    } else {
                        if (i27 >= i18 - 2) {
                            throw y6.c();
                        }
                        int i36 = i27 + 1;
                        byte bH4 = ib.h(bArr, i27);
                        int i37 = i36 + 1;
                        jb.a(bH2, bH4, ib.h(bArr, i36), ib.h(bArr, i37), cArr, i26);
                        i26 = i26 + 1 + 1;
                        i16 = i37 + 1;
                    }
                } else {
                    if (i27 >= i18) {
                        throw y6.c();
                    }
                    jb.b(bH2, ib.h(bArr, i27), cArr, i26);
                    i16 = i27 + 1;
                    i26++;
                }
            }
        }
        return new String(cArr, 0, i26);
    }

    @Override // com.google.protobuf.kb
    public String c(ByteBuffer byteBuffer, int i16, int i17) throws y6 {
        if ((i16 | i17 | ((byteBuffer.limit() - i16) - i17)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i16), Integer.valueOf(i17)));
        }
        long j16 = ib.f26821d.j(byteBuffer, ib.f26825h) + i16;
        long j17 = i17 + j16;
        char[] cArr = new char[i17];
        int i18 = 0;
        while (j16 < j17) {
            byte bG = ib.g(j16);
            if (!(bG >= 0)) {
                break;
            }
            j16++;
            cArr[i18] = (char) bG;
            i18++;
        }
        int i19 = i18;
        while (j16 < j17) {
            long j18 = j16 + 1;
            byte bG2 = ib.g(j16);
            if (bG2 >= 0) {
                cArr[i19] = (char) bG2;
                i19++;
                j16 = j18;
                while (j16 < j17) {
                    byte bG3 = ib.g(j16);
                    if (!(bG3 >= 0)) {
                        break;
                    }
                    j16++;
                    cArr[i19] = (char) bG3;
                    i19++;
                }
            } else {
                if (!(bG2 < -32)) {
                    if (bG2 < -16) {
                        if (j18 >= j17 - 1) {
                            throw y6.c();
                        }
                        long j19 = j18 + 1;
                        jb.c(bG2, ib.g(j18), ib.g(j19), cArr, i19);
                        j16 = j19 + 1;
                        i19++;
                    } else {
                        if (j18 >= j17 - 2) {
                            throw y6.c();
                        }
                        long j26 = j18 + 1;
                        long j27 = j26 + 1;
                        jb.a(bG2, ib.g(j18), ib.g(j26), ib.g(j27), cArr, i19);
                        i19 = i19 + 1 + 1;
                        j16 = j27 + 1;
                    }
                } else {
                    if (j18 >= j17) {
                        throw y6.c();
                    }
                    jb.b(bG2, ib.g(j18), cArr, i19);
                    i19++;
                    j16 = j18 + 1;
                }
            }
        }
        return new String(cArr, 0, i19);
    }

    @Override // com.google.protobuf.kb
    public int d(CharSequence charSequence, byte[] bArr, int i16, int i17) {
        char c16;
        long j16;
        long j17;
        long j18;
        char c17;
        int i18;
        char cCharAt;
        long j19 = i16;
        long j26 = i17 + j19;
        int length = charSequence.length();
        if (length > i17 || bArr.length - i17 < i16) {
            char cCharAt2 = charSequence.charAt(length - 1);
            StringBuilder sb6 = new StringBuilder(37);
            sb6.append("Failed writing ");
            sb6.append(cCharAt2);
            sb6.append(" at index ");
            sb6.append(i16 + i17);
            throw new ArrayIndexOutOfBoundsException(sb6.toString());
        }
        int i19 = 0;
        while (true) {
            c16 = '\u0080';
            j16 = 1;
            if (i19 >= length || (cCharAt = charSequence.charAt(i19)) >= '\u0080') {
                break;
            }
            ib.r(bArr, j19, (byte) cCharAt);
            i19++;
            j19 = 1 + j19;
        }
        if (i19 == length) {
            return (int) j19;
        }
        while (i19 < length) {
            char cCharAt3 = charSequence.charAt(i19);
            if (cCharAt3 < c16 && j19 < j26) {
                long j27 = j19 + j16;
                ib.r(bArr, j19, (byte) cCharAt3);
                j18 = j16;
                j17 = j27;
                c17 = c16;
            } else if (cCharAt3 < '\u0800' && j19 <= j26 - 2) {
                long j28 = j19 + j16;
                ib.r(bArr, j19, (byte) ((cCharAt3 >>> 6) | TAVPlayer.VIDEO_PLAYER_HEIGHT));
                long j29 = j28 + j16;
                ib.r(bArr, j28, (byte) ((cCharAt3 & '?') | 128));
                long j36 = j16;
                c17 = '\u0080';
                j17 = j29;
                j18 = j36;
            } else {
                if ((cCharAt3 >= '\ud800' && '\udfff' >= cCharAt3) || j19 > j26 - 3) {
                    if (j19 > j26 - 4) {
                        if ('\ud800' <= cCharAt3 && cCharAt3 <= '\udfff' && ((i18 = i19 + 1) == length || !Character.isSurrogatePair(cCharAt3, charSequence.charAt(i18)))) {
                            throw new mb(i19, length);
                        }
                        StringBuilder sb7 = new StringBuilder(46);
                        sb7.append("Failed writing ");
                        sb7.append(cCharAt3);
                        sb7.append(" at index ");
                        sb7.append(j19);
                        throw new ArrayIndexOutOfBoundsException(sb7.toString());
                    }
                    int i26 = i19 + 1;
                    if (i26 != length) {
                        char cCharAt4 = charSequence.charAt(i26);
                        if (Character.isSurrogatePair(cCharAt3, cCharAt4)) {
                            int codePoint = Character.toCodePoint(cCharAt3, cCharAt4);
                            long j37 = j19 + 1;
                            ib.r(bArr, j19, (byte) ((codePoint >>> 18) | 240));
                            long j38 = j37 + 1;
                            c17 = '\u0080';
                            ib.r(bArr, j37, (byte) (((codePoint >>> 12) & 63) | 128));
                            long j39 = j38 + 1;
                            ib.r(bArr, j38, (byte) (((codePoint >>> 6) & 63) | 128));
                            j18 = 1;
                            j17 = j39 + 1;
                            ib.r(bArr, j39, (byte) ((codePoint & 63) | 128));
                            i19 = i26;
                        } else {
                            i19 = i26;
                        }
                    }
                    throw new mb(i19 - 1, length);
                }
                long j46 = j19 + j16;
                ib.r(bArr, j19, (byte) ((cCharAt3 >>> '\f') | 480));
                long j47 = j46 + j16;
                ib.r(bArr, j46, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                ib.r(bArr, j47, (byte) ((cCharAt3 & '?') | 128));
                j17 = j47 + 1;
                j18 = 1;
                c17 = '\u0080';
            }
            i19++;
            c16 = c17;
            long j48 = j18;
            j19 = j17;
            j16 = j48;
        }
        return (int) j19;
    }

    /* JADX WARN: Code restructure failed: missing block: B:156:0x0034, code lost:
    
        if (com.google.protobuf.ib.h(r23, r4) > (-65)) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0065, code lost:
    
        if (com.google.protobuf.ib.h(r23, r4) > (-65)) goto L175;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x00a9, code lost:
    
        if (com.google.protobuf.ib.h(r23, r4) > (-65)) goto L196;
     */
    @Override // com.google.protobuf.kb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int e(int r22, byte[] r23, int r24, int r25) {
        /*
            Method dump skipped, instructions count: 372
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.nb.e(int, byte[], int, int):int");
    }
}
