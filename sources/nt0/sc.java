package nt0;

import java.util.ArrayList;
import java.util.concurrent.Future;

/* loaded from: classes8.dex */
public class sc {

    /* renamed from: c, reason: collision with root package name */
    public static boolean f314460c;

    /* renamed from: d, reason: collision with root package name */
    public static final Future[] f314461d = {null};

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f314462a;

    /* renamed from: b, reason: collision with root package name */
    public final String f314463b;

    /* JADX WARN: Removed duplicated region for block: B:38:0x011e A[Catch: all -> 0x0166, Exception -> 0x016a, TryCatch #9 {Exception -> 0x016a, all -> 0x0166, blocks: (B:4:0x0034, B:10:0x0069, B:21:0x00b7, B:34:0x00f5, B:36:0x010c, B:39:0x013f, B:38:0x011e, B:30:0x00c6, B:29:0x00c3, B:31:0x00c7, B:33:0x00cc), top: B:75:0x0034 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public sc(java.lang.String r19, boolean r20, boolean r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 407
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nt0.sc.<init>(java.lang.String, boolean, boolean):void");
    }

    public static String a(int i16) {
        Future future;
        try {
            Future[] futureArr = f314461d;
            synchronized (futureArr) {
                future = futureArr[0];
            }
            return future != null ? ((sc) future.get()).b(i16) : "";
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.VersionHistory", th6, "[-] Failure in getGlobalLastHistoryVer()", new Object[0]);
            return "";
        }
    }

    public static void c(String str) {
        Future[] futureArr = f314461d;
        synchronized (futureArr) {
            futureArr[0] = ((rd5.t0) rd5.t0.f344539d).r(new rc(str));
        }
    }

    public String b(int i16) {
        StringBuilder sb6 = new StringBuilder((i16 << 3) + (i16 << 1) + 4);
        ArrayList arrayList = this.f314462a;
        for (int size = i16 >= arrayList.size() ? 0 : arrayList.size() - i16; size < arrayList.size(); size++) {
            sb6.append((String) arrayList.get(size));
            sb6.append(';');
        }
        return sb6.toString();
    }

    public sc(String str, boolean z16) {
        Future future;
        this(str, z16, false);
        try {
            Future[] futureArr = f314461d;
            synchronized (futureArr) {
                future = futureArr[0];
            }
            if (future == null) {
                return;
            }
            sc scVar = (sc) future.get();
            if (scVar.f314462a.size() >= this.f314462a.size()) {
                return;
            }
            scVar.f314462a = this.f314462a;
            com.tencent.mm.vfs.w6.c(this.f314463b, scVar.f314463b);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.VersionHistory", th6, "[-] Failure in <init>()", new Object[0]);
        }
    }
}
