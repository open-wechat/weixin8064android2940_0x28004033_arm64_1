package gy2;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.downloader.model.g1;
import com.tencent.mm.plugin.hp.mmdiff.MMDiffInstallApkService;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public class e implements g1 {

    /* renamed from: d */
    public final /* synthetic */ MMDiffInstallApkService f257037d;

    public e(MMDiffInstallApkService mMDiffInstallApkService) {
        this.f257037d = mMDiffInstallApkService;
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void b(long j16, int i16, boolean z16) {
        m2.j("Tinker.MMDiffInstallApkService.HdiffApk", "onTaskFailed id=%d, errCode=%d, hasChangeUrl=%b", Long.valueOf(j16), Integer.valueOf(i16), Boolean.valueOf(z16));
        Context context = a3.f181960a;
        MMDiffInstallApkService mMDiffInstallApkService = this.f257037d;
        co.a.makeText(context, mMDiffInstallApkService.getString(R.string.ceh), 1).show();
        mMDiffInstallApkService.stopSelf();
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void f(long j16, String str, boolean z16) {
        m2.j("Tinker.MMDiffInstallApkService.HdiffApk", "onTaskFinished id=%d, savedFilePath=%s, hasChangeUrl=%b", Long.valueOf(j16), str, Boolean.valueOf(z16));
        Context context = a3.f181960a;
        MMDiffInstallApkService mMDiffInstallApkService = this.f257037d;
        co.a.makeText(context, mMDiffInstallApkService.getString(R.string.cej), 1).show();
        mMDiffInstallApkService.stopSelf();
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void l(long j16) {
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void n(long j16, String str, long j17, long j18) {
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void o(long j16, String str) {
        m2.j("Tinker.MMDiffInstallApkService.HdiffApk", "onTaskResumed id=%d, savedFilePath=%s", Long.valueOf(j16), str);
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void p(long j16) {
        m2.j("Tinker.MMDiffInstallApkService.HdiffApk", "onTaskPaused id=%d", Long.valueOf(j16));
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void q(long j16, String str) {
        m2.j("Tinker.MMDiffInstallApkService.HdiffApk", "onTaskStarted id=%d, savedFilePath=%s", Long.valueOf(j16), str);
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void r(long j16) {
        m2.j("Tinker.MMDiffInstallApkService.HdiffApk", "onTaskRemoved id=%d", Long.valueOf(j16));
        this.f257037d.stopSelf();
    }
}
