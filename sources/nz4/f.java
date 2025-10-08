package nz4;

import com.tencent.mm.pluginsdk.model.app.l5;
import com.tencent.mm.vfs.w6;

/* loaded from: classes7.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.pluginsdk.model.app.d f315660d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.pluginsdk.model.app.d f315661e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g f315662f;

    public f(com.tencent.mm.pluginsdk.model.app.d dVar, com.tencent.mm.pluginsdk.model.app.d dVar2, g gVar) {
        this.f315660d = dVar;
        this.f315661e = dVar2;
        this.f315662f = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.tencent.mm.pluginsdk.model.app.d dVar = this.f315660d;
        String str = dVar.field_fileFullPath;
        com.tencent.mm.pluginsdk.model.app.d dVar2 = this.f315661e;
        boolean zUpdate = false;
        long jD = w6.d(str, dVar2.field_fileFullPath, false);
        if (jD > 0) {
            dVar2.field_offset = jD;
            if (this.f315662f.M3(dVar2)) {
                dVar2.field_status = 199L;
            }
            zUpdate = l5.aa().update(dVar2, new String[0]);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.AppAttachLocalLogicUIC", "summerapp copyAttachFromLocal size[%d], id[%d, %d], ret[%b], new status[%d], take[%d]ms", Long.valueOf(jD), Long.valueOf(dVar.field_msgInfoId), Long.valueOf(dVar2.field_msgInfoId), Boolean.valueOf(zUpdate), Long.valueOf(dVar2.field_status), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }
}
