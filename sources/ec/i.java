package ec;

import bv4.n0;
import com.tencent.kinda.framework.boot.KindaApp;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.mm.app.x;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import rg0.j1;

/* loaded from: classes10.dex */
public class i implements Runnable {
    public i(k kVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (((vg0.c) j1.p().a()).a() && ((mq4.p) n0.c(mq4.p.class)).isKindaEnabled()) {
                ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
                StringBuilder sb6 = new StringBuilder("");
                sb6.append(x.INSTANCE.f51246n ? 1 : 0);
                iTransmitKvDataCreate.putString("foreground", sb6.toString());
                iTransmitKvDataCreate.putString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "lowMemory");
                KindaApp.appKinda().applicationReceiveMemoryWarning(iTransmitKvDataCreate);
            }
        } catch (Exception | UnsatisfiedLinkError e16) {
            m2.n("MicroMsg.KindaAppStatusCallback", e16, "", new Object[0]);
        }
    }
}
