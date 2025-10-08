package com.tencent.mm.app;

import com.tencent.tav.coremedia.TimeUtil;
import java.util.Arrays;
import java.util.Map;

/* loaded from: classes11.dex */
public class v3 implements ri.x {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:64:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x019f  */
    /* JADX WARN: Type inference failed for: r28v0 */
    /* JADX WARN: Type inference failed for: r28v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r28v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(java.lang.String r54, java.lang.String r55, long r56, boolean r58, java.lang.String r59) {
        /*
            Method dump skipped, instructions count: 920
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.app.v3.a(java.lang.String, java.lang.String, long, boolean, java.lang.String):void");
    }

    public void b(String str, String str2, String str3, Map.Entry entry) {
        String string;
        String str4;
        String str5;
        String[] strArr = (String[]) entry.getValue();
        if (strArr != null) {
            Arrays.sort(strArr);
            StringBuilder sb6 = new StringBuilder();
            sb6.append('[');
            for (String str6 : strArr) {
                sb6.append(str6);
                sb6.append(";");
            }
            sb6.setCharAt(sb6.length() - 1, ']');
            string = sb6.toString();
        } else {
            string = "";
        }
        String str7 = string;
        int iIndexOf = str2.indexOf("at ");
        int iIndexOf2 = str2.indexOf("at ");
        while (true) {
            iIndexOf++;
            if (iIndexOf >= str2.length() || (iIndexOf2 = iIndexOf2 + 1) >= str3.length()) {
                break;
            }
            int iCharAt = str2.charAt(iIndexOf) - str3.charAt(iIndexOf2);
            if (iCharAt != 0) {
                if (iCharAt > 0) {
                    str5 = str2;
                    str4 = str3;
                }
            }
        }
        str4 = str2;
        str5 = str3;
        ql3.f fVar = ql3.f.INSTANCE;
        String str8 = com.tencent.matrix.lifecycle.owners.f0.f34132a;
        fVar.c(28391, str, str4, str5, str7, com.tencent.matrix.lifecycle.owners.f0.f34153v, 110, z.f51272c);
    }

    public void c(String str, String str2, long j16, boolean z16) {
        q3.c(str);
        x xVar = x.INSTANCE;
        String strH = xVar.h();
        String str3 = com.tencent.matrix.lifecycle.owners.f0.f34132a;
        ql3.f.INSTANCE.c(19664, str, strH, 0, Integer.valueOf((com.tencent.matrix.lifecycle.owners.f0.f34152u || xVar.f51246n) ? 1 : 0), z.f51272c, qp4.m1.d(TimeUtil.YYYY2MM2DD_HH1MM1SS, System.currentTimeMillis() / 1000), com.tencent.mm.sdk.platformtools.z.f182620e, str2, Long.valueOf(j16), Integer.valueOf(z16 ? 1 : 0), 1, 0, com.tencent.mm.sdk.platformtools.z.f182622g, "", 0, 0, 0, "", "", "", "", "", 0, 1, "", q3.f());
        q3.d();
    }
}
