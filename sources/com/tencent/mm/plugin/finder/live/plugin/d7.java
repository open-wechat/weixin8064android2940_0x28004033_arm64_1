package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import com.tencent.mm.R;
import wq4.ty1;

/* loaded from: classes3.dex */
public final class d7 implements i62.c0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q7 f106344a;

    public d7(q7 q7Var) {
        this.f106344a = q7Var;
    }

    @Override // i62.c0
    public void a(int i16, int i17, String str, ty1 resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        q7 q7Var = this.f106344a;
        com.tencent.mm.sdk.platformtools.m2.j(q7Var.f107933q, "launchRandomMatch: errType=" + i16 + ", errCode=" + i17 + ", errMsg=" + str, null);
        q7Var.R = false;
        if (i16 != 0 || i17 != 0) {
            tw4.u7.makeText(q7Var.f3734d.getContext(), q7Var.f3734d.getContext().getString(R.string.dnm), 0).show();
            return;
        }
        aj0.c cVar = q7Var.f107932p;
        aj0.b bVar = aj0.b.K3;
        Bundle bundle = new Bundle();
        bundle.putByteArray("PARAM_FINDER_LIVE_RANDOM_MATCH_LINK_MIC_CONTACT_LIST", resp.toByteArray());
        cVar.statusChange(bVar, bundle);
        ah0.v.V(new c7(q7Var));
    }
}
