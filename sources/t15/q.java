package t15;

import com.tencent.mm.plugin.report.service.g0;
import com.tenpay.android.wechat.PayuSecureEncrypt;

/* loaded from: classes.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final q f360276d = new q();

    @Override // java.lang.Runnable
    public final void run() {
        u15.i.f368973d.getClass();
        for (u15.p pVar : u15.i.f368974e) {
            g0.INSTANCE.c(21217, PayuSecureEncrypt.ENCRYPT_VERSION_DEFAULT, com.tencent.mm.app.z.f51272c, pVar.f368991a, Long.valueOf(pVar.f368992b));
        }
    }
}
