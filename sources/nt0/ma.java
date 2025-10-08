package nt0;

/* loaded from: classes.dex */
public abstract class ma {
    public static boolean a(String str, String str2) {
        String str3;
        String str4 = "";
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return true;
        }
        try {
            str3 = "";
            for (char c16 : str.toCharArray()) {
                str3 = str3 + String.format("%02x", Integer.valueOf(c16));
            }
        } catch (Exception unused) {
            str3 = "";
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str3) && str3.length() % 2 == 0) {
            String string = "";
            int i16 = 0;
            while (i16 < str3.length()) {
                try {
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(string);
                    int i17 = i16 + 2;
                    sb6.append((char) Integer.parseInt(str3.substring(i16, i17), 16));
                    string = sb6.toString();
                    i16 = i17;
                } catch (Exception unused2) {
                }
            }
            str4 = string;
        }
        return com.tencent.mm.sdk.platformtools.x8.K0(str4) || !str4.equals(str2);
    }
}
