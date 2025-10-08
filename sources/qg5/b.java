package qg5;

import android.content.Context;
import android.os.Looper;
import com.tencent.tinker.loader.shareutil.ShareTinkerInternals;
import com.tencent.tinker.loader.shareutil.ShareTinkerLog;
import java.io.File;
import java.io.IOException;

/* loaded from: classes11.dex */
public class b extends ye5.a {
    @Override // ye5.a, ye5.c
    public void c(File file, int i16, long j16) {
        super.c(file, i16, j16);
        Looper.getMainLooper();
        Looper.myQueue().addIdleHandler(new a(this));
    }

    @Override // ye5.a, ye5.c
    public void e(Throwable th6, int i16) throws Throwable {
        super.e(th6, i16);
    }

    @Override // ye5.a, ye5.c
    public void f(File file, int i16, boolean z16) throws IOException {
        super.f(file, i16, z16);
        if (i16 == 1) {
            Context context = this.f435259a;
            String str = af5.b.c(context).f2953k.f2955a;
            if (str == null || !"00000000000000000000000000000000".equals(str)) {
                return;
            }
            ShareTinkerLog.v("Tinker.ServerLoadReporter", "Roll back patch when restarting main process, restart all other process also!", new Object[0]);
            ShareTinkerInternals.killAllOtherProcess(context);
        }
    }

    @Override // ye5.a, ye5.c
    public void i(String str, String str2, File file, String str3) throws Throwable {
        super.i(str, str2, file, str3);
    }
}
