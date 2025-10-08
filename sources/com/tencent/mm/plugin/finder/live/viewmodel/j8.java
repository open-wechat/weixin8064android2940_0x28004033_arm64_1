package com.tencent.mm.plugin.finder.live.viewmodel;

import com.tencent.mm.ui.widget.MMSwitchBtn;

/* loaded from: classes.dex */
public final class j8 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f110714a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l8 f110715b;

    public j8(boolean z16, l8 l8Var) {
        this.f110714a = z16;
        this.f110715b = l8Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        l8 l8Var = this.f110715b;
        ah0.v.V(new i8(l8Var));
        int i16 = fVar.f66520a;
        boolean z16 = this.f110714a;
        if (i16 == 0 && fVar.f66521b == 0) {
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_ACCOUNT_LIVE_VISITOR_HONOR_RANK_SWITCH_ENABLE_BOOLEAN_SYNC, Boolean.valueOf(z16));
        } else {
            MMSwitchBtn mMSwitchBtn = l8Var.f110775f;
            if (mMSwitchBtn != null) {
                mMSwitchBtn.setCheck(!z16);
            }
        }
        return oh5.f0.f319900a;
    }
}
