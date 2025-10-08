package com.tencent.mm.ui.chatting;

/* loaded from: classes13.dex */
public class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.pluginsdk.model.app.d f193309d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.pluginsdk.model.app.d f193310e;

    public y(com.tencent.mm.pluginsdk.model.app.d dVar, com.tencent.mm.pluginsdk.model.app.d dVar2) {
        this.f193309d = dVar;
        this.f193310e = dVar2;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.tencent.mm.pluginsdk.model.app.d dVar = this.f193309d;
        String str = dVar.field_fileFullPath;
        com.tencent.mm.pluginsdk.model.app.d dVar2 = this.f193310e;
        boolean zUpdate = false;
        long jD = com.tencent.mm.vfs.w6.d(str, dVar2.field_fileFullPath, false);
        if (jD > 0) {
            dVar2.field_offset = jD;
            if (AppAttachNewDownloadUI.e7(dVar2)) {
                dVar2.field_status = 199L;
            }
            zUpdate = com.tencent.mm.pluginsdk.model.app.l5.aa().update(dVar2, new String[0]);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppAttachNewDownloadUI", "summerapp copyAttachFromLocal size[%d], id[%d, %d], ret[%b], new status[%d], take[%d]ms", Long.valueOf(jD), Long.valueOf(dVar.field_msgInfoId), Long.valueOf(dVar2.field_msgInfoId), Boolean.valueOf(zUpdate), Long.valueOf(dVar2.field_status), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }
}
