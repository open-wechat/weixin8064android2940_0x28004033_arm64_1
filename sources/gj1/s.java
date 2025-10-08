package gj1;

import android.content.Context;
import bv4.w;
import rg0.j1;

@cv4.b
/* loaded from: classes6.dex */
public class s extends w implements hj1.m {

    /* renamed from: d */
    public ij1.a f247311d;

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        ij1.a aVar = this.f247311d;
        if (aVar != null) {
            aVar.f270500a = new jj1.a(j1.u().f345459f);
        }
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x0044 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // bv4.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.content.Context r5) {
        /*
            r4 = this;
            ij1.a r5 = ij1.a.f270499b
            if (r5 != 0) goto Lb
            ij1.a r5 = new ij1.a
            r5.<init>()
            ij1.a.f270499b = r5
        Lb:
            ij1.a r5 = ij1.a.f270499b
            r4.f247311d = r5
            android.content.Context r5 = com.tencent.mm.sdk.platformtools.a3.f181960a
            com.tencent.mm.app.h5 r5 = com.tencent.mm.app.h5.a(r5)
            com.tencent.mm.app.h5 r0 = com.tencent.mm.app.h5.f50836h
            if (r5 != r0) goto L7d
            boolean[] r5 = jy2.f.f284691b
            monitor-enter(r5)
            monitor-enter(r5)     // Catch: java.lang.Throwable -> L7a
            r0 = 0
            boolean r1 = r5[r0]     // Catch: java.lang.Throwable -> L77
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L77
            r2 = 0
            if (r1 == 0) goto L2d
            java.lang.String r1 = "MicroMsg.TinkerPatchStatusProbe"
            java.lang.String r3 = "[!] Already installed."
            com.tencent.mm.sdk.platformtools.m2.s(r1, r3, r2)     // Catch: java.lang.Throwable -> L7a
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L7a
            goto L3c
        L2d:
            com.tencent.tinker.entry.ApplicationLike r1 = com.tencent.mm.app.z.f51270a     // Catch: java.lang.Throwable -> L7a
            jy2.f.f284692c = r1     // Catch: java.lang.Throwable -> L7a
            r1 = 1
            r5[r0] = r1     // Catch: java.lang.Throwable -> L7a
            java.lang.String r1 = "MicroMsg.TinkerPatchStatusProbe"
            java.lang.String r3 = "[+] install done."
            com.tencent.mm.sdk.platformtools.m2.j(r1, r3, r2)     // Catch: java.lang.Throwable -> L7a
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L7a
        L3c:
            java.lang.String r1 = "MicroMsg.Boots.PluginBoots"
            java.lang.String r3 = "[+] Trying to trigger tinker patch status report."
            com.tencent.mm.sdk.platformtools.m2.j(r1, r3, r2)
            monitor-enter(r5)
            monitor-enter(r5)     // Catch: java.lang.Throwable -> L74
            boolean r0 = r5[r0]     // Catch: java.lang.Throwable -> L71
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L71
            if (r0 != 0) goto L51
            java.lang.String r0 = "MicroMsg.TinkerPatchStatusProbe"
            java.lang.String r1 = "[-] Not installed, skip probe."
            com.tencent.mm.sdk.platformtools.m2.e(r0, r1, r2)     // Catch: java.lang.Throwable -> L74
        L51:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L74
            rd5.u0 r5 = rd5.t0.f344539d
            java.lang.String r0 = "tinker_patch_status_probe"
            rd5.t0 r5 = (rd5.t0) r5
            r5.A(r0)
            rd5.u0 r5 = rd5.t0.f344539d
            jy2.a r0 = new jy2.a
            r0.<init>()
            java.lang.String r1 = "tinker_patch_status_probe"
            rd5.t0 r5 = (rd5.t0) r5
            r5.getClass()
            r2 = 5000(0x1388, double:2.4703E-320)
            r5.t(r0, r2, r1)
            goto L7d
        L71:
            r0 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L71
            throw r0     // Catch: java.lang.Throwable -> L74
        L74:
            r0 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L74
            throw r0
        L77:
            r0 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L77
            throw r0     // Catch: java.lang.Throwable -> L7a
        L7a:
            r0 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L7a
            throw r0
        L7d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: gj1.s.onCreate(android.content.Context):void");
    }
}
