package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class pd extends i {

    /* renamed from: p, reason: collision with root package name */
    public final String f107828p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f107829q;

    /* renamed from: r, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.live.widget.wb f107830r;

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f107831s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pd(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f107828p = "FinderLiveCommentDanmakuSettingPlugin";
        this.f107829q = oh5.h.a(new md(root));
        this.f107831s = oh5.h.a(new ld(this));
        s1();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
        super.M0(status, bundle);
        int iOrdinal = status.ordinal();
        if (iOrdinal == 235) {
            ((zd2.e0) P0(zd2.e0.class)).f443734m.observe(this, (androidx.lifecycle.k0) ((oh5.n) this.f107831s).getValue());
        } else {
            if (iOrdinal != 237) {
                return;
            }
            s1();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        this.f107830r = null;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.g0) P0(zd2.g0.class)).I3();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }

    public final void s1() {
        boolean zV0 = v0();
        boolean zBooleanValue = ((Boolean) ((kotlinx.coroutines.flow.g3) ((zd2.b2) P0(zd2.b2.class)).f443592n).getValue()).booleanValue();
        boolean zA = com.tencent.mm.plugin.finder.assist.p0.f96971a.a(S0());
        boolean zD3 = ((zd2.e0) P0(zd2.e0.class)).D3();
        com.tencent.mm.sdk.platformtools.m2.j(this.f107828p, "checkDanmaku isLandscape:" + zV0 + ",isEnableCommentFloatMsg:" + zBooleanValue + ",isBoxLive:" + zA + ",inBox:" + zD3 + '!', null);
        boolean z16 = false;
        if (zV0 && zBooleanValue && ((!zA || !zD3) && ((zd2.g0) P0(zd2.g0.class)).I3())) {
            oh5.g gVar = this.f107829q;
            View view = (View) ((oh5.n) gVar).getValue();
            if (view != null) {
                s65.a1.h(view, new id(this));
            }
            K0(0);
            View view2 = (View) ((oh5.n) gVar).getValue();
            if (view2 != null) {
                view2.setOnClickListener(new jd(this));
            }
        } else {
            K0(8);
        }
        zd2.b2 b2Var = (zd2.b2) P0(zd2.b2.class);
        if (((zd2.b2) P0(zd2.b2.class)).F || (zV0 && zBooleanValue)) {
            z16 = true;
        }
        b2Var.Q3(z16);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        super.y0();
        ld2.u.n(this, null, null, new od(this, null), 3, null);
    }
}
