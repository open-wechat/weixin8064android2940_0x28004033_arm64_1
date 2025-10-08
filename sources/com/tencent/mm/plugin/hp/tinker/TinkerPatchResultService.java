package com.tencent.mm.plugin.hp.tinker;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.Display;
import com.tencent.matrix.lifecycle.supervisor.AppUIForegroundOwner;
import com.tencent.mm.autogen.events.VoipEvent;
import com.tencent.mm.repairer.config.global.RepairerConfigTinkerSuicideDisableV2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tinker.lib.service.DefaultTinkerResultService;
import dv0.g1;
import gp.b;
import ky2.r;
import ky2.t;
import ky2.u;
import pg5.a;
import qp4.p;
import qy1.d;
import ur.b1;

/* loaded from: classes9.dex */
public class TinkerPatchResultService extends DefaultTinkerResultService {

    /* renamed from: d */
    public static a f133934d;

    /* renamed from: e */
    public static volatile boolean f133935e;

    /* renamed from: f */
    public static final String[] f133936f = {"com.tencent.mm.plugin.base.stub.WXPayEntryActivity", "com.tencent.mm.plugin.wallet_index.ui.OrderHandlerUI", "com.tencent.mm.plugin.wallet_index.ui.WalletBrandUI"};

    /* renamed from: g */
    public static boolean f133937g = false;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public static int e() {
        boolean zH = h(a3.f181960a);
        VoipEvent voipEvent = new VoipEvent();
        voipEvent.f52286g.f214525b = 2;
        voipEvent.e();
        boolean z16 = zH;
        if (voipEvent.f52287h.f214616b) {
            z16 = (zH ? 1 : 0) | 2;
        }
        boolean z17 = z16;
        if (b.H()) {
            z17 = (z16 ? 1 : 0) | 4;
        }
        ?? r06 = z17;
        if (g()) {
            r06 = (z17 ? 1 : 0) | 8;
        }
        if (r06 == 0) {
            f(true);
        } else {
            m2.s("Tinker.TinkerPatchResultService", "not hit condition, skip suicide this time. reason code: %d", Integer.valueOf((int) r06));
        }
        return r06;
    }

    public static void f(boolean z16) {
        Context context = a3.f181960a;
        if (f133937g) {
            boolean z17 = x8.f182599a;
            m2.s("Tinker.TinkerPatchResultService", "[+] do not call suicide more than one time @ %s", new c4());
        } else {
            f133937g = true;
            m2.j("Tinker.TinkerPatchResultService", "app is background now, i can kill quietly", null);
            m2.c();
            ((b1) p.f338844a).a(context, z16);
        }
    }

    public static boolean g() {
        try {
            String[] strArr = f133936f;
            for (int i16 = 0; i16 < 3; i16++) {
                String str = strArr[i16];
                if (t.f294571d.contains(str)) {
                    m2.s("Tinker.TinkerPatchResultService", "found activity '%s' belongs to pay routine.", str);
                    return true;
                }
            }
            return false;
        } catch (Throwable th6) {
            m2.n("Tinker.TinkerPatchResultService", th6, "fail to check if we're in pay routine.", new Object[0]);
            return false;
        }
    }

    public static boolean h(Context context) {
        try {
            for (Display display : ((DisplayManager) context.getApplicationContext().getSystemService("display")).getDisplays()) {
                if (display.getState() == 2) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th6) {
            m2.n("Tinker.TinkerPatchResultService", th6, "Fail to fetch status of displays.", new Object[0]);
            return false;
        }
    }

    public static void prepareSuicide() {
        if (d.g().c(new RepairerConfigTinkerSuicideDisableV2()) != 0) {
            m2.j("Tinker.TinkerPatchResultService", "Use tinker suicide strategy V1.", null);
            new g1(a3.f181960a, new r(), false);
            return;
        }
        m2.j("Tinker.TinkerPatchResultService", "Use tinker suicide strategy V2.", null);
        if (f133935e) {
            m2.j("Tinker.TinkerPatchResultService", "Skip waiting for suicide, it is already prepared.", null);
        } else {
            f133935e = true;
            AppUIForegroundOwner.INSTANCE.addLifecycleCallback(new u(null));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x00c0  */
    @Override // com.tencent.tinker.lib.service.DefaultTinkerResultService, com.tencent.tinker.lib.service.AbstractResultService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(ze5.a r14) {
        /*
            Method dump skipped, instructions count: 281
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.hp.tinker.TinkerPatchResultService.a(ze5.a):void");
    }
}
