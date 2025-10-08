package com.tencent.mm.feature.performance;

import com.tencent.mm.ipcinvoker.type.IPCLong;

/* loaded from: classes6.dex */
public class s2 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        long j16 = ((IPCLong) obj).f64405d;
        boolean z16 = nl.w.f312609a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NotifyPowerInspector", "noteLightPushTimeDelegate: " + j16, null);
        nl.w.f312611c = nl.w.f312611c + j16;
    }
}
