package j04;

import com.tencent.mm.plugin.sns.model.f6;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import wq4.q84;

/* loaded from: classes4.dex */
public final class g {

    /* renamed from: a */
    public final b f275403a;

    /* renamed from: b */
    public boolean f275404b;

    /* renamed from: c */
    public final oh5.g f275405c;

    /* renamed from: d */
    public final oh5.g f275406d;

    /* renamed from: e */
    public Map f275407e;

    /* renamed from: f */
    public com.tencent.mm.plugin.sns.model.m0 f275408f;

    /* renamed from: g */
    public t64.k f275409g;

    /* renamed from: h */
    public n04.j0 f275410h;

    /* renamed from: i */
    public final com.tencent.mm.plugin.sns.model.h0 f275411i;

    public g(b callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f275403a = callback;
        this.f275404b = true;
        this.f275405c = oh5.h.a(f.f275398d);
        this.f275406d = oh5.h.a(e.f275394d);
        this.f275411i = new c(this);
    }

    public static /* synthetic */ void c(g gVar, String str, int i16, Object obj) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("doSnsFileSaveTask$default", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerDownloadHelper");
        if ((i16 & 1) != 0) {
            str = "";
        }
        gVar.b(str);
        SnsMethodCalculate.markEndTimeMs("doSnsFileSaveTask$default", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerDownloadHelper");
    }

    public final void a(String cdnSnsVideoLocalPath, q84 mediaObj) {
        SnsMethodCalculate.markStartTimeMs("checkSnsCdnVideoLocalFile", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerDownloadHelper");
        kotlin.jvm.internal.o.g(cdnSnsVideoLocalPath, "cdnSnsVideoLocalPath");
        kotlin.jvm.internal.o.g(mediaObj, "mediaObj");
        SnsMethodCalculate.markStartTimeMs("getVideoTempPathWithExtName", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerDownloadHelper");
        String strA = f6.a(mediaObj, ".mp4");
        SnsMethodCalculate.markStartTimeMs("getTmpVideoSavePath", "com.tencent.mm.plugin.sns.model.SnsPathHelper");
        String str = kk3.h.f290933a.b("snsalbumpicker") + strA;
        SnsMethodCalculate.markEndTimeMs("getTmpVideoSavePath", "com.tencent.mm.plugin.sns.model.SnsPathHelper");
        kotlin.jvm.internal.o.f(str, "getTmpVideoSavePath(...)");
        SnsMethodCalculate.markEndTimeMs("getVideoTempPathWithExtName", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerDownloadHelper");
        boolean zK = w6.k(str);
        boolean z16 = zK && kotlin.jvm.internal.o.b(w6.q(cdnSnsVideoLocalPath), w6.q(str));
        if (!z16) {
            SnsMethodCalculate.markStartTimeMs("copyVideoFileToTempDirWithExtName", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerDownloadHelper");
            long jD = w6.d(cdnSnsVideoLocalPath, str, false);
            Map map = this.f275407e;
            if (map != null) {
                String Id = mediaObj.f408099d;
                kotlin.jvm.internal.o.f(Id, "Id");
            }
            m2.j("MicroMsg.SnsAlbumPickerDownloadHelper", "copyVideoFileToTempDirWithExtName result:" + jD + ", from " + cdnSnsVideoLocalPath + " copy to " + str, null);
            SnsMethodCalculate.markEndTimeMs("copyVideoFileToTempDirWithExtName", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerDownloadHelper");
        }
        m2.j("MicroMsg.SnsAlbumPickerDownloadHelper", "checkSnsCdnVideoLocalFile, tempMp4FileExist:" + zK + ", tempFileExistWithMd5Check:" + z16 + ", path:" + str, null);
        b(str);
        SnsMethodCalculate.markEndTimeMs("checkSnsCdnVideoLocalFile", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerDownloadHelper");
    }

    /* JADX WARN: Removed duplicated region for block: B:146:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(java.lang.String r31) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1482
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j04.g.b(java.lang.String):void");
    }

    public final ArrayList d() {
        SnsMethodCalculate.markStartTimeMs("getFilePathList", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerDownloadHelper");
        ArrayList arrayList = (ArrayList) ((oh5.n) this.f275406d).getValue();
        SnsMethodCalculate.markEndTimeMs("getFilePathList", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerDownloadHelper");
        return arrayList;
    }

    public final List e() {
        SnsMethodCalculate.markStartTimeMs("getTaskQueue", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerDownloadHelper");
        List list = (List) ((oh5.n) this.f275405c).getValue();
        SnsMethodCalculate.markEndTimeMs("getTaskQueue", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerDownloadHelper");
        return list;
    }

    public final void f() {
        SnsMethodCalculate.markStartTimeMs("removeDownLoadManagerState", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerDownloadHelper");
        com.tencent.mm.plugin.sns.model.m0 m0Var = this.f275408f;
        if (m0Var != null) {
            m0Var.w(this.f275411i);
        }
        com.tencent.mm.plugin.sns.model.m0 m0Var2 = this.f275408f;
        if (m0Var2 != null) {
            m0Var2.p();
        }
        com.tencent.mm.plugin.sns.model.m0 m0Var3 = this.f275408f;
        if (m0Var3 != null) {
            m0Var3.o();
        }
        t64.k kVar = this.f275409g;
        if (kVar != null) {
            kVar.p();
        }
        this.f275409g = null;
        n04.j0 j0Var = this.f275410h;
        if (j0Var != null) {
            SnsMethodCalculate.markStartTimeMs("release", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate");
            m2.j("MicroMsg.VideoResourceDownloaderDelegate", "release", null);
            kotlinx.coroutines.y0.e(j0Var.f308020c, null, 1, null);
            SnsMethodCalculate.markEndTimeMs("release", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate");
        }
        SnsMethodCalculate.markEndTimeMs("removeDownLoadManagerState", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerDownloadHelper");
    }
}
