package xk4;

import com.tencent.mm.autogen.events.ScanQrcodeExtDeviceLoginEvent;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.modelbase.r0;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.ys;
import nt0.ac;
import yy0.j1;

/* loaded from: classes9.dex */
public class w implements ac {
    @Override // nt0.ac
    public void D0(p0 p0Var) {
        String str = (String) da.c(j1.g(p0Var.f66635a.f395287h), "sysmsg", null).get(".sysmsg.pushloginurl.url");
        if (x8.K0(str)) {
            m2.e("MicroMsg.SubCoreWebWX.pushloginurl", "pushloginurl is null", null);
        }
        ScanQrcodeExtDeviceLoginEvent scanQrcodeExtDeviceLoginEvent = new ScanQrcodeExtDeviceLoginEvent();
        ys ysVar = scanQrcodeExtDeviceLoginEvent.f52081g;
        ysVar.f214675a = str;
        ysVar.f214676b = 1;
        scanQrcodeExtDeviceLoginEvent.e();
        p0Var.f66635a.f395293q = null;
    }

    @Override // nt0.ac
    public void U0(r0 r0Var) {
    }
}
