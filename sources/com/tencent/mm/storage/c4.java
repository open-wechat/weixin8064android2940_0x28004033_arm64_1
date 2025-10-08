package com.tencent.mm.storage;

/* loaded from: classes7.dex */
public class c4 {

    /* renamed from: a, reason: collision with root package name */
    public String f183297a;

    /* renamed from: b, reason: collision with root package name */
    public final long f183298b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f183299c;

    /* renamed from: d, reason: collision with root package name */
    public final String f183300d;

    /* renamed from: e, reason: collision with root package name */
    public String f183301e;

    public c4(String str) {
        String strSubstring;
        this.f183300d = "-1";
        this.f183301e = "";
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.emoji.EmojiContent", "EmojiContent parse failed. content is null.", null);
            return;
        }
        try {
            if (str.endsWith("\n")) {
                strSubstring = str.substring(0, str.length() - 1);
            } else {
                this.f183301e = str.replace(":", "*#*");
                strSubstring = str;
            }
            String[] strArrSplit = strSubstring.split(":", 6);
            if (strArrSplit.length > 0) {
                this.f183297a = strArrSplit[0];
            }
            if (strArrSplit.length > 1) {
                this.f183298b = com.tencent.mm.sdk.platformtools.x8.U(strArrSplit[1], 0L);
            }
            if (strArrSplit.length > 2) {
                this.f183299c = strArrSplit[2].equals("1");
            }
            if (strArrSplit.length > 3) {
                this.f183300d = strArrSplit[3];
            }
            if (strArrSplit.length > 4) {
                this.f183301e = strArrSplit[4].replace("*#*", ":");
            }
        } catch (Exception e16) {
            this.f183298b = 0L;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.emoji.EmojiContent", "EmojiContent parse failed. Content:%s Excpetion:%s", str, com.tencent.mm.sdk.platformtools.c4.c(e16));
        }
    }

    public static c4 a(String str) {
        return new c4(str);
    }

    public static String c(String str) {
        String strReplace = str.replace("*#*", ":");
        int iIndexOf = strReplace.indexOf("<msg");
        if (!vs4.c.f385908d) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiContent", "getOriginContent: %s", Integer.valueOf(iIndexOf));
        }
        if (iIndexOf < 0) {
            return null;
        }
        String[] strArrSplit = strReplace.substring(0, iIndexOf).split(":");
        int iLastIndexOf = strReplace.substring(0, iIndexOf).lastIndexOf(":");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiContent", "getOriginContent: %s", Integer.valueOf(strArrSplit.length));
        if (strArrSplit.length < 5) {
            return strReplace;
        }
        return strArrSplit[4] + strReplace.substring(iLastIndexOf);
    }

    public static String e(String str, long j16, boolean z16, String str2, boolean z17, String str3) {
        return str + ":" + j16 + ":" + (z16 ? 1 : 0) + ":" + str2 + ":" + str3.replace(":", "*#*") + ":0\n";
    }

    public String b() {
        return this.f183297a;
    }

    public String d() {
        return this.f183297a + ":" + this.f183298b + ":" + (this.f183299c ? 1 : 0) + ":" + this.f183300d + ":" + this.f183301e + ":\n";
    }
}
