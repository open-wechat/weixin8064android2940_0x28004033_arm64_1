package qw4;

import com.tencent.mm.plugin.appbrand.service.l4;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.k8;
import r53.i3;
import rg0.j1;

@cv4.b
/* loaded from: classes7.dex */
public class j extends bv4.w implements l4 {
    public boolean aa() {
        k8 k8VarKa = ((u1) ((i3) j1.s(i3.class))).Ka();
        if (k8VarKa == null) {
            m2.j("MicroMsg.AppBrandNotifyMsgService", "get info storage fail", null);
            return false;
        }
        int iD9 = k8VarKa.d9("appbrand_notify_message");
        m2.j("MicroMsg.AppBrandNotifyMsgService", "conversation count: %d", Integer.valueOf(iD9));
        if (iD9 <= 1) {
            return false;
        }
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_android_appbrand_notify_msg_enable, false);
        m2.j("MicroMsg.AppBrandNotifyMsgService", "showNotifyMsgPreference, isABtestEnable: %b", Boolean.valueOf(zNa));
        return zNa;
    }
}
