package com.tencent.mm.plugin.appbrand;

import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;

/* loaded from: classes6.dex */
public final class qd extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sd f82651d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qd(sd sdVar) {
        super(0);
        this.f82651d = sdVar;
    }

    @Override // di5.a
    public Object invoke() {
        sd sdVar = this.f82651d;
        boolean z16 = false;
        ICommLibReader iCommLibReaderL2 = sdVar.f83442a.l2(false);
        if (iCommLibReaderL2 != null && !sdVar.f83442a.L1()) {
            boolean z17 = Boolean.parseBoolean(iCommLibReaderL2.Uc("earlyDispatchSubPkgReady"));
            pd pdVar = pd.f82224d;
            if (z17 && ((Boolean) pdVar.invoke()).booleanValue()) {
                z16 = true;
            }
        }
        return Boolean.valueOf(z16);
    }
}
