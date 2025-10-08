package wm4;

import com.tencent.tav.decoder.logger.ILog;

/* loaded from: classes3.dex */
public final class f2 implements ILog {
    @Override // com.tencent.tav.decoder.logger.ILog
    public void d(String str, String str2) {
    }

    @Override // com.tencent.tav.decoder.logger.ILog
    public void e(String str, String str2) {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TAVKit:" + str, String.valueOf(str2), null);
    }

    @Override // com.tencent.tav.decoder.logger.ILog
    public void i(String str, String str2) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TAVKit:" + str, str2, null);
    }

    @Override // com.tencent.tav.decoder.logger.ILog
    public void v(String str, String str2) {
    }

    @Override // com.tencent.tav.decoder.logger.ILog
    public void w(String str, String str2) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TAVKit:" + str, String.valueOf(str2), null);
    }

    @Override // com.tencent.tav.decoder.logger.ILog
    public void e(String str, String str2, Throwable th6) {
        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.TAVKit:" + str, th6, String.valueOf(str2), new Object[0]);
    }
}
