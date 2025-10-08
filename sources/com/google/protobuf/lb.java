package com.google.protobuf;

import com.tencent.tavkit.component.TAVPlayer;
import java.nio.ByteBuffer;

/* loaded from: classes14.dex */
public final class lb extends kb {
    @Override // com.google.protobuf.kb
    public String a(byte[] bArr, int i16, int i17) throws y6 {
        if ((i16 | i17 | ((bArr.length - i16) - i17)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i16), Integer.valueOf(i17)));
        }
        int i18 = i16 + i17;
        char[] cArr = new char[i17];
        int i19 = 0;
        while (i16 < i18) {
            byte b16 = bArr[i16];
            if (!(b16 >= 0)) {
                break;
            }
            i16++;
            cArr[i19] = (char) b16;
            i19++;
        }
        int i26 = i19;
        while (i16 < i18) {
            int i27 = i16 + 1;
            byte b17 = bArr[i16];
            if (b17 >= 0) {
                int i28 = i26 + 1;
                cArr[i26] = (char) b17;
                i16 = i27;
                while (true) {
                    i26 = i28;
                    if (i16 >= i18) {
                        break;
                    }
                    byte b18 = bArr[i16];
                    if (!(b18 >= 0)) {
                        break;
                    }
                    i16++;
                    i28 = i26 + 1;
                    cArr[i26] = (char) b18;
                }
            } else {
                if (!(b17 < -32)) {
                    if (b17 < -16) {
                        if (i27 >= i18 - 1) {
                            throw y6.c();
                        }
                        int i29 = i27 + 1;
                        jb.c(b17, bArr[i27], bArr[i29], cArr, i26);
                        i16 = i29 + 1;
                        i26++;
                    } else {
                        if (i27 >= i18 - 2) {
                            throw y6.c();
                        }
                        int i36 = i27 + 1;
                        byte b19 = bArr[i27];
                        int i37 = i36 + 1;
                        jb.a(b17, b19, bArr[i36], bArr[i37], cArr, i26);
                        i26 = i26 + 1 + 1;
                        i16 = i37 + 1;
                    }
                } else {
                    if (i27 >= i18) {
                        throw y6.c();
                    }
                    jb.b(b17, bArr[i27], cArr, i26);
                    i16 = i27 + 1;
                    i26++;
                }
            }
        }
        return new String(cArr, 0, i26);
    }

    @Override // com.google.protobuf.kb
    public String c(ByteBuffer byteBuffer, int i16, int i17) {
        return b(byteBuffer, i16, i17);
    }

    @Override // com.google.protobuf.kb
    public int d(CharSequence charSequence, byte[] bArr, int i16, int i17) {
        int i18;
        int i19;
        int i26;
        char cCharAt;
        int length = charSequence.length();
        int i27 = i17 + i16;
        int i28 = 0;
        while (i28 < length && (i26 = i28 + i16) < i27 && (cCharAt = charSequence.charAt(i28)) < '\u0080') {
            bArr[i26] = (byte) cCharAt;
            i28++;
        }
        if (i28 == length) {
            return i16 + length;
        }
        int i29 = i16 + i28;
        while (i28 < length) {
            char cCharAt2 = charSequence.charAt(i28);
            if (cCharAt2 >= '\u0080' || i29 >= i27) {
                if (cCharAt2 < '\u0800' && i29 <= i27 - 2) {
                    int i36 = i29 + 1;
                    bArr[i29] = (byte) ((cCharAt2 >>> 6) | TAVPlayer.VIDEO_PLAYER_HEIGHT);
                    i29 = i36 + 1;
                    bArr[i36] = (byte) ((cCharAt2 & '?') | 128);
                } else {
                    if ((cCharAt2 >= '\ud800' && '\udfff' >= cCharAt2) || i29 > i27 - 3) {
                        if (i29 > i27 - 4) {
                            if ('\ud800' <= cCharAt2 && cCharAt2 <= '\udfff' && ((i19 = i28 + 1) == charSequence.length() || !Character.isSurrogatePair(cCharAt2, charSequence.charAt(i19)))) {
                                throw new mb(i28, length);
                            }
                            StringBuilder sb6 = new StringBuilder(37);
                            sb6.append("Failed writing ");
                            sb6.append(cCharAt2);
                            sb6.append(" at index ");
                            sb6.append(i29);
                            throw new ArrayIndexOutOfBoundsException(sb6.toString());
                        }
                        int i37 = i28 + 1;
                        if (i37 != charSequence.length()) {
                            char cCharAt3 = charSequence.charAt(i37);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                int i38 = i29 + 1;
                                bArr[i29] = (byte) ((codePoint >>> 18) | 240);
                                int i39 = i38 + 1;
                                bArr[i38] = (byte) (((codePoint >>> 12) & 63) | 128);
                                int i46 = i39 + 1;
                                bArr[i39] = (byte) (((codePoint >>> 6) & 63) | 128);
                                i29 = i46 + 1;
                                bArr[i46] = (byte) ((codePoint & 63) | 128);
                                i28 = i37;
                            } else {
                                i28 = i37;
                            }
                        }
                        throw new mb(i28 - 1, length);
                    }
                    int i47 = i29 + 1;
                    bArr[i29] = (byte) ((cCharAt2 >>> '\f') | 480);
                    int i48 = i47 + 1;
                    bArr[i47] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                    i18 = i48 + 1;
                    bArr[i48] = (byte) ((cCharAt2 & '?') | 128);
                }
                i28++;
            } else {
                i18 = i29 + 1;
                bArr[i29] = (byte) cCharAt2;
            }
            i29 = i18;
            i28++;
        }
        return i29;
    }

    /* JADX WARN: Code restructure failed: missing block: B:138:0x001c, code lost:
    
        if (r13[r14] > (-65)) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0047, code lost:
    
        if (r13[r14] > (-65)) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x0082, code lost:
    
        if (r13[r14] > (-65)) goto L178;
     */
    @Override // com.google.protobuf.kb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int e(int r12, byte[] r13, int r14, int r15) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.lb.e(int, byte[], int, int):int");
    }
}
