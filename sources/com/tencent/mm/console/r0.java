package com.tencent.mm.console;

import android.content.Intent;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.k5;
import com.tencent.mm.vfs.r5;
import java.util.Iterator;

/* loaded from: classes10.dex */
public class r0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f61756d;

    public r0(s0 s0Var, Intent intent) {
        this.f61756d = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        long j16;
        long j17;
        long j18;
        long j19;
        long j26;
        long j27;
        long j28;
        long j29;
        long j36;
        long j37;
        long j38;
        String str;
        Iterator it;
        com.tencent.mm.vfs.x1 x1Var;
        long j39;
        String stringExtra = this.f61756d.getStringExtra("mode");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "mode = " + stringExtra, null);
        if (stringExtra == null) {
            stringExtra = "";
        }
        com.tencent.mm.vfs.q2 q2VarB = ((r5) com.tencent.mm.vfs.a3.f199467a.a()).b("image2");
        Iterable iterableN = e8.n(q2VarB, "");
        long j46 = 0;
        if (iterableN != null) {
            Iterator it5 = ((j65.b) iterableN).iterator();
            long j47 = 0;
            long j48 = 0;
            long j49 = 0;
            long j56 = 0;
            long j57 = 0;
            long j58 = 0;
            long j59 = 0;
            long j66 = 0;
            long j67 = 0;
            long j68 = 0;
            long j69 = 0;
            while (it5.hasNext()) {
                com.tencent.mm.vfs.x1 x1Var2 = (com.tencent.mm.vfs.x1) it5.next();
                if (x1Var2.f199922f) {
                    str = stringExtra;
                    it = it5;
                } else {
                    StringBuilder sb6 = new StringBuilder();
                    it = it5;
                    sb6.append(py2.a.b());
                    String str2 = x1Var2.f199917a;
                    sb6.append(str2);
                    boolean zG = com.tencent.mm.sdk.platformtools.y1.g(sb6.toString());
                    long j76 = j56;
                    boolean z16 = x1Var2 instanceof k5;
                    boolean zEquals = stringExtra.equals("detail");
                    long j77 = j48;
                    long j78 = x1Var2.f199920d;
                    if (zEquals) {
                        str = stringExtra;
                        x1Var = x1Var2;
                        if (z16) {
                            j39 = j49;
                            String strZ = q2VarB.z(str2, false);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", str2 + ", diskSpace = " + j78 + ", isLink = " + z16 + ", realPath = " + (strZ != null ? strZ.substring(strZ.indexOf(".ref/")) : "null") + ", isWxam = " + zG, null);
                        } else {
                            j39 = j49;
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", str2 + ", diskSpace = " + j78 + ", isLink = " + z16 + ", isWxam = " + zG, null);
                        }
                    } else {
                        str = stringExtra;
                        x1Var = x1Var2;
                        j39 = j49;
                    }
                    if (zG) {
                        j46++;
                        j47 += j78;
                    }
                    if (z16) {
                        j49 = j39 + 1;
                        j57 += j78;
                    } else {
                        j49 = j39;
                    }
                    j59++;
                    j67 += j78;
                    String str3 = x1Var.f199918b;
                    if (str3.startsWith("th_")) {
                        if (str3.endsWith("hd")) {
                            j68++;
                            j69 += j78;
                        } else {
                            j58++;
                            j66 += j78;
                        }
                        j56 = j76;
                        j48 = j77;
                    } else {
                        j56 = j76 + j78;
                        j48 = j77 + 1;
                    }
                }
                it5 = it;
                stringExtra = str;
            }
            long j79 = j48;
            long j86 = j49;
            long j87 = j56;
            j27 = j46;
            j28 = j47;
            j36 = j57;
            j17 = j58;
            j37 = j59;
            j18 = j66;
            j38 = j67;
            j19 = j68;
            j26 = j69;
            j16 = j87;
            j46 = j79;
            j29 = j86;
        } else {
            j16 = 0;
            j17 = 0;
            j18 = 0;
            j19 = 0;
            j26 = 0;
            j27 = 0;
            j28 = 0;
            j29 = 0;
            j36 = 0;
            j37 = 0;
            j38 = 0;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "totalBigImageCount = " + j46 + ", totalBigImageSize = " + j16, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "totalThumbCount = " + j17 + ", totalThumbSize = " + j18, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "totalHdThumbCount = " + j19 + ", totalHdThumbSize = " + j26, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "totalWxamCount = " + j27 + ", totalWxamSize = " + j28, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "totalLinkFileCount = " + j29 + ", totalLinkFileSize = " + j36, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "totalImageCount = " + j37 + ", totalImageSize = " + j38, null);
    }
}
