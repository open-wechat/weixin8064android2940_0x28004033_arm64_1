package com.tencent.qqmusic.mediaplayer.audioplaylist.charsetdetector;

/* loaded from: classes15.dex */
abstract class CharsetRecog_Unicode extends CharsetRecognizer {

    public static class CharsetRecog_UTF_16_BE extends CharsetRecog_Unicode {
        @Override // com.tencent.qqmusic.mediaplayer.audioplaylist.charsetdetector.CharsetRecog_Unicode, com.tencent.qqmusic.mediaplayer.audioplaylist.charsetdetector.CharsetRecognizer
        public String getName() {
            return "UTF-16BE";
        }

        @Override // com.tencent.qqmusic.mediaplayer.audioplaylist.charsetdetector.CharsetRecog_Unicode, com.tencent.qqmusic.mediaplayer.audioplaylist.charsetdetector.CharsetRecognizer
        public CharsetMatch match(CharsetDetector charsetDetector) {
            byte[] bArr = charsetDetector.fRawInput;
            int iMin = Math.min(bArr.length, 30);
            int iAdjustConfidence = 10;
            int i16 = 0;
            while (true) {
                if (i16 >= iMin - 1) {
                    break;
                }
                int iCodeUnit16FromBytes = CharsetRecog_Unicode.codeUnit16FromBytes(bArr[i16], bArr[i16 + 1]);
                if (i16 == 0 && iCodeUnit16FromBytes == 65279) {
                    iAdjustConfidence = 100;
                    break;
                }
                iAdjustConfidence = CharsetRecog_Unicode.adjustConfidence(iCodeUnit16FromBytes, iAdjustConfidence);
                if (iAdjustConfidence == 0 || iAdjustConfidence == 100) {
                    break;
                }
                i16 += 2;
            }
            int i17 = (iMin >= 4 || iAdjustConfidence >= 100) ? iAdjustConfidence : 0;
            if (i17 > 0) {
                return new CharsetMatch(charsetDetector, this, i17);
            }
            return null;
        }
    }

    public static class CharsetRecog_UTF_16_LE extends CharsetRecog_Unicode {
        @Override // com.tencent.qqmusic.mediaplayer.audioplaylist.charsetdetector.CharsetRecog_Unicode, com.tencent.qqmusic.mediaplayer.audioplaylist.charsetdetector.CharsetRecognizer
        public String getName() {
            return "UTF-16LE";
        }

        @Override // com.tencent.qqmusic.mediaplayer.audioplaylist.charsetdetector.CharsetRecog_Unicode, com.tencent.qqmusic.mediaplayer.audioplaylist.charsetdetector.CharsetRecognizer
        public CharsetMatch match(CharsetDetector charsetDetector) {
            byte[] bArr = charsetDetector.fRawInput;
            int iMin = Math.min(bArr.length, 30);
            int iAdjustConfidence = 10;
            int i16 = 0;
            while (true) {
                if (i16 >= iMin - 1) {
                    break;
                }
                int iCodeUnit16FromBytes = CharsetRecog_Unicode.codeUnit16FromBytes(bArr[i16 + 1], bArr[i16]);
                if (i16 == 0 && iCodeUnit16FromBytes == 65279) {
                    iAdjustConfidence = 100;
                    break;
                }
                iAdjustConfidence = CharsetRecog_Unicode.adjustConfidence(iCodeUnit16FromBytes, iAdjustConfidence);
                if (iAdjustConfidence == 0 || iAdjustConfidence == 100) {
                    break;
                }
                i16 += 2;
            }
            int i17 = (iMin >= 4 || iAdjustConfidence >= 100) ? iAdjustConfidence : 0;
            if (i17 > 0) {
                return new CharsetMatch(charsetDetector, this, i17);
            }
            return null;
        }
    }

    public static abstract class CharsetRecog_UTF_32 extends CharsetRecog_Unicode {
        public abstract int getChar(byte[] bArr, int i16);

        @Override // com.tencent.qqmusic.mediaplayer.audioplaylist.charsetdetector.CharsetRecog_Unicode, com.tencent.qqmusic.mediaplayer.audioplaylist.charsetdetector.CharsetRecognizer
        public abstract String getName();

