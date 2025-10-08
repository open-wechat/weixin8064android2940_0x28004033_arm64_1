package com.tencent.mm.plugin.game.commlib;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import rg0.j1;

/* loaded from: classes6.dex */
public class j implements u0 {

    /* renamed from: f */
    public static j f130978f;

    /* renamed from: d */
    public boolean f130979d = false;

    /* renamed from: e */
    public boolean f130980e = false;

    public static j a() {
        if (f130978f == null) {
            synchronized (j.class) {
                if (f130978f == null) {
                    f130978f = new j();
                }
            }
        }
        return f130978f;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void b(boolean r8, int r9) {
        /*
            r7 = this;
            monitor-enter(r7)
            r0 = 0
            r1 = 0
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            r2 = 1
            if (r8 == 0) goto Lc
            goto L37
        Lc:
            rg0.b0 r3 = rg0.j1.u()     // Catch: java.lang.Throwable -> L9a
            com.tencent.mm.storage.r2 r3 = r3.d()     // Catch: java.lang.Throwable -> L9a
            com.tencent.mm.storage.y2 r4 = com.tencent.mm.storage.y2.USERINFO_GAME_GLOBAL_CONFIG_UPDATE_TIME_LONG     // Catch: java.lang.Throwable -> L9a
            java.lang.Object r3 = r3.m(r4, r1)     // Catch: java.lang.Throwable -> L9a
            java.lang.Long r3 = (java.lang.Long) r3     // Catch: java.lang.Throwable -> L9a
            long r3 = com.tencent.mm.sdk.platformtools.x8.r1(r3)     // Catch: java.lang.Throwable -> L9a
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> L9a
            long r3 = r3.longValue()     // Catch: java.lang.Throwable -> L9a
            long r3 = com.tencent.mm.sdk.platformtools.x8.H1(r3)     // Catch: java.lang.Throwable -> L9a
            long r3 = java.lang.Math.abs(r3)     // Catch: java.lang.Throwable -> L9a
            r5 = 86400(0x15180, double:4.26873E-319)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 <= 0) goto L39
        L37:
            r3 = r2
            goto L3a
        L39:
            r3 = r0
        L3a:
            if (r3 != 0) goto L47
            java.lang.String r3 = com.tencent.mm.plugin.game.commlib.i.c()     // Catch: java.lang.Throwable -> L9a
            boolean r3 = com.tencent.mm.vfs.w6.k(r3)     // Catch: java.lang.Throwable -> L9a
            r3 = r3 ^ r2
            if (r3 == 0) goto L98
        L47:
            boolean r3 = r7.f130979d     // Catch: java.lang.Throwable -> L9a
            if (r3 != 0) goto L98
            java.lang.String r3 = "MicroMsg.GameConfigUpdater"
            java.lang.String r4 = "Game config start update. force update(%b)"
            java.lang.Object[] r5 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L9a
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r8)     // Catch: java.lang.Throwable -> L9a
            r5[r0] = r6     // Catch: java.lang.Throwable -> L9a
            com.tencent.mm.sdk.platformtools.m2.j(r3, r4, r5)     // Catch: java.lang.Throwable -> L9a
            r7.f130979d = r0     // Catch: java.lang.Throwable -> L9a
            com.tencent.mm.modelbase.s1 r0 = rg0.j1.d()     // Catch: java.lang.Throwable -> L9a
            r3 = 1311(0x51f, float:1.837E-42)
            r0.s(r3, r7)     // Catch: java.lang.Throwable -> L9a
            r7.f130979d = r2     // Catch: java.lang.Throwable -> L9a
            r7.f130980e = r8     // Catch: java.lang.Throwable -> L9a
            rg0.b0 r8 = rg0.j1.u()     // Catch: java.lang.Throwable -> L9a
            com.tencent.mm.storage.r2 r8 = r8.d()     // Catch: java.lang.Throwable -> L9a
            com.tencent.mm.storage.y2 r0 = com.tencent.mm.storage.y2.USERINFO_GAME_PULL_GLOBAL_CONFIG_TIME_LONG     // Catch: java.lang.Throwable -> L9a
            r8.x(r0, r1)     // Catch: java.lang.Throwable -> L9a
            rg0.b0 r8 = rg0.j1.u()     // Catch: java.lang.Throwable -> L9a
            com.tencent.mm.storage.r2 r8 = r8.d()     // Catch: java.lang.Throwable -> L9a
            com.tencent.mm.storage.y2 r0 = com.tencent.mm.storage.y2.USERINFO_GAME_PULL_GLOBAL_CONFIG_CLIENT_VERSION_STRING     // Catch: java.lang.Throwable -> L9a
            java.lang.String r1 = com.tencent.mm.sdk.platformtools.z.f182622g     // Catch: java.lang.Throwable -> L9a
            r8.x(r0, r1)     // Catch: java.lang.Throwable -> L9a
            com.tencent.mm.modelbase.s1 r8 = rg0.j1.d()     // Catch: java.lang.Throwable -> L9a
            r8.a(r3, r7)     // Catch: java.lang.Throwable -> L9a
            com.tencent.mm.plugin.game.commlib.k r8 = new com.tencent.mm.plugin.game.commlib.k     // Catch: java.lang.Throwable -> L9a
            r8.<init>(r9)     // Catch: java.lang.Throwable -> L9a
            com.tencent.mm.modelbase.s1 r9 = rg0.j1.d()     // Catch: java.lang.Throwable -> L9a
            r9.g(r8)     // Catch: java.lang.Throwable -> L9a
        L98:
            monitor-exit(r7)
            return
        L9a:
            r8 = move-exception
            monitor-exit(r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.commlib.j.b(boolean, int):void");
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var.getType() == 1311) {
            m2.j("MicroMsg.GameConfigUpdater", "getGameCenterGlobalSetting sceneEnd, %s, %s", Integer.valueOf(i16), Integer.valueOf(i17));
            if (j1.b().m()) {
                m2.j("MicroMsg.GameConfigUpdater", "updateTime, isForceUpdate: %b", Boolean.valueOf(this.f130980e));
                if (!this.f130980e) {
                    j1.u().d().x(y2.USERINFO_GAME_GLOBAL_CONFIG_UPDATE_TIME_LONG, Long.valueOf(x8.i1()));
                }
            } else {
                m2.s("MicroMsg.GameConfigUpdater", "account not init.", null);
            }
            this.f130979d = false;
            j1.d().s(com.tencent.mm.plugin.appbrand.jsapi.pay.s.CTRL_INDEX, this);
        }
    }
}
