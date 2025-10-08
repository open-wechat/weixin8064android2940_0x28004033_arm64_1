package ur;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mars.Mars;
import com.tencent.mars.Mars2;
import com.tencent.mars.app.AppManager;
import com.tencent.mars.mm.AppManagerCallback;
import com.tencent.mars.smc.SmcConfig;
import com.tencent.mars.smc.SmcLogic;
import com.tencent.mars.smc.SmcManager;
import com.tencent.mm.app.n7;
import com.tencent.mm.plugin.report.service.SmcManagerCallback;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;

@cv4.b(dependencies = {com.tencent.mm.plugin.zero.n1.class})
/* loaded from: classes11.dex */
public class g1 extends bv4.w implements com.tencent.mm.plugin.zero.t0 {
    @Override // com.tencent.mm.plugin.zero.t0
    public void E3(int i16, int i17, byte[] bArr, int i18) {
        Bundle bundle = new Bundle();
        bundle.putInt("key_err_type", i16);
        bundle.putInt("key_err_code", i17);
        bundle.putByteArray("key_buffer", bArr);
        bundle.putInt("key_channel", i18);
        com.tencent.mm.ipcinvoker.d0.d(z9.f182650b, bundle, l1.class, null);
    }

    @Override // com.tencent.mm.plugin.zero.t0
    public void a(int i16) {
        ql3.f.INSTANCE.a(i16);
    }

    @Override // com.tencent.mm.plugin.zero.t0
    public long o3() {
        throw new IllegalStateException("Not Supported");
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        SmcConfig.INSTANCE.updateConfig();
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        super.onCreate(context);
        Mars.loadDependentLibraries();
        m2.j("MicroMsg.MarsOnSplashService", "mars2 start process:%s context:%d", com.tencent.mm.app.z.f51272c, Long.valueOf(Mars2.getContext().getNativeHandle()));
        AppManager appManager = new AppManager(Mars2.getContext());
        Mars2.getContext().addManager(AppManager.class, appManager);
        appManager.setCallback(new AppManagerCallback(a3.f181960a));
        SmcManager smcManager = new SmcManager(Mars2.getContext());
        Mars2.getContext().addManager(SmcManager.class, smcManager);
        SmcManagerCallback smcManagerCallback = new SmcManagerCallback(a3.f181960a);
        smcManagerCallback.setKvReportNotify(n7.f50963f);
        smcManager.setCallback(smcManagerCallback);
        m2.j("MicroMsg.MarsOnSplashService", "mars2 end process:%s context:%d", com.tencent.mm.app.z.f51272c, Long.valueOf(Mars2.getContext().getNativeHandle()));
        try {
            Mars.onCreate();
            if (a3.q()) {
                SmcLogic.onCreate();
            }
        } catch (Throwable unused) {
            Mars.onCreate();
            if (a3.q()) {
                SmcLogic.onCreate();
            }
        }
        SmcLogic.SetDebugFlag(rl3.a.f346852a);
        SmcLogic.sInitiated = true;
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(g1.class.getClassLoader() == null ? -1 : g1.class.getClassLoader().hashCode());
        objArr[1] = Integer.valueOf(Thread.currentThread().getContextClassLoader() != null ? Thread.currentThread().getContextClassLoader().hashCode() : -1);
        m2.j("MicroMsg.MarsOnSplashService", "SmcLogic, class loader %s, %s", objArr);
    }

    @Override // com.tencent.mm.plugin.zero.t0
    public void p1() {
        com.tencent.mm.modelbase.a.b();
    }
}
