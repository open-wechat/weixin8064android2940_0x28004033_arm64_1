package com.tencent.mm.plugin.appbrand.device_discovery.bluetooth;

import com.tencent.mm.ipcinvoker.type.IPCInteger;

/* loaded from: classes8.dex */
public final class w extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f73543d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(di5.l lVar) {
        super(1);
        this.f73543d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        o1 o1Var;
        IPCInteger flattenValHolder = (IPCInteger) obj;
        kotlin.jvm.internal.o.g(flattenValHolder, "flattenValHolder");
        int i16 = flattenValHolder.f64404d;
        p21.a.f323746a.a("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "getRunningStateAsync, flattenVal: " + i16);
        o1.f73512e.getClass();
        o1[] o1VarArrValues = o1.values();
        int length = o1VarArrValues.length;
        int i17 = 0;
        while (true) {
            if (i17 >= length) {
                o1Var = null;
                break;
            }
            o1Var = o1VarArrValues[i17];
            if (i16 == o1Var.f73518d) {
                break;
            }
            i17++;
        }
        if (o1Var == null) {
            o1Var = o1.f73516i;
        }
        this.f73543d.invoke(o1Var);
        return oh5.f0.f319900a;
    }
}
