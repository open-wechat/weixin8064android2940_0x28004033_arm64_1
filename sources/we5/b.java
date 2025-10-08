package we5;

import af5.e;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.text.TextUtils;
import com.tencent.tinker.lib.service.TinkerPatchForeService;
import com.tencent.tinker.lib.service.TinkerPatchService;
import com.tencent.tinker.loader.shareutil.SharePatchFileUtil;
import com.tencent.tinker.loader.shareutil.SharePatchInfo;
import com.tencent.tinker.loader.shareutil.ShareTinkerInternals;
import com.tencent.tinker.loader.shareutil.ShareTinkerLog;
import java.io.File;

/* loaded from: classes9.dex */
public class b implements c {

    /* renamed from: a, reason: collision with root package name */
    public final Context f391530a;

    /* renamed from: b, reason: collision with root package name */
    public ServiceConnection f391531b;

    public b(Context context) {
        this.f391530a = context;
    }

    public int a(String str) {
        int iB = b(str, SharePatchFileUtil.getMD5(new File(str)));
        Context context = this.f391530a;
        if (iB == 0) {
            try {
                this.f391531b = new a(this);
                context.bindService(new Intent(context, (Class<?>) TinkerPatchForeService.class), this.f391531b, 1);
            } catch (Throwable unused) {
            }
            xe5.a aVar = TinkerPatchService.f202157d;
            ShareTinkerLog.i("Tinker.TinkerPatchService", "run patch service...", new Object[0]);
            Intent intent = new Intent(context, (Class<?>) TinkerPatchService.class);
            intent.putExtra("patch_path_extra", str);
            intent.putExtra("patch_use_emergency_mode", false);
            intent.putExtra("patch_result_class", TinkerPatchService.f202158e.getName());
            try {
                context.startService(intent);
            } catch (Throwable th6) {
                ShareTinkerLog.e("Tinker.TinkerPatchService", "run patch service fail, exception:" + th6, new Object[0]);
            }
        } else {
            af5.b.c(context).f2946d.h(new File(str), iB);
        }
        return iB;
    }

    public int b(String str, String str2) {
        Context context = this.f391530a;
        af5.b bVarC = af5.b.c(context);
        if (!ShareTinkerInternals.isTinkerEnabled(bVarC.f2952j) || !ShareTinkerInternals.isTinkerEnableWithSharedPreferences(context)) {
            return -1;
        }
        if (TextUtils.isEmpty(str2) || !SharePatchFileUtil.isLegalFile(new File(str))) {
            return -2;
        }
        if (bVarC.f2951i) {
            return -4;
        }
        if (bf5.a.b(context)) {
            return -3;
        }
        if (ShareTinkerInternals.isVmJit()) {
            return -5;
        }
        e eVar = bVarC.f2953k;
        if (!(bVarC.f2950h && eVar != null && eVar.f2958d)) {
            String absolutePath = bVarC.f2944b.getAbsolutePath();
            try {
                SharePatchInfo andCheckPropertyWithLock = SharePatchInfo.readAndCheckPropertyWithLock(SharePatchFileUtil.getPatchInfoFile(absolutePath), SharePatchFileUtil.getPatchInfoLockFile(absolutePath));
                if (andCheckPropertyWithLock != null && !ShareTinkerInternals.isNullOrNil(andCheckPropertyWithLock.newVersion) && !andCheckPropertyWithLock.newVersion.equals(andCheckPropertyWithLock.versionToRemove)) {
                    if (str2.equals(andCheckPropertyWithLock.newVersion)) {
                        return -6;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return !bf5.c.b(context).c(str2) ? -7 : 0;
    }
}
