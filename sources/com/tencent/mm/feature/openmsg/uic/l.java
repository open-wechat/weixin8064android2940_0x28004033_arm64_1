package com.tencent.mm.feature.openmsg.uic;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class l extends r60.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f63400a;

    public l(n nVar) {
        this.f63400a = nVar;
    }

    @Override // j11.z0
    public void f() {
        m2.j("MicroMsg.OpenMsgByAppBrandClickUIC", "onStartAppBrandUI", null);
        this.f63400a.getActivity().finish();
    }
}
