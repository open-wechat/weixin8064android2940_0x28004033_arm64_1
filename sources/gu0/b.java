package gu0;

import com.tencent.mm.sdk.platformtools.x8;
import nt0.w1;

/* loaded from: classes7.dex */
public abstract class b {
    public static String a(a aVar) {
        if (aVar == null) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder("");
        String str = aVar.f256098e;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        sb6.append(str);
        sb6.append("\n-------------------\n");
        String str2 = aVar.f256097d;
        if (str2 == null) {
            str2 = "";
        }
        sb6.append(str2);
        sb6.append("\n-------------------\n");
        String str3 = aVar.f256096c;
        sb6.append(str3 != null ? str3 : "");
        return sb6.toString();
    }

    public static String b(a aVar) {
        StringBuilder sb6 = new StringBuilder("");
        if (!w1.K(aVar.f256094a)) {
            sb6.append(aVar.f256095b);
            sb6.append(": ");
        }
        sb6.append(x8.K0(aVar.f256098e) ? x8.K0(aVar.f256097d) ? aVar.f256096c : aVar.f256097d : aVar.f256098e);
        return sb6.toString();
    }
}
