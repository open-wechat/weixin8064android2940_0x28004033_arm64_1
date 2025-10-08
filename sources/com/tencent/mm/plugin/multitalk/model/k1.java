package com.tencent.mm.plugin.multitalk.model;

import android.view.KeyEvent;
import com.tencent.mm.ui.tools.ob;

/* loaded from: classes13.dex */
public class k1 implements ob {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v0 f141225a;

    public k1(v0 v0Var) {
        this.f141225a = v0Var;
    }

    @Override // com.tencent.mm.ui.tools.ob
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (!(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_voip_quick_mute_visible_to_all, 0) == 1)) {
            return false;
        }
        v0 v0Var = this.f141225a;
        if (!v0Var.S.f14646b) {
            return false;
        }
        if (i16 != 25 && i16 != 24) {
            return false;
        }
        if (v0Var.f141351d) {
            v0Var.X();
        }
        return true;
    }
}
