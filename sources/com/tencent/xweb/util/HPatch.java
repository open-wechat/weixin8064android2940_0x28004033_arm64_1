package com.tencent.xweb.util;

import com.tencent.cso.CsoLoader;
import com.tencent.xweb.b0;
import com.tencent.xweb.n1;
import eo.d0;
import gg5.f0;
import gg5.t0;
import gg5.v;
import gg5.w3;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class HPatch extends f0 {
    static {
        if (b0.f204203a != null) {
            d0.n("xweb_hpatchz");
            w3.f("LibraryLoader", "loadLibrary, use custom library loader, lib:xweb_hpatchz");
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add("xweb_hpatchz");
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "com/tencent/xweb/LibraryLoader", "loadLibrary", "(Ljava/lang/String;)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        CsoLoader.e((String) arrayList.get(0));
        a.f(obj, "com/tencent/xweb/LibraryLoader", "loadLibrary", "(Ljava/lang/String;)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        w3.f("LibraryLoader", "loadLibrary, use system library loader, lib:xweb_hpatchz");
    }

    @Override // gg5.f0
    public int a(String str, String str2, String str3) {
        boolean z16;
        w3.f("HPatch", "doHPatch oldFile:" + str + ",patchFile:" + str2 + ",newFile:" + str3);
        long jCurrentTimeMillis = System.currentTimeMillis();
        n1 n1Var = t0.f247072c;
        if (n1Var != null) {
            n1Var.b(577L, 14L, 1L);
        }
        if (str.equals(str3)) {
            str3 = str.concat(".temp");
            z16 = true;
        } else {
            z16 = false;
        }
        int iPatch = new HPatch().patch(str, str2, str3, 262144L);
        if (iPatch != 0) {
            w3.f("HPatch", "doHPatch failed");
            n1 n1Var2 = t0.f247072c;
            if (n1Var2 != null) {
                n1Var2.b(577L, 15L, 1L);
            }
        } else {
            w3.f("HPatch", "doHPatch successful");
            if (z16) {
                if (!v.d(str3, str)) {
                    w3.c("HPatch", "doHPatch same path, copy failed");
                    return -1;
                }
                v.i(str3);
            }
            t0.f(System.currentTimeMillis() - jCurrentTimeMillis);
        }
        return iPatch;
    }

    public native int patch(String str, String str2, String str3, long j16);
}
