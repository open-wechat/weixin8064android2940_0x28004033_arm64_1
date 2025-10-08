package xe5;

import com.tencent.tinker.loader.TinkerDexOptimizer;
import com.tencent.tinker.loader.shareutil.ShareTinkerLog;
import java.io.File;
import java.util.List;

/* loaded from: classes11.dex */
public final class d implements TinkerDexOptimizer.ResultCallback {

    /* renamed from: a, reason: collision with root package name */
    public long f422945a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean[] f422946b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f422947c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Throwable[] f422948d;

    public d(boolean[] zArr, List list, Throwable[] thArr) {
        this.f422946b = zArr;
        this.f422947c = list;
        this.f422948d = thArr;
    }

    @Override // com.tencent.tinker.loader.TinkerDexOptimizer.ResultCallback
    public void onFailed(File file, File file2, Throwable th6) {
        ShareTinkerLog.i("Tinker.DexDiffPatchInternal", "fail to parallel optimize dex %s use time %d", file.getPath(), Long.valueOf(System.currentTimeMillis() - this.f422945a));
        this.f422947c.add(file);
        this.f422948d[0] = th6;
    }

    @Override // com.tencent.tinker.loader.TinkerDexOptimizer.ResultCallback
    public void onStart(File file, File file2) {
        this.f422945a = System.currentTimeMillis();
        ShareTinkerLog.i("Tinker.DexDiffPatchInternal", "start to parallel optimize dex %s, size: %d", file.getPath(), Long.valueOf(file.length()));
    }

    @Override // com.tencent.tinker.loader.TinkerDexOptimizer.ResultCallback
    public void onSuccess(File file, File file2, File file3) {
        ShareTinkerLog.i("Tinker.DexDiffPatchInternal", "success to parallel optimize dex %s, opt file:%s, opt file size: %d, use time %d", file.getPath(), file3.getPath(), Long.valueOf(file3.length()), Long.valueOf(System.currentTimeMillis() - this.f422945a));
        if (file3.exists()) {
            return;
        }
        synchronized (this.f422946b) {
            this.f422946b[0] = true;
        }
    }
}
