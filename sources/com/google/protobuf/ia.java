package com.google.protobuf;

import com.tencent.wcdb.core.Database;
import java.math.BigInteger;
import java.util.logging.Logger;

/* loaded from: classes14.dex */
public abstract class ia {

    /* renamed from: a, reason: collision with root package name */
    public static final Logger f26817a = Logger.getLogger(ia.class.getName());

    static {
        int i16 = oa.f26985b;
        oa oaVar = na.f26956a;
    }

    public static int a(byte b16) {
        if (48 > b16 || b16 > 57) {
            return ((97 > b16 || b16 > 122) ? b16 - 65 : b16 - 97) + 10;
        }
        return b16 - 48;
    }

    public static long b(String str, boolean z16, boolean z17) throws NumberFormatException {
        int i16;
        int i17 = 0;
        if (str.startsWith("-", 0)) {
            if (!z16) {
                throw new NumberFormatException(str.length() != 0 ? "Number must be positive: ".concat(str) : new String("Number must be positive: "));
            }
            i17 = 1;
        }
        int i18 = i17;
        if (str.startsWith("0x", i17)) {
            i17 += 2;
            i16 = 16;
        } else {
            i16 = str.startsWith("0", i17) ? 8 : 10;
        }
        String strSubstring = str.substring(i17);
        if (strSubstring.length() < 16) {
            long j16 = Long.parseLong(strSubstring, i16);
            if (i18 != 0) {
                j16 = -j16;
            }
            if (z17) {
                return j16;
            }
            if (z16) {
                if (j16 > 2147483647L || j16 < -2147483648L) {
                    throw new NumberFormatException(str.length() != 0 ? "Number out of range for 32-bit signed integer: ".concat(str) : new String("Number out of range for 32-bit signed integer: "));
                }
                return j16;
            }
            if (j16 >= 4294967296L || j16 < 0) {
                throw new NumberFormatException(str.length() != 0 ? "Number out of range for 32-bit unsigned integer: ".concat(str) : new String("Number out of range for 32-bit unsigned integer: "));
            }
            return j16;
        }
        BigInteger bigInteger = new BigInteger(strSubstring, i16);
        if (i18 != 0) {
            bigInteger = bigInteger.negate();
        }
        if (z17) {
            if (z16) {
                if (bigInteger.bitLength() > 63) {
                    throw new NumberFormatException(str.length() != 0 ? "Number out of range for 64-bit signed integer: ".concat(str) : new String("Number out of range for 64-bit signed integer: "));
                }
            } else if (bigInteger.bitLength() > 64) {
                throw new NumberFormatException(str.length() != 0 ? "Number out of range for 64-bit unsigned integer: ".concat(str) : new String("Number out of range for 64-bit unsigned integer: "));
            }
        } else if (z16) {
            if (bigInteger.bitLength() > 31) {
                throw new NumberFormatException(str.length() != 0 ? "Number out of range for 32-bit signed integer: ".concat(str) : new String("Number out of range for 32-bit signed integer: "));
            }
        } else if (bigInteger.bitLength() > 32) {
            throw new NumberFormatException(str.length() != 0 ? "Number out of range for 32-bit unsigned integer: ".concat(str) : new String("Number out of range for 32-bit unsigned integer: "));
        }
        return bigInteger.longValue();
    }

    public static y c(CharSequence charSequence) throws ea {
        int i16;
        int i17;
        byte[] bArr = ((w) y.j(charSequence.toString())).f27242g;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        int i18 = 0;
        int i19 = 0;
        while (i18 < bArr.length) {
            byte b16 = bArr[i18];
            if (b16 == 92) {
                i18++;
                if (i18 >= bArr.length) {
                    throw new ea("Invalid escape sequence: '\\' at end of string.");
                }
                byte b17 = bArr[i18];
                if (48 <= b17 && b17 <= 55) {
                    int iA = a(b17);
                    int i26 = i18 + 1;
                    if (i26 < bArr.length) {
                        byte b18 = bArr[i26];
                        if (48 <= b18 && b18 <= 55) {
                            iA = (iA * 8) + a(b18);
                            i18 = i26;
                        }
                    }
                    int i27 = i18 + 1;
                    if (i27 < bArr.length) {
                        byte b19 = bArr[i27];
                        if (48 <= b19 && b19 <= 55) {
                            iA = (iA * 8) + a(b19);
                            i18 = i27;
                        }
                    }
                    i16 = i19 + 1;
                    bArr2[i19] = (byte) iA;
                } else {
                    if (b17 == 34) {
                        i17 = i19 + 1;
                        bArr2[i19] = 34;
                    } else if (b17 == 39) {
                        i17 = i19 + 1;
                        bArr2[i19] = 39;
                    } else if (b17 == 92) {
                        i17 = i19 + 1;
                        bArr2[i19] = 92;
                    } else if (b17 == 102) {
                        i17 = i19 + 1;
                        bArr2[i19] = 12;
                    } else if (b17 == 110) {
                        i17 = i19 + 1;
                        bArr2[i19] = 10;
                    } else if (b17 == 114) {
                        i17 = i19 + 1;
                        bArr2[i19] = 13;
                    } else if (b17 == 116) {
                        i17 = i19 + 1;
                        bArr2[i19] = 9;
                    } else if (b17 == 118) {
                        i17 = i19 + 1;
                        bArr2[i19] = 11;
                    } else {
                        if (b17 == 120) {
                            i18++;
                            if (i18 < bArr.length) {
                                byte b26 = bArr[i18];
                                if ((48 <= b26 && b26 <= 57) || (97 <= b26 && b26 <= 102) || (65 <= b26 && b26 <= 70)) {
                                    int iA2 = a(b26);
                                    int i28 = i18 + 1;
                                    if (i28 < bArr.length) {
                                        byte b27 = bArr[i28];
                                        if ((48 <= b27 && b27 <= 57) || (97 <= b27 && b27 <= 102) || (65 <= b27 && b27 <= 70)) {
                                            iA2 = (iA2 * 16) + a(b27);
                                            i18 = i28;
                                        }
                                    }
                                    i16 = i19 + 1;
                                    bArr2[i19] = (byte) iA2;
                                }
                            }
                            throw new ea("Invalid escape sequence: '\\x' with no digits");
                        }
                        if (b17 == 97) {
                            i17 = i19 + 1;
                            bArr2[i19] = 7;
                        } else {
                            if (b17 != 98) {
                                StringBuilder sb6 = new StringBuilder(29);
                                sb6.append("Invalid escape sequence: '\\");
                                sb6.append((char) b17);
                                sb6.append('\'');
                                throw new ea(sb6.toString());
                            }
                            i17 = i19 + 1;
                            bArr2[i19] = 8;
                        }
                    }
                    i19 = i17;
                    i18++;
                }
            } else {
                i16 = i19 + 1;
                bArr2[i19] = b16;
            }
            i19 = i16;
            i18++;
        }
        return length == i19 ? new w(bArr2) : y.h(bArr2, 0, i19);
    }

    public static String d(long j16) {
        return j16 >= 0 ? Long.toString(j16) : BigInteger.valueOf(j16 & Database.DictDefaultMatchValue).setBit(63).toString();
    }
}
