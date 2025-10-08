package com.tencent.mm.plugin.appbrand.device_discovery.bluetooth;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.appbrand.k6;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n\u00a2\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lcom/tencent/mm/ipcinvoker/type/IPCBoolean;", "appIdHolder", "Lcom/tencent/mm/ipcinvoker/type/IPCString;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
final class x<InputType, ResultType> implements com.tencent.mm.ipcinvoker.k0 {

    /* renamed from: a */
    public static final x f73546a = new x();

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        IPCString iPCString = (IPCString) obj;
        String str = iPCString != null ? iPCString.f64406d : null;
        boolean z16 = false;
        if (str == null) {
            p21.a.f323746a.b("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "isInBackgroundTemporary, passedAppId is null");
            return new IPCBoolean(false);
        }
        k6 k6VarB = com.tencent.mm.plugin.appbrand.l.b(str);
        r11.h hVar = k6VarB != null ? k6VarB.M : null;
        if (hVar == null) {
            p21.a.f323746a.b("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "isInBackgroundTemporary, runningStateController is null");
            return new IPCBoolean(false);
        }
        if (r11.b.BACKGROUND == hVar.b() && !hVar.d()) {
            z16 = true;
        }
        p21.a.f323746a.a("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "isInBackgroundTemporary, isInBackgroundTemporary: " + z16);
        return new IPCBoolean(z16);
    }
}
