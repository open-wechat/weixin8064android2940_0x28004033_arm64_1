package qv1;

import com.tencent.mm.autogen.events.WearHardDeviceEvent;
import com.tencent.mm.plugin.exdevice.model.p3;
import com.tencent.mm.plugin.exdevice.model.z1;
import com.tencent.mm.sdk.platformtools.m2;
import dl.j20;

/* loaded from: classes10.dex */
public class i0 implements z1 {

    /* renamed from: a */
    public final /* synthetic */ WearHardDeviceEvent f340447a;

    public i0(j0 j0Var, WearHardDeviceEvent wearHardDeviceEvent) {
        this.f340447a = wearHardDeviceEvent;
    }

    @Override // com.tencent.mm.plugin.exdevice.model.z1
    public void a(boolean z16) {
        WearHardDeviceEvent wearHardDeviceEvent = this.f340447a;
        if (z16) {
            p3.b(wearHardDeviceEvent.f52324g.f213229c, true);
            return;
        }
        j20 j20Var = wearHardDeviceEvent.f52324g;
        m2.e("WearHardDeviceListener", "GetBoundDeviceLogic Fail, deviceId=%s|deviceType=%s", j20Var.f213229c, j20Var.f213230d);
        p3.b(wearHardDeviceEvent.f52324g.f213229c, false);
    }
}
