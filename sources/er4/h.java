package er4;

import com.tencent.mars.Mars;
import com.tencent.mars.Mars2;
import com.tencent.mars.app.AppManager;
import com.tencent.mars.mm.MMStnManager;
import com.tencent.mars.sdt.MMSdtManager;
import com.tencent.mars.sdt.SdtManager;
import com.tencent.mars.stn.StnManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.q3;
import dr4.r;
import eo.d0;

/* loaded from: classes11.dex */
public final class h {

    /* renamed from: a */
    public static final h f223304a = new h();

    /* renamed from: b */
    public static volatile boolean f223305b;

    public final synchronized void a() {
        if (f223305b) {
            return;
        }
        f223305b = true;
        d0.o("MMProtocalJni");
        d0.o("wechatbase");
        d0.o("wechatnetwork");
        if (((AppManager) Mars2.getContext().getManager(AppManager.class)) == null) {
            AppManager appManager = new AppManager(Mars2.getContext());
            Mars2.getContext().addManager(AppManager.class, appManager);
            appManager.setCallback(new a(a3.f181960a));
        }
        StnManager stnManager = new StnManager(Mars2.getContext());
        Mars2.getContext().addManager(StnManager.class, stnManager);
        stnManager.setCallback(new k());
        MMStnManager mMStnManager = new MMStnManager(Mars2.getContext());
        Mars2.getContext().addManager(MMStnManager.class, mMStnManager);
        mMStnManager.setCallback(new c());
        if (((SdtManager) Mars2.getContext().getManager(SdtManager.class)) == null) {
            SdtManager sdtManager = new SdtManager(Mars2.getContext());
            Mars2.getContext().addManager(SdtManager.class, sdtManager);
            sdtManager.setCallback(new i());
        }
        if (((MMSdtManager) Mars2.getContext().getManager(MMSdtManager.class)) == null) {
            MMSdtManager mMSdtManager = new MMSdtManager(Mars2.getContext());
            Mars2.getContext().addManager(MMSdtManager.class, mMSdtManager);
            mMSdtManager.setCallback(new b());
        }
        Mars.init(a3.f181960a, new q3(r.a().getLooper()));
        Mars.onCreate();
    }
}
