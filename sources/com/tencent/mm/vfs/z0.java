package com.tencent.mm.vfs;

import java.util.Arrays;

/* loaded from: classes10.dex */
public class z0 extends b1 {
    @Override // com.tencent.mm.vfs.b1
    public boolean a(a1 a1Var) {
        if (a1Var.f199452b == 7) {
            String str = a1Var.f199454d;
            if (str.startsWith("${data}/") && Arrays.binarySearch(c1.f199547t, str.substring(8)) >= 0 && a1Var.f199451a.equals("@DiskSpace-NonAccountData-${data}")) {
                return true;
            }
        }
        return false;
    }
}