        /* JADX WARN: Removed duplicated region for block: B:26:0x0042  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x004c  */
        @Override // com.tencent.qqmusic.mediaplayer.audioplaylist.charsetdetector.CharsetRecog_Unicode, com.tencent.qqmusic.mediaplayer.audioplaylist.charsetdetector.CharsetRecognizer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public com.tencent.qqmusic.mediaplayer.audioplaylist.charsetdetector.CharsetMatch match(com.tencent.qqmusic.mediaplayer.audioplaylist.charsetdetector.CharsetDetector r11) {
            /*
                r10 = this;
                byte[] r0 = r11.fRawInput
                int r1 = r11.fRawLength
                int r1 = r1 / 4
                int r1 = r1 * 4
                r2 = 0
                if (r1 != 0) goto Lc
                return r2
            Lc:
                r3 = 0
                int r4 = r10.getChar(r0, r3)
                r5 = 65279(0xfeff, float:9.1475E-41)
                if (r4 != r5) goto L18
                r4 = 1
                goto L19
            L18:
                r4 = r3
            L19:
                r5 = r3
                r6 = r5
                r7 = r6
            L1c:
                if (r5 >= r1) goto L3c
                int r8 = r10.getChar(r0, r5)
                if (r8 < 0) goto L37
                r9 = 1114111(0x10ffff, float:1.561202E-39)
                if (r8 >= r9) goto L37
                r9 = 55296(0xd800, float:7.7486E-41)
                if (r8 < r9) goto L34
                r9 = 57343(0xdfff, float:8.0355E-41)
                if (r8 > r9) goto L34
                goto L37
            L34:
                int r7 = r7 + 1
                goto L39
            L37:
                int r6 = r6 + 1
            L39:
                int r5 = r5 + 4
                goto L1c
            L3c:
                r0 = 100
                if (r4 == 0) goto L44
                if (r6 != 0) goto L44
            L42:
                r3 = r0
                goto L5f
            L44:
                r1 = 80
                if (r4 == 0) goto L4e
                int r4 = r6 * 10
                if (r7 <= r4) goto L4e
            L4c:
                r3 = r1
                goto L5f
            L4e:
                r4 = 3
                if (r7 <= r4) goto L54
                if (r6 != 0) goto L54
                goto L42
            L54:
                if (r7 <= 0) goto L59
                if (r6 != 0) goto L59
                goto L4c
            L59:
                int r6 = r6 * 10
                if (r7 <= r6) goto L5f
                r3 = 25
            L5f:
                if (r3 != 0) goto L62
                goto L67
            L62:
                com.tencent.qqmusic.mediaplayer.audioplaylist.charsetdetector.CharsetMatch r2 = new com.tencent.qqmusic.mediaplayer.audioplaylist.charsetdetector.CharsetMatch
                r2.<init>(r11, r10, r3)
            L67:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.qqmusic.mediaplayer.audioplaylist.charsetdetector.CharsetRecog_Unicode.CharsetRecog_UTF_32.match(com.tencent.qqmusic.mediaplayer.audioplaylist.charsetdetector.CharsetDetector):com.tencent.qqmusic.mediaplayer.audioplaylist.charsetdetector.CharsetMatch");
        }
    }

    public static class CharsetRecog_UTF_32_BE extends CharsetRecog_UTF_32 {
        @Override // com.tencent.qqmusic.mediaplayer.audioplaylist.charsetdetector.CharsetRecog_Unicode.CharsetRecog_UTF_32
        public int getChar(byte[] bArr, int i16) {
            return (bArr[i16 + 3] & 255) | ((bArr[i16 + 0] & 255) << 24) | ((bArr[i16 + 1] & 255) << 16) | ((bArr[i16 + 2] & 255) << 8);
        }

        @Override // com.tencent.qqmusic.mediaplayer.audioplaylist.charsetdetector.CharsetRecog_Unicode.CharsetRecog_UTF_32, com.tencent.qqmusic.mediaplayer.audioplaylist.charsetdetector.CharsetRecog_Unicode, com.tencent.qqmusic.mediaplayer.audioplaylist.charsetdetector.CharsetRecognizer
        public String getName() {
            return "UTF-32BE";
        }
    }

    public static class CharsetRecog_UTF_32_LE extends CharsetRecog_UTF_32 {
        @Override // com.tencent.qqmusic.mediaplayer.audioplaylist.charsetdetector.CharsetRecog_Unicode.CharsetRecog_UTF_32
        public int getChar(byte[] bArr, int i16) {
            return (bArr[i16 + 0] & 255) | ((bArr[i16 + 3] & 255) << 24) | ((bArr[i16 + 2] & 255) << 16) | ((bArr[i16 + 1] & 255) << 8);
        }

        @Override // com.tencent.qqmusic.mediaplayer.audioplaylist.charsetdetector.CharsetRecog_Unicode.CharsetRecog_UTF_32, com.tencent.qqmusic.mediaplayer.audioplaylist.charsetdetector.CharsetRecog_Unicode, com.tencent.qqmusic.mediaplayer.audioplaylist.charsetdetector.CharsetRecognizer
        public String getName() {
            return "UTF-32LE";
        }
    }

    public static int adjustConfidence(int i16, int i17) {
        if (i16 == 0) {
            i17 -= 10;
        } else if ((i16 >= 32 && i16 <= 255) || i16 == 10) {
            i17 += 10;
        }
        if (i17 < 0) {
            return 0;
        }
        if (i17 > 100) {
            return 100;
        }
        return i17;
    }

    public static int codeUnit16FromBytes(byte b16, byte b17) {
        return ((b16 & 255) << 8) | (b17 & 255);
    }

    @Override // com.tencent.qqmusic.mediaplayer.audioplaylist.charsetdetector.CharsetRecognizer
    public abstract String getName();

    @Override // com.tencent.qqmusic.mediaplayer.audioplaylist.charsetdetector.CharsetRecognizer
    public abstract CharsetMatch match(CharsetDetector charsetDetector);
}
