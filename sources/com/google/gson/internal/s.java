package com.google.gson.internal;

/* loaded from: classes7.dex */
public abstract class s {

    /* renamed from: a, reason: collision with root package name */
    public static final int f26452a;

    static {
        int i16;
        String property = System.getProperty("java.version");
        try {
            String[] strArrSplit = property.split("[._]");
            i16 = Integer.parseInt(strArrSplit[0]);
            if (i16 == 1 && strArrSplit.length > 1) {
                i16 = Integer.parseInt(strArrSplit[1]);
            }
        } catch (NumberFormatException unused) {
            i16 = -1;
        }
        if (i16 == -1) {
            try {
                StringBuilder sb6 = new StringBuilder();
                for (int i17 = 0; i17 < property.length(); i17++) {
                    char cCharAt = property.charAt(i17);
                    if (!Character.isDigit(cCharAt)) {
                        break;
                    }
                    sb6.append(cCharAt);
                }
                i16 = Integer.parseInt(sb6.toString());
            } catch (NumberFormatException unused2) {
                i16 = -1;
            }
        }
        if (i16 == -1) {
            i16 = 6;
        }
        f26452a = i16;
    }
}
