package com.tencent.mm.ui.chatting.component;

import android.os.Bundle;

/* loaded from: classes7.dex */
public final class af implements ox0.b2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ cf f186987a;

    public af(cf cfVar) {
        this.f186987a = cfVar;
    }

    @Override // ox0.b2
    public void a(Bundle bundle) {
        Integer numValueOf = bundle != null ? Integer.valueOf(bundle.getInt("result_key_action")) : null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenIMKefuComponent", "startConversation result action: %s", numValueOf);
        if (numValueOf != null && numValueOf.intValue() == 3) {
            this.f186987a.getClass();
            rd5.u0 u0Var = rd5.t0.f344539d;
            ze zeVar = ze.f188408d;
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(zeVar, 100L, false);
        }
    }
}
