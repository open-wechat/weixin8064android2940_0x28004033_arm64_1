package j04;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import org.json.JSONException;
import wq4.q84;

/* loaded from: classes4.dex */
public final class d implements n04.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f275387a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f275388b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q84 f275389c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f275390d;

    public d(String str, g gVar, q84 q84Var, String str2) {
        this.f275387a = str;
        this.f275388b = gVar;
        this.f275389c = q84Var;
        this.f275390d = str2;
    }

    @Override // n04.f0
    public void a(Exception exception) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("onError", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerDownloadHelper$downLoadSnsVideoByCdn$1");
        kotlin.jvm.internal.o.g(exception, "exception");
        String str = this.f275387a;
        m2.e("MicroMsg.SnsAlbumPickerDownloadHelper", "downLoadSnsVideoByCdn onError, thread name:" + Thread.currentThread().getName() + ", localId:" + this.f275390d + ", fileExist:" + w6.k(str) + ", path:" + str, null);
        g.c(this.f275388b, null, 1, null);
        SnsMethodCalculate.markEndTimeMs("onError", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerDownloadHelper$downLoadSnsVideoByCdn$1");
    }

    @Override // n04.f0
    public void b(CdnLogic.VideoInfo videoInfo) {
        SnsMethodCalculate.markStartTimeMs("onMoovReady", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerDownloadHelper$downLoadSnsVideoByCdn$1");
        SnsMethodCalculate.markEndTimeMs("onMoovReady", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerDownloadHelper$downLoadSnsVideoByCdn$1");
    }

    @Override // n04.f0
    public void d() throws JSONException {
        SnsMethodCalculate.markStartTimeMs("onCompleted", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerDownloadHelper$downLoadSnsVideoByCdn$1");
        String mediaPath = this.f275387a;
        boolean zK = w6.k(mediaPath);
        m2.j("MicroMsg.SnsAlbumPickerDownloadHelper", "downLoadSnsVideoByCdn onCompleted, cdn video fileExist:" + zK + ", path:" + mediaPath, null);
        g gVar = this.f275388b;
        if (zK) {
            kotlin.jvm.internal.o.f(mediaPath, "$mediaPath");
            gVar.a(mediaPath, this.f275389c);
        } else {
            g.c(gVar, null, 1, null);
        }
        SnsMethodCalculate.markEndTimeMs("onCompleted", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerDownloadHelper$downLoadSnsVideoByCdn$1");
    }

    @Override // n04.f0
    public void onProgress(float f16) {
        SnsMethodCalculate.markStartTimeMs("onProgress", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerDownloadHelper$downLoadSnsVideoByCdn$1");
        SnsMethodCalculate.markEndTimeMs("onProgress", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerDownloadHelper$downLoadSnsVideoByCdn$1");
    }
}
