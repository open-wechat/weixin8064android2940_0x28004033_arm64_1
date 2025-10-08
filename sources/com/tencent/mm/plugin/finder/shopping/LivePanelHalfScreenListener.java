package com.tencent.mm.plugin.finder.shopping;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.config.HeightInfo;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.view.k0;
import com.tencent.mm.sdk.platformtools.m2;
import d72.y;
import dz0.qa;
import f12.a1;
import h72.r;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import qb2.nc;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/finder/shopping/LivePanelHalfScreenListener;", "Lcom/tencent/mm/plugin/finder/shopping/MiniProgramHalfScreenStatusChangeListener;", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class LivePanelHalfScreenListener extends MiniProgramHalfScreenStatusChangeListener {

    /* renamed from: h */
    public final String f118832h;

    /* renamed from: i */
    public boolean f118833i;

    public LivePanelHalfScreenListener(k0 k0Var) {
        super(k0Var, true);
        this.f118832h = "LivePanelHalfScreenList";
    }

    @Override // com.tencent.mm.plugin.appbrand.config.WeAppHalfScreenStatusChangeListener
    public void d(boolean z16) {
        m2.j(this.f118832h, "onHalfScreenClose: " + z16, null);
        this.f118833i = z16;
        if (z16) {
            ((a1) ((qa) n0.c(qa.class))).Ra(this);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.config.WeAppHalfScreenStatusChangeListener
    public void e(boolean z16) {
        this.f118833i = z16;
        m2.j(this.f118832h, "onHalfScreenOpen: " + z16, null);
        if (z16) {
            ((a1) ((qa) n0.c(qa.class))).Ta(this);
        }
    }

    @Override // com.tencent.mm.plugin.finder.shopping.MiniProgramHalfScreenStatusChangeListener, com.tencent.mm.plugin.appbrand.config.WeAppHalfScreenStatusChangeListener
    public void h(HeightInfo info) {
        o.g(info, "info");
        super.h(info);
        m2.j(this.f118832h, "onHeightChanged: " + info + " isAnim: " + this.f118833i, null);
        boolean z16 = this.f118833i;
        int i16 = info.f72972e;
        if (z16) {
            ((a1) ((qa) n0.c(qa.class))).Sa(this, i16);
            return;
        }
        float f16 = info.f72971d / i16;
        ((a1) ((qa) n0.c(qa.class))).getClass();
        LiveRoomControllerStore liveRoomControllerStore = nc.F;
        if (liveRoomControllerStore != null) {
            y.f208552a.i(liveRoomControllerStore, new r(liveRoomControllerStore, this, f16));
        }
    }
}
