package com.tencent.tmassistantsdk.util;

import java.io.UnsupportedEncodingException;

/* loaded from: classes14.dex */
public class Base64 {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final int CRLF = 4;
    public static final int DEFAULT = 0;
    public static final int NO_CLOSE = 16;
    public static final int NO_PADDING = 1;
    public static final int NO_WRAP = 2;
    public static final int URL_SAFE = 8;

    public static abstract class Coder {

        /* renamed from: op, reason: collision with root package name */
        public int f202163op;
        public byte[] output;

        public abstract int maxOutputSize(int i16);

        public abstract boolean process(byte[] bArr, int i16, int i17, boolean z16);
    }

    public static class Decoder extends Coder {
        private static final int[] DECODE = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
        private static final int[] DECODE_WEBSAFE = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
        private static final int EQUALS = -2;
        private static final int SKIP = -1;
        private final int[] alphabet;
        private int state;
        private int value;

        public Decoder(int i16, byte[] bArr) {
            this.output = bArr;
            this.alphabet = (i16 & 8) == 0 ? DECODE : DECODE_WEBSAFE;
            this.state = 0;
            this.value = 0;
        }

        @Override // com.tencent.tmassistantsdk.util.Base64.Coder
        public int maxOutputSize(int i16) {
            return ((i16 * 3) / 4) + 10;
        }

        @Override // com.tencent.tmassistantsdk.util.Base64.Coder
        public boolean process(byte[] bArr, int i16, int i17, boolean z16) {
            int i18 = this.state;
            if (i18 == 6) {
                return false;
            }
            int i19 = i17 + i16;
            int i26 = this.value;
            byte[] bArr2 = this.output;
            int[] iArr = this.alphabet;
            int i27 = 0;
            int i28 = i26;
            int i29 = i18;
            int i36 = i16;
            while (i36 < i19) {
                if (i29 == 0) {
                    while (true) {
                        int i37 = i36 + 4;
                        if (i37 > i19 || (i28 = (iArr[bArr[i36] & 255] << 18) | (iArr[bArr[i36 + 1] & 255] << 12) | (iArr[bArr[i36 + 2] & 255] << 6) | iArr[bArr[i36 + 3] & 255]) < 0) {
                            break;
                        }
                        bArr2[i27 + 2] = (byte) i28;
                        bArr2[i27 + 1] = (byte) (i28 >> 8);
                        bArr2[i27] = (byte) (i28 >> 16);
                        i27 += 3;
                        i36 = i37;
                    }
                    if (i36 >= i19) {
                        break;
                    }
                }
                int i38 = i36 + 1;
                int i39 = iArr[bArr[i36] & 255];
                if (i29 != 0) {
                    if (i29 == 1) {
                        if (i39 < 0) {
                            if (i39 != -1) {
                                this.state = 6;
                                return false;
                            }
                        }
                        i39 |= i28 << 6;
                    } else if (i29 == 2) {
                        if (i39 < 0) {
                            if (i39 == -2) {
                                bArr2[i27] = (byte) (i28 >> 4);
                                i27++;
                                i29 = 4;
                            } else if (i39 != -1) {
                                this.state = 6;
                                return false;
                            }
                        }
                        i39 |= i28 << 6;
                    } else if (i29 != 3) {
                        if (i29 != 4) {
                            if (i29 == 5 && i39 != -1) {
                                this.state = 6;
                                return false;
                            }
                        } else if (i39 == -2) {
                            i29++;
                        } else if (i39 != -1) {
                            this.state = 6;
                            return false;
                        }
                    } else if (i39 >= 0) {
                        int i46 = i39 | (i28 << 6);
                        bArr2[i27 + 2] = (byte) i46;
                        bArr2[i27 + 1] = (byte) (i46 >> 8);
                        bArr2[i27] = (byte) (i46 >> 16);
                        i27 += 3;
                        i28 = i46;
                        i29 = 0;
                    } else if (i39 == -2) {
                        bArr2[i27 + 1] = (byte) (i28 >> 2);
                        bArr2[i27] = (byte) (i28 >> 10);
                        i27 += 2;
                        i29 = 5;
                    } else if (i39 != -1) {
                        this.state = 6;
                        return false;
                    }
                    i29++;
                    i28 = i39;
                } else if (i39 >= 0) {
                    i29++;
                    i28 = i39;
                } else if (i39 != -1) {
                    this.state = 6;
                    return false;
                }
                i36 = i38;
            }
            if (!z16) {
                this.state = i29;
                this.value = i28;
                this.f202163op = i27;
                return true;
            }
            if (i29 == 1) {
                this.state = 6;
                return false;
            }
            if (i29 == 2) {
                bArr2[i27] = (byte) (i28 >> 4);
                i27++;
            } else if (i29 == 3) {
                int i47 = i27 + 1;
                bArr2[i27] = (byte) (i28 >> 10);
                i27 = i47 + 1;
                bArr2[i47] = (byte) (i28 >> 2);
            } else if (i29 == 4) {
                this.state = 6;
                return false;
            }
            this.state = i29;
            this.f202163op = i27;
            return true;
        }
    }

