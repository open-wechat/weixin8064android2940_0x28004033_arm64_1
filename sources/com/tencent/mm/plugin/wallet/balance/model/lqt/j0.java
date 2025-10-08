package com.tencent.mm.plugin.wallet.balance.model.lqt;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;

/* loaded from: classes10.dex */
public class j0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ byte[] f167634d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f167635e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l0 f167636f;

    public j0(l0 l0Var, byte[] bArr, boolean z16) {
        this.f167636f = l0Var;
        this.f167634d = bArr;
        this.f167635e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        byte[] bArr = this.f167634d;
        if (bArr != null) {
            l0 l0Var = this.f167636f;
            l0Var.f167652g.lock();
            boolean z16 = this.f167635e;
            if (z16) {
                String str = l0.f167644r;
                if (w6.k(str)) {
                    w6.g(str, true);
                }
                w6.v(str);
                l0Var.f167650e = null;
            } else {
                String str2 = l0.f167645s;
                if (w6.k(str2)) {
                    w6.g(str2, true);
                }
                w6.v(str2);
                l0Var.f167651f = null;
            }
            l0Var.f167652g.unlock();
            try {
                String str3 = System.currentTimeMillis() + "";
                Object[] objArr = new Object[3];
                objArr[0] = z16 ? l0.f167644r : l0.f167645s;
                objArr[1] = str3;
                objArr[2] = Boolean.valueOf(z16);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtBindQueryInfoCache", "saveCacheToDisk, dir: %s, name: %s, save: %s", objArr);
                boolean z17 = x8.f182599a;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                StringBuilder sb6 = new StringBuilder();
                sb6.append(z16 ? l0.f167644r : l0.f167645s);
                sb6.append(str3);
                w6.S(sb6.toString(), bArr);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtBindQueryInfoCache", "finish saveCacheToDisk, used %sms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LqtBindQueryInfoCache", e16, "saveCacheToDisk error: %s", e16.getMessage());
            }
        }
    }
}
