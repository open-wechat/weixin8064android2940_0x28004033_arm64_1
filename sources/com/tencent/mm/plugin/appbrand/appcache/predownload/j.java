package com.tencent.mm.plugin.appbrand.appcache.predownload;

import android.util.SparseIntArray;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.List;
import wq4.f66;
import wq4.u27;
import wq4.v27;

/* loaded from: classes4.dex */
public final class j {
    public j(kotlin.jvm.internal.i iVar) {
    }

    public static final int b(String str, v27 v27Var) {
        if (!ph5.z.D(na5.a.f309581d, v27Var.f412192o)) {
            str = str + '$' + v27Var.f412191n;
        }
        return str.hashCode();
    }

    public final void a(List cmdList, boolean z16) {
        v27 v27Var;
        v27 v27Var2;
        v27 v27Var3;
        kotlin.jvm.internal.o.g(cmdList, "cmdList");
        if (z16) {
            Iterator it = cmdList.iterator();
            while (it.hasNext()) {
                u27 u27Var = ((f66) it.next()).f398836e;
                if (u27Var != null && (v27Var3 = u27Var.f411258e) != null && v27Var3.f412192o != 6) {
                    u27Var.f411258e = null;
                }
            }
            return;
        }
        SparseIntArray sparseIntArray = new SparseIntArray();
        Iterator it5 = cmdList.iterator();
        while (it5.hasNext()) {
            f66 f66Var = (f66) it5.next();
            u27 u27Var2 = f66Var.f398836e;
            if (u27Var2 != null && (v27Var2 = u27Var2.f411258e) != null) {
                int i16 = v27Var2.f412192o;
                String Appid = f66Var.f398837f;
                kotlin.jvm.internal.o.f(Appid, "Appid");
                u27 u27Var3 = f66Var.f398836e;
                kotlin.jvm.internal.o.d(u27Var3);
                v27 v27Var4 = u27Var3.f411258e;
                kotlin.jvm.internal.o.d(v27Var4);
                int iB = b(Appid, v27Var4);
                sparseIntArray.put(iB, Math.max(i16, sparseIntArray.get(iB, -1)));
            }
        }
        Iterator it6 = cmdList.iterator();
        while (it6.hasNext()) {
            f66 f66Var2 = (f66) it6.next();
            u27 u27Var4 = f66Var2.f398836e;
            if (u27Var4 != null && (v27Var = u27Var4.f411258e) != null) {
                int i17 = v27Var.f412192o;
                boolean z17 = true;
                if (i17 <= 23) {
                    String Appid2 = f66Var2.f398837f;
                    kotlin.jvm.internal.o.f(Appid2, "Appid");
                    u27 u27Var5 = f66Var2.f398836e;
                    kotlin.jvm.internal.o.d(u27Var5);
                    v27 v27Var5 = u27Var5.f411258e;
                    kotlin.jvm.internal.o.d(v27Var5);
                    if (i17 >= sparseIntArray.get(b(Appid2, v27Var5), -1)) {
                        z17 = false;
                    }
                }
                if (z17) {
                    StringBuilder sb6 = new StringBuilder("preprocessGetCodeList remove cmd for appId:");
                    sb6.append(f66Var2.f398837f);
                    sb6.append(", key:");
                    u27 u27Var6 = f66Var2.f398836e;
                    kotlin.jvm.internal.o.d(u27Var6);
                    v27 v27Var6 = u27Var6.f411258e;
                    kotlin.jvm.internal.o.d(v27Var6);
                    sb6.append(v27Var6.f412191n);
                    sb6.append(", type:");
                    sb6.append(i17);
                    m2.j("MicroMsg.AppBrand.CgiPreDownloadCode", sb6.toString(), null);
                    f66Var2.f398836e.f411258e = null;
                }
            }
        }
    }
}
