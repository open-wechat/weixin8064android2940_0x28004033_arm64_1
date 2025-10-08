package uk;

import java.security.MessageDigest;

/* loaded from: classes6.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final char[] f373544a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: b, reason: collision with root package name */
    public static final ThreadLocal f373545b = new c();

    public static String a(String str) {
        byte[] bArrDigest = ((MessageDigest) f373545b.get()).digest(str.getBytes());
        int length = bArrDigest.length;
        StringBuffer stringBuffer = new StringBuffer(length * 2);
        int i16 = length + 0;
        for (int i17 = 0; i17 < i16; i17++) {
            byte b16 = bArrDigest[i17];
            char[] cArr = f373544a;
            char c16 = cArr[(b16 & 240) >> 4];
            char c17 = cArr[b16 & 15];
            stringBuffer.append(c16);
            stringBuffer.append(c17);
        }
        return stringBuffer.toString();
    }
}
