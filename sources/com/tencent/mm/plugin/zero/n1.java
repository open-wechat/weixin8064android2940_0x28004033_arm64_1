package com.tencent.mm.plugin.zero;

import android.content.Context;
import com.tencent.mars.Mars;
import com.tencent.mars.Mars2;
import com.tencent.mars.app.AppManager;
import com.tencent.mars.mm.AppManagerCallback;
import com.tencent.mars.sdt.MMSdtManager;
import com.tencent.mars.sdt.MMSdtManagerCallback;
import com.tencent.mars.sdt.SdtLogic;
import com.tencent.mars.sdt.SdtManager;
import com.tencent.mars.sdt.SdtManagerCallback;
import com.tencent.mm.autogen.events.CoreAccountInitializationNotifiedEvent;
import com.tencent.mm.booter.NotifyReceiver;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.stubs.logger.Log;
import rg0.z1;

@cv4.b
/* loaded from: classes11.dex */
public class n1 extends bv4.w implements co4.v {

    /* renamed from: g */
    public static final int[] f178448g = {6, 6, 0, 1, 2, 3, 4, 5};

    /* renamed from: d */
    public final a f178449d = new a();

    /* renamed from: e */
    public final l1 f178450e = new l1();

    /* renamed from: f */
    public final k1 f178451f = new k1();

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        new CoreAccountInitializationNotifiedEvent().e();
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        boolean z16;
        tg0.a.a("configure [%s], setup broken library handler...", this);
        Log.setLogger(new g1(this));
        d65.b.f208441a = new h1(this);
        if (a3.q()) {
            tg0.a.a("configure [%s], for process[%s]...", this, com.tencent.mm.app.z.f51272c);
            wg0.f fVar = new wg0.f(this.f178449d);
            rg0.j1.i();
            rg0.j1.o().f345598a.a(eo4.e.class, fVar);
            tg0.a.a("configure [%s], make worker core...", this);
            rg0.j1 j1VarI = rg0.j1.i();
            if (!j1VarI.f345523k) {
                j1VarI.f345516d = new rg0.b0();
                j1VarI.f345517e = new rg0.m(tg0.g.f364319g);
                j1VarI.f345518f = new rg0.y(j1VarI.f345520h, j1VarI.f345521i);
                j1VarI.f345523k = true;
            }
            synchronized (vn.w0.f384972v) {
                z16 = vn.w0.f384974x;
            }
            if (z16) {
                boolean z17 = x8.f182599a;
                m2.s("MMKernel.CoreAccount", "[!] makeLastLoginInvalid called since %s, stack: %s", "migrated to a new device", new c4());
                rg0.l.b(rg0.m.f345538u, 0);
            }
            NotifyReceiver.c();
            rg0.j1 j1VarI2 = rg0.j1.i();
            e1 e1Var = new e1(this);
            z1 z1Var = j1VarI2.f345513a;
            z1Var.a(z1Var.f345606g, e1Var);
            rg0.j1.i();
            f65.j jVar = new f65.j(new ma5.e(rg0.j1.e().d()), "WeChat.WORKER");
            ma5.j.f303716a = jVar;
            f65.i.c("WeChat.WORKER", jVar);
        }
        if (v55.u0.a(a3.f181960a).endsWith(":push")) {
            Mars.loadDependentLibrariesForNetwork();
            m2.j("MicroMsg.FeatureZeroService", "mars2 start process:%s context:%d", com.tencent.mm.app.z.f51272c, Long.valueOf(Mars2.getContext().getNativeHandle()));
            AppManager appManager = new AppManager(Mars2.getContext());
            Mars2.getContext().addManager(AppManager.class, appManager);
            appManager.setCallback(new AppManagerCallback(a3.f181960a));
            m2.j("MicroMsg.FeatureZeroService", "mars2 start process:%s context:%d", com.tencent.mm.app.z.f51272c, Long.valueOf(Mars2.getContext().getNativeHandle()));
            SdtManager sdtManager = new SdtManager(Mars2.getContext());
            Mars2.getContext().addManager(SdtManager.class, sdtManager);
            sdtManager.setCallback(new SdtManagerCallback());
            MMSdtManager mMSdtManager = new MMSdtManager(Mars2.getContext());
            Mars2.getContext().addManager(MMSdtManager.class, mMSdtManager);
            mMSdtManager.setCallback(new MMSdtManagerCallback());
            SdtLogic.setHttpNetcheckCGI("/mmnetcheck");
        }
        if (a3.q()) {
            NotifyReceiver.d();
        }
        com.tencent.mm.graphics.e.k(new f1(this));
    }
}
