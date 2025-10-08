package l65;

import android.os.Looper;
import android.os.Process;
import com.tencent.tav.decoder.logger.ILog;

/* loaded from: classes13.dex */
public final class l implements ILog {
    @Override // com.tencent.tav.decoder.logger.ILog
    public void d(String str, String str2) {
        r65.b.a("MicroMsg.TAVKit:" + str, String.valueOf(str2), new Object[0]);
    }

    @Override // com.tencent.tav.decoder.logger.ILog
    public void e(String str, String str2) {
        r65.b.b("MicroMsg.TAVKit:" + str, String.valueOf(str2), new Object[0]);
    }

    @Override // com.tencent.tav.decoder.logger.ILog
    public void i(String str, String str2) {
        r65.b.c("MicroMsg.TAVKit:" + str, String.valueOf(str2), new Object[0]);
    }

    @Override // com.tencent.tav.decoder.logger.ILog
    public void v(String str, String str2) {
        if (r65.b.f342889a != null) {
            Process.myTid();
            Process.myPid();
            Thread.currentThread().getId();
            Looper.getMainLooper().getThread().getId();
        }
    }

    @Override // com.tencent.tav.decoder.logger.ILog
    public void w(String str, String str2) {
        r65.b.f("MicroMsg.TAVKit:" + str, String.valueOf(str2), new Object[0]);
    }

    @Override // com.tencent.tav.decoder.logger.ILog
    public void e(String str, String str2, Throwable th6) {
        r65.b.d("MicroMsg.TAVKit:" + str, th6, String.valueOf(str2), new Object[0]);
    }
}
