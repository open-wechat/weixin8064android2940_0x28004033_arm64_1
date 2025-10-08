package com.tencent.mm.app;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public abstract class z2 {

    /* renamed from: a */
    public static final com.tencent.mm.network.s[] f51276a = {null};

    /* renamed from: b */
    public static final byte[] f51277b = new byte[0];

    /* renamed from: c */
    public static final Map f51278c = new HashMap();

    /* renamed from: d */
    public static final com.tencent.mm.network.y f51279d = new w2();

    public static boolean a(int i16) {
        com.tencent.mm.network.s sVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IpxxUploadHelper", "Cancel upload log[%s]", Integer.valueOf(i16));
        com.tencent.mm.network.s[] sVarArr = f51276a;
        synchronized (sVarArr) {
            sVar = sVarArr[0];
        }
        if (sVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.IpxxUploadHelper", "Dispatcher is null.", null);
            return false;
        }
        synchronized (f51277b) {
            try {
                y2 y2Var = (y2) ((HashMap) f51278c).remove(Integer.valueOf(i16));
                sVar.F0(i16);
                if (y2Var != null) {
                    String str = y2Var.f51257a;
                    x2 x2Var = y2Var.f51258b;
                    if (x2Var != null) {
                        ((rd5.t0) rd5.t0.f344539d).B(new v2(x2Var, i16, str));
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IpxxUploadHelper", "Cancel upload log path = %s", y2Var.f51257a);
                }
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.IpxxUploadHelper", th6, "Error happened.", new Object[0]);
                return false;
            }
        }
        return true;
    }

    public static void b(x2 x2Var, String str) {
        if (x2Var == null) {
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).B(new u2(x2Var, str));
    }

    public static void c(String str, int i16, int i17, String str2, String str3, x2 x2Var) {
        com.tencent.mm.network.s sVar;
        com.tencent.mm.network.s[] sVarArr = f51276a;
        synchronized (sVarArr) {
            sVar = sVarArr[0];
        }
        if (sVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.IpxxUploadHelper", "Please call init first.", null);
            b(x2Var, str);
            return;
        }
        synchronized (f51277b) {
            long j16 = i17;
            int iO0 = -1;
            try {
                boolean z16 = x8.f182599a;
                if (str3 == null) {
                    str3 = "";
                }
                String str4 = str3;
                if (str2 == null) {
                    str2 = "";
                }
                iO0 = sVar.O0(str, i16, j16, str4, str2);
                if (iO0 >= 0) {
                    ((HashMap) f51278c).put(Integer.valueOf(iO0), new y2(iO0, str, x2Var));
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.IpxxUploadHelper", "Fail to call uploadFile.", null);
                    b(x2Var, str);
                }
            } finally {
            }
        }
    }

    public static int d(int[] iArr, boolean z16, long j16, int i16, int i17, String str, String str2, String str3, x2 x2Var) {
        com.tencent.mm.network.s sVar;
        com.tencent.mm.network.s[] sVarArr = f51276a;
        synchronized (sVarArr) {
            sVar = sVarArr[0];
        }
        int iY = -1;
        if (sVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.IpxxUploadHelper", "Please call init first.", null);
            b(x2Var, null);
            return -1;
        }
        synchronized (f51277b) {
            try {
                boolean z17 = x8.f182599a;
                iY = sVar.y(iArr, z16, j16, i16, i17, str3 == null ? "" : str3, str, str2);
                if (iY >= 0) {
                    ((HashMap) f51278c).put(Integer.valueOf(iY), new y2(iY, null, x2Var));
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.IpxxUploadHelper", "Fail to call uploadLog.", null);
                    b(x2Var, null);
                }
            } finally {
                return iY;
            }
        }
        return iY;
    }
}
