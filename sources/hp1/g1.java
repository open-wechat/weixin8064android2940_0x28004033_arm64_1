package hp1;

import android.os.Bundle;
import com.tencent.mm.plugin.collect.ui.CollectMainUI;
import wq4.rt;

/* loaded from: classes10.dex */
public class g1 implements ep1.u0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CollectMainUI f263926a;

    public g1(CollectMainUI collectMainUI) {
        this.f263926a = collectMainUI;
    }

    public void a(boolean z16, rt rtVar) {
        int i16 = 2;
        Object[] objArr = new Object[2];
        objArr[0] = Boolean.valueOf(z16);
        objArr[1] = rtVar == null ? "null" : Integer.valueOf(rtVar.f409253d);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CollectMainUI", "get from cgi: %s resp.retcode: %s", objArr);
        if (z16) {
            CollectMainUI collectMainUI = this.f263926a;
            if (rtVar != null && rtVar.f409253d == 416) {
                collectMainUI.f90989v.setVisibility(4);
                Bundle bundle = new Bundle();
                bundle.putString("realname_verify_process_jump_activity", ".ui.CollectMainUI");
                bundle.putString("realname_verify_process_jump_plugin", "collect");
                qf4.q.d(this.f263926a, rtVar.f409253d, rtVar.f409254e, bundle, true, new f1(this), null, 1010, 2);
                return;
            }
            collectMainUI.k7();
            collectMainUI.f90989v.setVisibility(0);
            collectMainUI.M = rtVar.f409255f;
            int i17 = rtVar.f409256g;
            if (i17 == 0) {
                i16 = 0;
            } else if (i17 == 1) {
                i16 = 1;
            } else if (i17 != 2) {
                i16 = 3;
            }
            collectMainUI.R = i16;
            collectMainUI.N = rtVar.f409257h;
            collectMainUI.f90984s1 = rtVar.f409262p;
            collectMainUI.f90986t1 = rtVar.f409263q;
            CollectMainUI.R6(collectMainUI, rtVar.f409259m);
            collectMainUI.d7(rtVar.f409258i);
            collectMainUI.A1 = rtVar.f409264r;
            collectMainUI.B1 = rtVar.f409265s;
            collectMainUI.G1 = rtVar.f409267u;
            collectMainUI.N1 = rtVar.f409266t == 0;
            rg0.j1.i();
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WALLET_COLLECT_BUSITYPE_INT_SYNC, Integer.valueOf(collectMainUI.f90980q1));
            rg0.j1.i();
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WALLET_COLLECT_BUSIURL_STRING_SYNC, collectMainUI.f90982r1);
            collectMainUI.g7();
        }
    }
}
