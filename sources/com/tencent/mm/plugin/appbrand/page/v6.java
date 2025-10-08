package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes6.dex */
public abstract class v6 {
    public static String a(String str) {
        int i16 = 0;
        String string = "";
        while (true) {
            int iIndexOf = str.indexOf("<script>", i16);
            int iIndexOf2 = str.indexOf("</script>", i16);
            if (iIndexOf == -1 || iIndexOf2 == -1 || iIndexOf2 <= iIndexOf) {
                break;
            }
            StringBuilder sb6 = new StringBuilder();
            sb6.append(string);
            sb6.append(i16 > 0 ? ";" : "");
            sb6.append(str.substring(iIndexOf + 8, iIndexOf2));
            string = sb6.toString();
            i16 = iIndexOf2 + 9;
        }
        return string;
    }
}
