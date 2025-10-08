package um3;

import android.os.Bundle;
import android.util.Base64;
import com.tencent.mm.plugin.rtos.ui.RtosWatchLoginUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import rg0.j1;
import wq4.ko3;
import wq4.y73;

/* loaded from: classes8.dex */
public final class n implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RtosWatchLoginUI f374371d;

    public n(RtosWatchLoginUI rtosWatchLoginUI) {
        this.f374371d = rtosWatchLoginUI;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        com.tencent.mm.protobuf.g gVar = null;
        String string = bundle != null ? bundle.getString("licence") : null;
        String string2 = bundle != null ? bundle.getString(TPDownloadProxyEnum.USER_DEVICE_ID) : null;
        boolean zK0 = x8.K0(string);
        RtosWatchLoginUI rtosWatchLoginUI = this.f374371d;
        if (zK0) {
            m2.s("MicroMsg.Rtos.RtosWatchLoginUI", "get licence fail.", null);
            rtosWatchLoginUI.f149272z = 3;
            rtosWatchLoginUI.Q6(3);
            return;
        }
        int i16 = RtosWatchLoginUI.f149253J;
        rtosWatchLoginUI.getClass();
        if (v9.f182561c) {
            m2.j("MicroMsg.Rtos.RtosWatchLoginUI", "getOAuthTicket deviceId:%s json:%s", string2, string);
        } else {
            m2.j("MicroMsg.Rtos.RtosWatchLoginUI", "getOAuthTicket deviceId:%s json:%s", string2, x8.G1(string));
        }
        try {
            lf0.g gVar2 = new lf0.g(string);
            int iOptInt = gVar2.optInt("product_id", 0);
            int iOptInt2 = gVar2.optInt("key_version", 0);
            String strOptString = gVar2.optString("device_sn", "");
            kotlin.jvm.internal.o.f(strOptString, "optString(...)");
            String strOptString2 = gVar2.optString("device_signature", "");
            kotlin.jvm.internal.o.f(strOptString2, "optString(...)");
            if (x8.K0(string2)) {
                rtosWatchLoginUI.f149272z = 4;
                rtosWatchLoginUI.Q6(4);
                return;
            }
            if (j1.d().f66669d == null) {
                m2.s("MicroMsg.Rtos.RtosWatchLoginUI", "dispatcher null", null);
                rtosWatchLoginUI.f149272z = 6;
                rtosWatchLoginUI.Q6(6);
                return;
            }
            pm3.d dVar = new pm3.d();
            kotlin.jvm.internal.o.d(string2);
            m2.j(dVar.f328898d, "setAuthInfo productId:" + iOptInt + " deviceSn:" + strOptString + " deviceId:" + string2 + " deviceSignature:" + strOptString2, null);
            com.tencent.mm.modelbase.o oVar = dVar.f328900f;
            y73 y73Var = (y73) (oVar != null ? oVar.f66620a.f66594a : null);
            if (y73Var != null) {
                ko3 ko3Var = new ko3();
                ko3Var.f403311g = iOptInt2;
                try {
                    gVar = new com.tencent.mm.protobuf.g(Base64.decode(strOptString2, 0));
                } catch (IllegalArgumentException unused) {
                }
                ko3Var.f403310f = gVar;
                ko3Var.f403309e = strOptString;
                ko3Var.f403308d = iOptInt;
                y73Var.f414976d = ko3Var;
                int length = string2.length();
                int i17 = length / 2;
                byte[] bArr = new byte[i17];
                for (int i18 = 0; i18 < length; i18 += 2) {
                    bArr[i18 / 2] = (byte) ((Character.digit(string2.charAt(i18), 16) << 4) + Character.digit(string2.charAt(i18 + 1), 16));
                }
                y73Var.f414977e = new com.tencent.mm.protobuf.g(bArr, 0, i17);
            }
            j1.n().f345592b.g(dVar);
        } catch (Exception unused2) {
            rtosWatchLoginUI.f149272z = 5;
            rtosWatchLoginUI.Q6(5);
        }
    }
}
