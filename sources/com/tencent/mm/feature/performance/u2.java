package com.tencent.mm.feature.performance;

import com.tencent.mm.ipcinvoker.type.IPCInteger;

/* loaded from: classes9.dex */
public class u2 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        int i16 = ((IPCInteger) obj).f64404d;
        boolean z16 = nl.w.f312609a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NotifyPowerInspector", "pushNotifyDelegate: func=" + i16, null);
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            nl.y yVar = nl.w.f312612d;
            if (yVar.b() || !nl.w.f312610b) {
                yVar.c(String.valueOf(i16));
            }
        }
    }
}
