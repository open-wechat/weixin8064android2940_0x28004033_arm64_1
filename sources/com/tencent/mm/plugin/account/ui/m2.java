package com.tencent.mm.plugin.account.ui;

import android.os.Bundle;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class m2 implements com.tencent.mm.ui.mmfb.sdk.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long[] f69689a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n2 f69690b;

    public m2(n2 n2Var, long[] jArr) {
        this.f69690b = n2Var;
        this.f69689a = jArr;
    }

    @Override // com.tencent.mm.ui.mmfb.sdk.k
    public void b(Bundle bundle) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.InviteFacebookFriendsUI", "fbinvite oncomplete", null);
        ArrayList arrayList = new ArrayList();
        long[] jArr = this.f69689a;
        arrayList.add(new lv0.p(33, Integer.toString(jArr.length)));
        ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new lv0.q(arrayList));
        for (long j16 : jArr) {
            rz0.u0 u0Var = new rz0.u0();
            u0Var.f351020a = Long.toString(j16);
            u0Var.f351021b = 5;
            u0Var.f351022c = (int) com.tencent.mm.sdk.platformtools.x8.i1();
            nz0.k.ma().q0(u0Var);
        }
        tw4.e1.j(this.f69690b.f69710d, R.string.c8l, R.string.f46545yv, R.string.f46580zu, R.string.f46474wx, new k2(this), new l2(this));
    }

    @Override // com.tencent.mm.ui.mmfb.sdk.k
    public void c(com.tencent.mm.ui.mmfb.sdk.h hVar) {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.InviteFacebookFriendsUI", "fbinvite error", null);
    }

    @Override // com.tencent.mm.ui.mmfb.sdk.k
    public void d(com.tencent.mm.ui.mmfb.sdk.n nVar) {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.InviteFacebookFriendsUI", "fbinvite error", null);
    }

    @Override // com.tencent.mm.ui.mmfb.sdk.k
    public void onCancel() {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.InviteFacebookFriendsUI", "fbinvite cancle", null);
    }
}
