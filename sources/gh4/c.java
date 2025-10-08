package gh4;

import com.tencent.mm.autogen.events.WearHardDeviceEvent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public abstract class c extends d {
    @Override // gh4.d
    public void a() {
        if (!com.tencent.mm.plugin.wear.model.g.fa().d()) {
            m2.j("MicroMsg.WearBaseSendTask", "can not send message to wear", null);
            return;
        }
        WearHardDeviceEvent wearHardDeviceEvent = new WearHardDeviceEvent();
        wearHardDeviceEvent.f52324g.f213227a = 11;
        wearHardDeviceEvent.e();
        c();
    }

    public abstract void c();
}
