package com.tencent.mm.vfs;

import java.util.Comparator;

/* loaded from: classes10.dex */
public class t4 implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public final long f199872d;

    public t4(u4 u4Var) {
        this.f199872d = System.currentTimeMillis() - u4Var.f199889i;
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        x1 x1Var = (x1) obj;
        x1 x1Var2 = (x1) obj2;
        long j16 = x1Var.f199921e;
        long j17 = this.f199872d;
        int i16 = 1;
        if (j16 >= j17 || x1Var2.f199921e >= j17) {
            long j18 = x1Var2.f199921e - j16;
            int i17 = j18 == 0 ? 0 : j18 > 0 ? 1 : -1;
            if (i17 != 0) {
                return i17;
            }
        }
        long j19 = x1Var.f199920d - x1Var2.f199920d;
        if (j19 == 0) {
            i16 = 0;
        } else if (j19 <= 0) {
            i16 = -1;
        }
        return i16;
    }
}
