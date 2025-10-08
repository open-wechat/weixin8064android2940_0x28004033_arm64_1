package vz2;

import android.os.Looper;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import rd5.t0;

/* loaded from: classes6.dex */
public enum i {
    INSTANCE;


    /* renamed from: d */
    public final byte[] f387509d = new byte[0];

    /* renamed from: e */
    public final Map f387510e = new ConcurrentHashMap();

    i() {
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(java.lang.String r7, boolean r8, int r9, vz2.h r10) {
        /*
            r6 = this;
            long r0 = java.lang.System.currentTimeMillis()
            int r0 = (int) r0
            java.lang.Class<q20.i> r1 = q20.i.class
            bv4.m r1 = bv4.n0.c(r1)
            q20.i r1 = (q20.i) r1
            p20.u r1 = (p20.u) r1
            r1.getClass()
            r1 = 0
            com.tencent.mm.modelbase.o r2 = com.tencent.mm.modelsimple.i0.b(r7, r1)
            com.tencent.mm.modelbase.m r3 = r2.f66620a
            com.tencent.mm.protobuf.f r3 = r3.f66594a
            wq4.rz2 r3 = (wq4.rz2) r3
            r4 = 2
            r3.f409403d = r4
            wq4.oh5 r4 = new wq4.oh5
            r4.<init>()
            r4.f406577d = r7
            r7 = 1
            r4.f406578e = r7
            r3.f409408i = r4
            r3.f409411o = r9
            java.lang.String r9 = ""
            r3.f409412p = r9
            r3.f409415s = r1
            r3.f409417u = r1
            android.content.Context r4 = com.tencent.mm.sdk.platformtools.a3.f181960a
            java.lang.String r5 = "connectivity"
            java.lang.Object r4 = r4.getSystemService(r5)
            android.net.ConnectivityManager r4 = (android.net.ConnectivityManager) r4
            if (r4 != 0) goto L43
            goto L62
        L43:
            android.net.NetworkInfo r4 = r4.getActiveNetworkInfo()
            if (r4 != 0) goto L4a
            goto L62
        L4a:
            int r5 = r4.getType()
            if (r5 != r7) goto L53
            java.lang.String r4 = "WIFI"
            goto L64
        L53:
            java.lang.String r5 = r4.getExtraInfo()
            if (r5 == 0) goto L62
            java.lang.String r4 = r4.getExtraInfo()
            java.lang.String r4 = r4.toLowerCase()
            goto L64
        L62:
            java.lang.String r4 = "no"
        L64:
            r3.f409418v = r4
            r3.f409421y = r0
            r3.f409422z = r9
            r3.A = r1
            wq4.oh5 r0 = new wq4.oh5
            r0.<init>()
            r0.f406577d = r9
            r0.f406578e = r7
            r3.f409405f = r0
            wq4.nh5 r7 = new wq4.nh5
            r7.<init>()
            byte[] r9 = r6.f387509d
            r7.d(r9)
            r3.B = r7
            com.tencent.mm.modelbase.m r7 = r2.f66620a
            com.tencent.mm.protobuf.f r7 = r7.f66594a
            wq4.rz2 r7 = (wq4.rz2) r7
            java.lang.Class<com.tencent.mm.ipcinvoker.wx_extension.x> r9 = com.tencent.mm.ipcinvoker.wx_extension.x.class
            bv4.m r9 = bv4.n0.c(r9)
            com.tencent.mm.ipcinvoker.wx_extension.x r9 = (com.tencent.mm.ipcinvoker.wx_extension.x) r9
            vz2.a r0 = new vz2.a
            r0.<init>(r6, r10, r7, r8)
            z30.i r9 = (z30.i) r9
            r9.aa(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vz2.i.a(java.lang.String, boolean, int, vz2.h):void");
    }

    public void b(String str, int i16) {
        c(new e(this, str, i16));
        if (x8.K0(str)) {
            return;
        }
        a(str, true, i16, new d(this, str, System.currentTimeMillis(), i16));
    }

    public void c(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            runnable.run();
        } else {
            ((t0) t0.f344539d).B(runnable);
        }
    }
}
