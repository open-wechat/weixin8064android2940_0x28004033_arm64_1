package com.tencent.mm.plugin.appbrand.device_discovery.bluetooth;

import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.appbrand.k6;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u00020\u00062\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u00002*\u0010\u0005\u001a&\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00040\u0004 \u0001*\u0012\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n\u00a2\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/tencent/mm/ipcinvoker/type/IPCString;", "kotlin.jvm.PlatformType", "appIdHolder", "Lcom/tencent/mm/ipcinvoker/r;", "Lcom/tencent/mm/ipcinvoker/type/IPCInteger;", "callback", "Loh5/f0;", "invoke", "(Lcom/tencent/mm/ipcinvoker/type/IPCString;Lcom/tencent/mm/ipcinvoker/r;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final class v<InputType, ResultType> implements com.tencent.mm.ipcinvoker.j {

    /* renamed from: d, reason: collision with root package name */
    public static final v f73542d = new v();

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        o1 o1Var;
        IPCString iPCString = (IPCString) obj;
        String str = iPCString != null ? iPCString.f64406d : null;
        if (str == null) {
            p21.a.f323746a.b("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "getRunningStateAsync, passedAppId is null");
            n1 n1Var = o1.f73512e;
            rVar.a(new IPCInteger(3));
            return;
        }
        k6 k6VarB = com.tencent.mm.plugin.appbrand.l.b(str);
        r11.h hVar = k6VarB != null ? k6VarB.M : null;
        if (hVar == null) {
            p21.a.f323746a.b("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "getRunningStateAsync, runningStateController is null");
            n1 n1Var2 = o1.f73512e;
            rVar.a(new IPCInteger(3));
            return;
        }
        int iOrdinal = hVar.b().ordinal();
        if (iOrdinal == 0) {
            o1Var = o1.f73513f;
        } else if (iOrdinal == 1) {
            o1Var = o1.f73514g;
        } else if (iOrdinal == 2) {
            o1Var = o1.f73515h;
        } else {
            if (iOrdinal != 3) {
                throw new oh5.j();
            }
            o1Var = o1.f73516i;
        }
        p21.a.f323746a.a("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "getRunningStateAsync, runningState: " + o1Var);
        rVar.a(new IPCInteger(o1Var.f73518d));
    }
}
