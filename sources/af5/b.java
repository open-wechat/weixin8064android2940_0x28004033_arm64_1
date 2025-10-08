package af5;

import android.content.Context;
import com.tencent.tinker.loader.TinkerRuntimeException;
import com.tencent.tinker.loader.shareutil.SharePatchFileUtil;
import com.tencent.tinker.loader.shareutil.ShareTinkerInternals;
import com.tencent.tinker.loader.shareutil.ShareTinkerLog;
import java.io.File;
import java.io.IOException;

/* loaded from: classes11.dex */
public class b {

    /* renamed from: m */
    public static b f2941m;

    /* renamed from: n */
    public static boolean f2942n;

    /* renamed from: a */
    public final Context f2943a;

    /* renamed from: b */
    public final File f2944b;

    /* renamed from: c */
    public final we5.c f2945c;

    /* renamed from: d */
    public final ye5.c f2946d;

    /* renamed from: e */
    public final ye5.d f2947e;

    /* renamed from: f */
    public final File f2948f;

    /* renamed from: g */
    public final ue5.a f2949g;

    /* renamed from: h */
    public final boolean f2950h;

    /* renamed from: i */
    public final boolean f2951i;

    /* renamed from: j */
    public int f2952j;

    /* renamed from: k */
    public e f2953k;

    /* renamed from: l */
    public boolean f2954l = false;

    public b(Context context, int i16, ye5.c cVar, ye5.d dVar, we5.c cVar2, File file, File file2, File file3, ue5.a aVar, boolean z16, boolean z17, boolean z18, a aVar2) {
        this.f2943a = context;
        this.f2945c = cVar2;
        this.f2946d = cVar;
        this.f2947e = dVar;
        this.f2952j = i16;
        this.f2944b = file;
        this.f2948f = file2;
        this.f2949g = aVar;
        this.f2950h = z16;
        this.f2951i = z17;
    }

    public static b c(Context context) {
        File file;
        File file2;
        if (!f2942n) {
            throw new TinkerRuntimeException("you must install tinker before get tinker sInstance");
        }
        synchronized (b.class) {
            if (f2941m == null) {
                if (context == null) {
                    throw new TinkerRuntimeException("Context must not be null.");
                }
                boolean zIsInMainProcess = ShareTinkerInternals.isInMainProcess(context);
                String str = bf5.a.f15071a;
                String processName = ShareTinkerInternals.getProcessName(context);
                String strA = bf5.a.a(context);
                boolean zEquals = (strA == null || strA.length() == 0) ? false : processName.equals(strA);
                File patchDirectory = SharePatchFileUtil.getPatchDirectory(context);
                if (patchDirectory == null) {
                    ShareTinkerLog.e("Tinker.Tinker", "patchDirectory is null!", new Object[0]);
                    file = null;
                    file2 = null;
                } else {
                    File patchInfoFile = SharePatchFileUtil.getPatchInfoFile(patchDirectory.getAbsolutePath());
                    File patchInfoLockFile = SharePatchFileUtil.getPatchInfoLockFile(patchDirectory.getAbsolutePath());
                    ShareTinkerLog.w("Tinker.Tinker", "tinker patch directory: %s", patchDirectory);
                    file = patchInfoFile;
                    file2 = patchInfoLockFile;
                }
                f2941m = new b(context, 15, new ye5.a(context), new ye5.b(context), new we5.b(context), patchDirectory, file, file2, null, zIsInMainProcess, zEquals, Boolean.FALSE.booleanValue(), null);
            }
        }
        return f2941m;
    }

    public void a() throws IOException {
        ShareTinkerInternals.cleanPatch(this.f2943a);
    }

    public void b(File file) {
        File file2 = this.f2944b;
        if (file2 == null || file == null || !file.exists()) {
            return;
        }
        String patchVersionDirectory = SharePatchFileUtil.getPatchVersionDirectory(SharePatchFileUtil.getMD5(file));
        if (file2 == null || patchVersionDirectory == null) {
            return;
        }
        SharePatchFileUtil.deleteDir(file2.getAbsolutePath() + "/" + patchVersionDirectory);
    }
}
