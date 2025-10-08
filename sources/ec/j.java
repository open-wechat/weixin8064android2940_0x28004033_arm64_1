package ec;

import bv4.n0;
import com.tencent.kinda.framework.boot.KindaApp;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.mm.app.x;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes10.dex */
public class j implements Runnable {
    public j(k kVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (((vg0.c) j1.p().a()).a() && ((mq4.p) n0.c(mq4.p.class)).isKindaEnabled()) {
                ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
                iTransmitKvDataCreate.putString("foreground", "" + x.INSTANCE.f51246n);
                iTransmitKvDataCreate.putString("emulator", "1");
                KindaApp.appKinda().applicationWillTerminate(iTransmitKvDataCreate);
            }
        } catch (Exception | UnsatisfiedLinkError e16) {
            m2.n("MicroMsg.KindaAppStatusCallback", e16, "", new Object[0]);
        }
    }
}
