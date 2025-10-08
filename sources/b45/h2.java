package b45;

/* loaded from: classes7.dex */
public class h2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f12116d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j2 f12117e;

    public h2(String str, j2 j2Var) {
        this.f12116d = str;
        this.f12117e = j2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f12116d;
        long jL = com.tencent.mm.vfs.w6.l(str);
        j2 j2Var = this.f12117e;
        if (jL > 1048576) {
            com.tencent.mm.sdk.platformtools.m2.e("MiroMsg.MusicVideoShareUtil", "img size is too large", null);
            if (j2Var != null) {
                j2Var.a(null, true);
                return;
            }
            return;
        }
        String strI = com.tencent.mm.vfs.w6.i(str, false);
        com.tencent.mm.sdk.platformtools.m2.j("MiroMsg.MusicVideoShareUtil", "handleCDNUpload imgPath: %s", strI);
        dm.l lVar = new dm.l();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strB = hu0.x1.b("musicvideoimage", jCurrentTimeMillis, nt0.w1.h().h1(), String.valueOf(jCurrentTimeMillis));
        lVar.f214947d = "task_AiScanImagetUploadTask";
        lVar.field_mediaId = strB;
        lVar.field_fullpath = strI;
        lVar.field_appType = 202;
        lVar.field_fileType = 20304;
        lVar.field_priority = 2;
        lVar.field_needStorage = false;
        lVar.field_needCompressImage = true;
        lVar.field_isStreamMedia = false;
        lVar.field_bzScene = 2;
        lVar.f214949f = new i2(j2Var);
        if (((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).fa(lVar)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MiroMsg.MusicVideoShareUtil", "hy: cdntra addSendTask failed. clientid:%s", strB);
    }
}
