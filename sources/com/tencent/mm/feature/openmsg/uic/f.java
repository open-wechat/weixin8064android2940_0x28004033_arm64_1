package com.tencent.mm.feature.openmsg.uic;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class f extends r60.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f63387a;

    public f(h hVar) {
        this.f63387a = hVar;
    }

    @Override // j11.z0
    public void f() {
        m2.j("MicroMsg.OpenMsgByAppBrandClickForOpenMaterialUIC", "onStartAppBrandUI", null);
        this.f63387a.getActivity().finish();
    }
}
