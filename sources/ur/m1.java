package ur;

import android.content.Context;
import android.os.Looper;
import com.tencent.mars.Mars;
import com.tencent.mars.Mars2;
import com.tencent.mars.app.AppManager;
import com.tencent.mars.magicbox.IPxxLogic;
import com.tencent.mars.mm.AppManagerCallback;
import com.tencent.mars.mm.MMStnManager;
import com.tencent.mars.mm.MMStnManagerCallback;
import com.tencent.mars.mmdns.MMDnsManager;
import com.tencent.mars.sdt.MMSdtManager;
import com.tencent.mars.sdt.MMSdtManagerCallback;
import com.tencent.mars.sdt.SdtManager;
import com.tencent.mars.sdt.SdtManagerCallback;
import com.tencent.mars.smc.SmcConfig;
import com.tencent.mars.smc.SmcManager;
import com.tencent.mars.smc.SmcManagerCallbackWithPush;
import com.tencent.mars.stn.StnManager;
import com.tencent.mars.stn.StnManagerCallback;
import com.tencent.mm.app.n7;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.Iterator;
import java.util.Map;

@cv4.b(dependencies = {com.tencent.mm.plugin.zero.n1.class, com.tencent.mm.booter.t.class})
/* loaded from: classes11.dex */
public final class m1 extends bv4.w implements com.tencent.mm.plugin.zero.t0 {

    /* renamed from: d, reason: collision with root package name */
    public int f375201d = k1.f375196a.a("StnCallBack");

    @Override // com.tencent.mm.plugin.zero.t0
    public void E3(int i16, int i17, byte[] bArr, int i18) {
    }

    @Override // com.tencent.mm.plugin.zero.t0
    public void a(int i16) {
        m2.j("MicroMsg.PushMarsOnSplashService", "set uin: " + i16, null);
    }

