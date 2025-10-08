package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class sg0 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ ug0 f108276d;

    /* renamed from: e */
    public final /* synthetic */ ViewGroup f108277e;

    public sg0(ug0 ug0Var, ViewGroup viewGroup) {
        this.f108276d = ug0Var;
        this.f108277e = viewGroup;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        String str = (String) obj;
        if (str == null || str.length() == 0) {
            return;
        }
        md2.k4 k4Var = md2.k4.f304092a;
        ug0 ug0Var = this.f108276d;
        boolean zH2 = k4Var.h2(ug0Var.S0());
        String str2 = ug0Var.f108547q;
        if (!zH2) {
            com.tencent.mm.sdk.platformtools.m2.j(str2, "visitor songList closed songName: " + str, null);
            ViewGroup viewGroup = this.f108277e;
            tw4.u7.g(viewGroup.getContext(), viewGroup.getContext().getResources().getString(R.string.ef3));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(str2, "visitor openSongList songName: " + str, null);
        if (qb2.nc.f334689e || !k4Var.h2(ug0Var.S0())) {
            return;
        }
        ug0Var.K0(0);
        p62.hb hbVar = ug0Var.f108548r;
        if (hbVar != null) {
            ((p62.x8) hbVar).c();
        }
    }
}
