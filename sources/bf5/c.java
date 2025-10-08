package bf5;

import af5.d;
import android.content.Context;
import com.tencent.tinker.loader.shareutil.SharePatchFileUtil;
import com.tencent.tinker.loader.shareutil.ShareTinkerLog;
import java.io.File;
import java.io.IOException;

/* loaded from: classes11.dex */
public class c {

    /* renamed from: d */
    public static c f15074d;

    /* renamed from: a */
    public final File f15075a;

    /* renamed from: b */
    public final File f15076b;

    /* renamed from: c */
    public final Context f15077c;

    public c(Context context) {
        this.f15075a = null;
        this.f15076b = null;
        this.f15077c = null;
        this.f15077c = context;
        this.f15075a = new File(SharePatchFileUtil.getPatchTempDirectory(context), "patch.retry");
        this.f15076b = new File(SharePatchFileUtil.getPatchTempDirectory(context), "temp.apk");
    }

    public static c b(Context context) {
        if (f15074d == null) {
            f15074d = new c(context);
        }
        return f15074d;
    }

    public final void a(File file) throws Throwable {
        String absolutePath = file.getAbsolutePath();
        File file2 = this.f15076b;
        if (absolutePath.equals(file2.getAbsolutePath())) {
            return;
        }
        ShareTinkerLog.w("Tinker.UpgradePatchRetry", "try copy file: %s to %s", file.getAbsolutePath(), file2.getAbsolutePath());
        try {
            SharePatchFileUtil.copyFileUsingStream(file, file2);
        } catch (IOException unused) {
            ShareTinkerLog.e("Tinker.UpgradePatchRetry", "fail to copy file: %s to %s", file.getAbsolutePath(), file2.getAbsolutePath());
        }
    }

    public boolean c(String str) throws Throwable {
        int i16;
        File file = this.f15075a;
        if (!file.exists()) {
            ShareTinkerLog.w("Tinker.UpgradePatchRetry", "onPatchListenerCheck retry file is not exist, just return", new Object[0]);
            return true;
        }
        if (str == null) {
            ShareTinkerLog.w("Tinker.UpgradePatchRetry", "onPatchListenerCheck md5 is null, just return", new Object[0]);
            return true;
        }
        b bVarA = b.a(file);
        if (!str.equals(bVarA.f15072a) || (i16 = Integer.parseInt(bVarA.f15073b)) < 20) {
            return true;
        }
        ShareTinkerLog.w("Tinker.UpgradePatchRetry", "onPatchListenerCheck, retry count %d must exceed than max retry count", Integer.valueOf(i16));
        SharePatchFileUtil.safeDeleteFile(this.f15076b);
        return false;
    }

    public boolean d(String str) throws Throwable {
        File file = this.f15075a;
        if (!file.exists()) {
            ShareTinkerLog.w("Tinker.UpgradePatchRetry", "onPatchResetMaxCheck retry file is not exist, just return", new Object[0]);
            return true;
        }
        if (str == null) {
            ShareTinkerLog.w("Tinker.UpgradePatchRetry", "onPatchResetMaxCheck md5 is null, just return", new Object[0]);
            return true;
        }
        b bVarA = b.a(file);
        if (str.equals(bVarA.f15072a)) {
            ShareTinkerLog.i("Tinker.UpgradePatchRetry", "onPatchResetMaxCheck, reset max check to 1", new Object[0]);
            bVarA.f15073b = "1";
            b.b(file, bVarA);
        }
        return true;
    }

    public boolean e() {
        Context context = this.f15077c;
        if (!af5.b.c(context).f2950h) {
            ShareTinkerLog.w("Tinker.UpgradePatchRetry", "onPatchRetryLoad retry is not main process, just return", new Object[0]);
            return false;
        }
        if (!this.f15075a.exists()) {
            ShareTinkerLog.w("Tinker.UpgradePatchRetry", "onPatchRetryLoad retry info not exist, just return", new Object[0]);
            return false;
        }
        if (a.b(context)) {
            ShareTinkerLog.w("Tinker.UpgradePatchRetry", "onPatchRetryLoad tinker service is running, just return", new Object[0]);
            return false;
        }
        String absolutePath = this.f15076b.getAbsolutePath();
        if (absolutePath == null || !new File(absolutePath).exists()) {
            ShareTinkerLog.w("Tinker.UpgradePatchRetry", "onPatchRetryLoad patch file: %s is not exist, just return", absolutePath);
            return false;
        }
        ShareTinkerLog.w("Tinker.UpgradePatchRetry", "onPatchRetryLoad patch file: %s is exist, retry to patch", absolutePath);
        d.a(context, absolutePath);
        return true;
    }
}
