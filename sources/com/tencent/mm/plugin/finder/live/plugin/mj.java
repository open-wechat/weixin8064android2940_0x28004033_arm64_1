package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;

/* loaded from: classes3.dex */
public final class mj implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rk f107447d;

    public mj(rk rkVar) {
        this.f107447d = rkVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        zd2.j2 j2Var = (zd2.j2) obj;
        if (j2Var == null) {
            return;
        }
        rk rkVar = this.f107447d;
        String str = j2Var.f443854d;
        if (rkVar.B1(str, null)) {
            aj0.b bVar = aj0.b.T1;
            Bundle bundle = new Bundle();
            bundle.putString("PARAM_FINDER_LIVE_GIFT_ID", str);
            bundle.putSerializable("PARAM_FINDER_LIVE_SEND_GIFT_DATA", j2Var);
            rkVar.f108124p.statusChange(bVar, bundle);
        }
    }
}