    public static class Encoder extends Coder {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private static final byte[] ENCODE = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
        private static final byte[] ENCODE_WEBSAFE = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};
        public static final int LINE_GROUPS = 19;
        private final byte[] alphabet;
        private int count;
        public final boolean do_cr;
        public final boolean do_newline;
        public final boolean do_padding;
        private final byte[] tail;
        int tailLen;

        public Encoder(int i16, byte[] bArr) {
            this.output = bArr;
            this.do_padding = (i16 & 1) == 0;
            boolean z16 = (i16 & 2) == 0;
            this.do_newline = z16;
            this.do_cr = (i16 & 4) != 0;
            this.alphabet = (i16 & 8) == 0 ? ENCODE : ENCODE_WEBSAFE;
            this.tail = new byte[2];
            this.tailLen = 0;
            this.count = z16 ? 19 : -1;
        }

        @Override // com.tencent.tmassistantsdk.util.Base64.Coder
        public int maxOutputSize(int i16) {
            return ((i16 * 8) / 5) + 10;
        }

        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        /* JADX WARN: Removed duplicated region for block: B:12:0x0050  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0094  */
        /* JADX WARN: Removed duplicated region for block: B:87:0x00e6 A[SYNTHETIC] */
        @Override // com.tencent.tmassistantsdk.util.Base64.Coder
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean process(byte[] r18, int r19, int r20, boolean r21) {
            /*
                Method dump skipped, instructions count: 478
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.tmassistantsdk.util.Base64.Encoder.process(byte[], int, int, boolean):boolean");
        }
    }

    private Base64() {
    }

    public static byte[] decode(String str, int i16) {
        return decode(str.getBytes(), i16);
    }

    public static byte[] encode(byte[] bArr, int i16) {
        return encode(bArr, 0, bArr.length, i16);
    }

    public static String encodeToString(byte[] bArr, int i16) {
        try {
            return new String(encode(bArr, i16), "US-ASCII");
        } catch (UnsupportedEncodingException e16) {
            throw new AssertionError(e16);
        }
    }

    public static byte[] decode(byte[] bArr, int i16) {
        return decode(bArr, 0, bArr.length, i16);
    }

    public static byte[] encode(byte[] bArr, int i16, int i17, int i18) {
        Encoder encoder = new Encoder(i18, null);
        int i19 = (i17 / 3) * 4;
        if (!encoder.do_padding) {
            int i26 = i17 % 3;
            if (i26 == 1) {
                i19 += 2;
            } else if (i26 == 2) {
                i19 += 3;
            }
        } else if (i17 % 3 > 0) {
            i19 += 4;
        }
        if (encoder.do_newline && i17 > 0) {
            i19 += (((i17 - 1) / 57) + 1) * (encoder.do_cr ? 2 : 1);
        }
        encoder.output = new byte[i19];
        encoder.process(bArr, i16, i17, true);
        return encoder.output;
    }

    public static byte[] decode(byte[] bArr, int i16, int i17, int i18) {
        Decoder decoder = new Decoder(i18, new byte[(i17 * 3) / 4]);
        if (decoder.process(bArr, i16, i17, true)) {
            int i19 = decoder.f202163op;
            byte[] bArr2 = decoder.output;
            if (i19 == bArr2.length) {
                return bArr2;
            }
            byte[] bArr3 = new byte[i19];
            System.arraycopy(bArr2, 0, bArr3, 0, i19);
            return bArr3;
        }
        throw new IllegalArgumentException("bad base-64");
    }
}
