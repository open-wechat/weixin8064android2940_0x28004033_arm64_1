package au;

import av.a2;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import rg0.j1;
import rj.k;
import yt.h3;

/* loaded from: classes4.dex */
public abstract class a {
    public static String a() {
        return ((a2) ((h3) n0.c(h3.class))).ma() ? py2.a.c() : "wcf://bizimg/";
    }

    public static String b(String str) {
        if (x8.K0(str)) {
            return "";
        }
        if (((a2) ((h3) n0.c(h3.class))).ma()) {
            String strC = py2.a.c();
            char[] cArr = z2.f182641a;
            return String.format("%spic_%s", strC, z2.b(str.getBytes()));
        }
        if (!j1.b().m()) {
            return "";
        }
        return String.format("%s%s", "wcf://bizimg/", k.g((j1.b().j() + str).getBytes()));
    }
}
