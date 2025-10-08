package com.tencent.mm.plugin.finder.live.viewmodel;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import qb2.nc;

/* loaded from: classes.dex */
public final class k3 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l3 f110732a;

    public k3(l3 l3Var) {
        this.f110732a = l3Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        LiveMutableData liveMutableData;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        l3 l3Var = this.f110732a;
        if (i16 == 0 && fVar.f66521b == 0) {
            Context context = l3Var.f111732d;
            tw4.u7.h(context, context.getString(R.string.djw));
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_ACCOUNT_LIVE_VISITOR_HONOR_RANK_SWITCH_ENABLE_BOOLEAN_SYNC, Boolean.TRUE);
            nc ncVar = nc.f334681a;
            LiveRoomControllerStore liveRoomControllerStore = nc.F;
            y62.t7 t7Var = liveRoomControllerStore != null ? (y62.t7) liveRoomControllerStore.controller(y62.t7.class) : null;
            if (t7Var != null) {
                t7Var.f431765n = l3Var.f110760h;
            }
            zd2.v6 v6Var = (zd2.v6) ncVar.i(zd2.v6.class);
            if (v6Var != null && (liveMutableData = v6Var.f444274g) != null) {
                liveMutableData.postValue(new zd2.s6(true, null, 2, null));
            }
        }
        l3Var.a();
        return oh5.f0.f319900a;
    }
}
