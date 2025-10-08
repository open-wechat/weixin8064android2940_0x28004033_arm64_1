package com.tencent.mm.plugin.appbrand.backgroundrunning;

import com.tencent.mm.sdk.platformtools.l5;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class z0 implements l5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b1 f72586a;

    public z0(b1 b1Var) {
        this.f72586a = b1Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.l5
    public void a(int i16) {
        if (i16 == 1 || i16 == 2) {
            m2.j("MicroMsg.MMBackgroundRunningManagerService", "onPhoneCall, kill voip, state:%s", Integer.valueOf(i16));
            this.f72586a.aa();
        }
    }
}
