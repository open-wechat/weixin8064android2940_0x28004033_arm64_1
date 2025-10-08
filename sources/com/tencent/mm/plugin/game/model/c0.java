package com.tencent.mm.plugin.game.model;

import com.tencent.mm.plugin.downloader.model.FileDownloadTaskInfo;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.vfs.w6;

/* loaded from: classes9.dex */
public class c0 {

    /* renamed from: a */
    public final b f131812a;

    /* renamed from: b */
    public int f131813b = 0;

    /* renamed from: c */
    public int f131814c = 1;

    /* renamed from: d */
    public int f131815d = 0;

    public c0(b bVar) {
        this.f131812a = bVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(android.content.Context r8) {
        /*
            r7 = this;
            com.tencent.mm.plugin.game.model.b r0 = r7.f131812a
            if (r0 != 0) goto L5
            return
        L5:
            int r1 = r0.T
            java.lang.String r2 = r0.field_appId
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3}
            java.lang.String r3 = "MicroMsg.GameDownloadInfo"
            java.lang.String r4 = "AppId: %s, Initial downloadMode: %d"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r4, r2)
            r2 = 2
            r4 = 3
            if (r1 != r2) goto L1d
            r1 = r4
        L1d:
            r5 = 1
            if (r1 != r4) goto L37
            java.lang.Class<ds.i0> r6 = ds.i0.class
            bv4.m r6 = bv4.n0.c(r6)
            ds.i0 r6 = (ds.i0) r6
            cs.c r6 = (cs.c) r6
            r6.getClass()
            java.lang.String r6 = "wx3909f6add1206543"
            boolean r8 = com.tencent.mm.pluginsdk.model.app.w.q(r8, r6)
            if (r8 != 0) goto L37
            r1 = r5
        L37:
            if (r1 == r5) goto L59
            java.lang.Class<hx.v1> r8 = hx.v1.class
            bv4.m r8 = bv4.n0.c(r8)
            hx.v1 r8 = (hx.v1) r8
            gx.v1 r8 = (gx.v1) r8
            r8.getClass()
            com.tencent.mm.plugin.downloader.model.r0 r8 = com.tencent.mm.plugin.downloader.model.r0.i()
            java.lang.String r6 = r0.field_appId
            com.tencent.mm.plugin.downloader.model.FileDownloadTaskInfo r8 = r8.q(r6)
            int r8 = r8.f91602f
            if (r8 == r5) goto L5a
            if (r8 == r2) goto L5a
            if (r8 != r4) goto L59
            goto L5a
        L59:
            r5 = r1
        L5a:
            r7.f131814c = r5
            java.lang.String r8 = r0.field_appId
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r8 = new java.lang.Object[]{r8, r0}
            java.lang.String r0 = "AppId: %s, Final downloadMode: %d"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.model.c0.a(android.content.Context):void");
    }

    public void b() {
        b bVar = this.f131812a;
        if (bVar == null) {
            return;
        }
        if (this.f131814c != 1) {
            this.f131813b = 0;
        } else {
            ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
            FileDownloadTaskInfo fileDownloadTaskInfoQ = com.tencent.mm.plugin.downloader.model.r0.i().q(bVar.field_appId);
            long j16 = fileDownloadTaskInfoQ.f91607n;
            if (j16 != 0) {
                this.f131815d = (int) ((fileDownloadTaskInfoQ.f91606m / j16) * 100.0d);
            } else {
                this.f131815d = 0;
            }
            int i16 = this.f131815d;
            if (i16 == 0) {
                i16 = 1;
            }
            this.f131815d = i16;
            int i17 = fileDownloadTaskInfoQ.f91602f;
            if (i17 == 0) {
                this.f131813b = 0;
            } else if (i17 == 1) {
                this.f131813b = 1;
            } else if (i17 == 2) {
                this.f131813b = 2;
            } else if (i17 != 3) {
                if (i17 != 4 || i16 == 0 || w4.s(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
                    this.f131813b = 0;
                } else {
                    this.f131813b = 2;
                }
            } else if (w6.k(fileDownloadTaskInfoQ.f91603g)) {
                this.f131813b = 3;
            } else {
                this.f131813b = 0;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameDownloadInfo", "Updating Download Status, AppId: %s, downloadMode: %d, downloadStatus: %d", bVar.field_appId, Integer.valueOf(this.f131814c), Integer.valueOf(this.f131813b));
    }
}
