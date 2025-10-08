package com.tencent.qqmusic.mediaplayer.audioplaylist.charsetdetector;

/* loaded from: classes15.dex */
abstract class CharsetRecog_2022 extends CharsetRecognizer {

    public static class CharsetRecog_2022CN extends CharsetRecog_2022 {
        private byte[][] escapeSequences = {new byte[]{27, 36, 41, 65}, new byte[]{27, 36, 41, 71}, new byte[]{27, 36, 42, 72}, new byte[]{27, 36, 41, 69}, new byte[]{27, 36, 43, 73}, new byte[]{27, 36, 43, 74}, new byte[]{27, 36, 43, 75}, new byte[]{27, 36, 43, 76}, new byte[]{27, 36, 43, 77}, new byte[]{27, 78}, new byte[]{27, 79}};

        @Override // com.tencent.qqmusic.mediaplayer.audioplaylist.charsetdetector.CharsetRecognizer
        public String getName() {
            return "ISO-2022-CN";
        }

        @Override // com.tencent.qqmusic.mediaplayer.audioplaylist.charsetdetector.CharsetRecognizer
        public CharsetMatch match(CharsetDetector charsetDetector) {
            int iMatch = match(charsetDetector.fInputBytes, charsetDetector.fInputLen, this.escapeSequences);
            if (iMatch == 0) {
                return null;
            }
            return new CharsetMatch(charsetDetector, this, iMatch);
        }
    }

    public static class CharsetRecog_2022JP extends CharsetRecog_2022 {
        private byte[][] escapeSequences = {new byte[]{27, 36, 40, 67}, new byte[]{27, 36, 40, 68}, new byte[]{27, 36, 64}, new byte[]{27, 36, 65}, new byte[]{27, 36, 66}, new byte[]{27, 38, 64}, new byte[]{27, 40, 66}, new byte[]{27, 40, 72}, new byte[]{27, 40, 73}, new byte[]{27, 40, 74}, new byte[]{27, 46, 65}, new byte[]{27, 46, 70}};

        @Override // com.tencent.qqmusic.mediaplayer.audioplaylist.charsetdetector.CharsetRecognizer
        public String getName() {
            return "ISO-2022-JP";
        }

        @Override // com.tencent.qqmusic.mediaplayer.audioplaylist.charsetdetector.CharsetRecognizer
        public CharsetMatch match(CharsetDetector charsetDetector) {
            int iMatch = match(charsetDetector.fInputBytes, charsetDetector.fInputLen, this.escapeSequences);
            if (iMatch == 0) {
                return null;
            }
            return new CharsetMatch(charsetDetector, this, iMatch);
        }
    }

    public static class CharsetRecog_2022KR extends CharsetRecog_2022 {
        private byte[][] escapeSequences = {new byte[]{27, 36, 41, 67}};

        @Override // com.tencent.qqmusic.mediaplayer.audioplaylist.charsetdetector.CharsetRecognizer
        public String getName() {
            return "ISO-2022-KR";
        }

        @Override // com.tencent.qqmusic.mediaplayer.audioplaylist.charsetdetector.CharsetRecognizer
        public CharsetMatch match(CharsetDetector charsetDetector) {
            int iMatch = match(charsetDetector.fInputBytes, charsetDetector.fInputLen, this.escapeSequences);
            if (iMatch == 0) {
                return null;
            }
            return new CharsetMatch(charsetDetector, this, iMatch);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int match(byte[] r12, int r13, byte[][] r14) {
        /*
            r11 = this;
            r0 = 0
            r1 = r0
            r2 = r1
            r3 = r2
            r4 = r3
        L5:
            if (r1 >= r13) goto L42
            r5 = r12[r1]
            r6 = 27
            r7 = 1
            if (r5 != r6) goto L34
            r5 = r0
        Lf:
            int r6 = r14.length
            if (r5 >= r6) goto L32
            r6 = r14[r5]
            int r8 = r13 - r1
            int r9 = r6.length
            if (r8 >= r9) goto L1a
            goto L26
        L1a:
            r8 = r7
        L1b:
            int r9 = r6.length
            if (r8 >= r9) goto L2c
            r9 = r6[r8]
            int r10 = r1 + r8
            r10 = r12[r10]
            if (r9 == r10) goto L29
        L26:
            int r5 = r5 + 1
            goto Lf
        L29:
            int r8 = r8 + 1
            goto L1b
        L2c:
            int r2 = r2 + 1
            int r5 = r6.length
            int r5 = r5 - r7
            int r1 = r1 + r5
            goto L40
        L32:
            int r3 = r3 + 1
        L34:
            r5 = r12[r1]
            r6 = 14
            if (r5 == r6) goto L3e
            r6 = 15
            if (r5 != r6) goto L40
        L3e:
            int r4 = r4 + 1
        L40:
            int r1 = r1 + r7
            goto L5
        L42:
            if (r2 != 0) goto L45
            return r0
        L45:
            int r12 = r2 * 100
            int r13 = r3 * 100
            int r12 = r12 - r13
            int r3 = r3 + r2
            int r12 = r12 / r3
            int r2 = r2 + r4
            r13 = 5
            if (r2 >= r13) goto L54
            int r13 = r13 - r2
            int r13 = r13 * 10
            int r12 = r12 - r13
        L54:
            if (r12 >= 0) goto L57
            goto L58
        L57:
            r0 = r12
        L58:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.qqmusic.mediaplayer.audioplaylist.charsetdetector.CharsetRecog_2022.match(byte[], int, byte[][]):int");
    }
}