    @Override // com.tencent.mm.plugin.zero.t0
    public long o3() {
        return this.f375201d;
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onCreate(context);
        m2.j("MicroMsg.PushMarsOnSplashService", "mars2 start process:" + com.tencent.mm.app.z.f51272c + " context:" + Mars2.getContext().getNativeHandle(), null);
        if (((AppManager) Mars2.getContext().getManager(AppManager.class)) == null) {
            AppManager appManager = new AppManager(Mars2.getContext());
            Mars2.getContext().addManager(AppManager.class, appManager);
            appManager.setCallback(new AppManagerCallback(a3.f181960a));
        }
        StnManager stnManager = new StnManager(Mars2.getContext());
        Mars2.getContext().addManager(StnManager.class, stnManager);
        stnManager.setCallback(new StnManagerCallback());
        MMStnManager mMStnManager = new MMStnManager(Mars2.getContext());
        Mars2.getContext().addManager(MMStnManager.class, mMStnManager);
        mMStnManager.setCallback(new MMStnManagerCallback());
        if (((SdtManager) Mars2.getContext().getManager(SdtManager.class)) == null) {
            m2.j("MicroMsg.PushMarsOnSplashService", "mars2 add sdt manager", null);
            SdtManager sdtManager = new SdtManager(Mars2.getContext());
            Mars2.getContext().addManager(SdtManager.class, sdtManager);
            sdtManager.setCallback(new SdtManagerCallback());
        }
        if (((MMSdtManager) Mars2.getContext().getManager(MMSdtManager.class)) == null) {
            m2.j("MicroMsg.PushMarsOnSplashService", "mars2 add mmsdt manager", null);
            MMSdtManager mMSdtManager = new MMSdtManager(Mars2.getContext());
            Mars2.getContext().addManager(MMSdtManager.class, mMSdtManager);
            mMSdtManager.setCallback(new MMSdtManagerCallback());
        }
        SmcManager smcManager = new SmcManager(Mars2.getContext());
        Mars2.getContext().addManager(SmcManager.class, smcManager);
        SmcManagerCallbackWithPush smcManagerCallbackWithPush = new SmcManagerCallbackWithPush(a3.f181960a);
        smcManagerCallbackWithPush.setKvReportNotify(new com.tencent.mm.plugin.report.service.b());
        smcManager.setCallback(smcManagerCallbackWithPush);
        Mars2.getContext().addManager(MMDnsManager.class, new MMDnsManager(Mars2.getContext()));
        Mars.init(a3.f181960a, new q3(Looper.getMainLooper()));
        m2.j("MicroMsg.PushMarsOnSplashService", "mars2 end process:" + com.tencent.mm.app.z.f51272c + " context:" + Mars2.getContext().getNativeHandle(), null);
        IPxxLogic.setCallBack(new com.tencent.mm.network.u0());
        IPxxLogic.checkAndReportUploadTask();
        try {
            Mars.onCreate();
            if (a3.s()) {
                ((SmcManager) Mars2.getContext().getManager(SmcManager.class)).onCreate();
            }
        } catch (Throwable unused) {
            Mars.onCreate();
            if (a3.s()) {
                ((SmcManager) Mars2.getContext().getManager(SmcManager.class)).onCreate();
            }
        }
        ((SmcManager) Mars2.getContext().getManager(SmcManager.class)).SetDebugFlag(rl3.a.f346852a);
        m2.j("MicroMsg.PushMarsOnSplashService", "setupConfig", null);
        p1();
        boolean zL = qy1.d.g().l("clicfg_newdns_host_switch_android", true, true, true);
        ((AppManager) Mars2.getContext().getManager(AppManager.class)).SetConfigBooleanValue("NewDnsHostSwitch", zL);
        boolean zL2 = qy1.d.g().l("clicfg_handle_reqresp_in_worker_android", false, true, true);
        ((AppManager) Mars2.getContext().getManager(AppManager.class)).SetConfigBooleanValue("IsHandleReqRespBuffInWorker", zL2);
        ((AppManager) Mars2.getContext().getManager(AppManager.class)).SetConfigBooleanValue("NewDnsIpStrategySwitch", qy1.d.g().l("clicfg_newdns_ipstrategy_switch_android", true, true, true));
        m2.j("MicroMsg.PushMarsOnSplashService", "clicfg_newdns_host_switch_android:" + zL + " clicfg_handle_reqresp_in_worker_android:" + zL2, null);
        ((AppManager) Mars2.getContext().getManager(AppManager.class)).SetConfigBooleanValue("IsUseThreadPool", qy1.d.g().l("clicfg_thread_pool_switch_android", false, true, true));
        ((AppManager) Mars2.getContext().getManager(AppManager.class)).SetConfigIntValue("ThreadPoolMaxSize", qy1.d.g().i("clicfg_thread_pool_max_size_android", 50, true, true));
        ((AppManager) Mars2.getContext().getManager(AppManager.class)).SetConfigIntValue("ThreadPoolKeepAliveTime", qy1.d.g().i("clicfg_thread_pool_keep_alive_time_android", 300000, true, true));
        eo.d0.o("MMProtocalJni");
        n7.b(-1);
    }

    @Override // com.tencent.mm.plugin.zero.t0
    public void p1() {
        m2.j("MicroMsg.PushMarsOnSplashService", "refreshConfig", null);
        this.f375201d = k1.f375196a.a("StnCallBack");
        Iterator it = k1.f375197b.entrySet().iterator();
        while (it.hasNext()) {
            String str = (String) ((Map.Entry) it.next()).getKey();
            if (!kotlin.jvm.internal.o.b(str, "StnCallBack")) {
                ((AppManager) Mars2.getContext().getManager(AppManager.class)).SetConfigIntValue(str, k1.f375196a.a(str));
            }
        }
        ((AppManager) Mars2.getContext().getManager(AppManager.class)).SetConfigBooleanValue("NoRetryPkgFail", qy1.d.g().l("clicfg_no_retry_mmpkg_fail_android", false, true, true));
        boolean zL = qy1.d.g().l("clicfg_no_retry_sever_fai_android", false, true, true);
        ((AppManager) Mars2.getContext().getManager(AppManager.class)).SetConfigBooleanValue("NoRetryServerFail", zL);
        boolean zL2 = qy1.d.g().l("clicfg_no_retry_errcode_android", true, true, true);
        ((AppManager) Mars2.getContext().getManager(AppManager.class)).SetConfigBooleanValue("NoRetryErrCode", zL2);
        m2.j("MicroMsg.PushMarsOnSplashService", "noRetryMMPkgFail:%b noRetryServerFail:%b noRetryErrCode:%b", Boolean.valueOf(zL), Boolean.valueOf(zL), Boolean.valueOf(zL2));
        com.tencent.mm.modelbase.a.b();
        SmcConfig.INSTANCE.updateConfig();
    }
}
