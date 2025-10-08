package com.tencent.mm.ui.tools;

import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class y5 implements ru0.c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MultiStageCitySelectUI f197528d;

    public y5(MultiStageCitySelectUI multiStageCitySelectUI) {
        this.f197528d = multiStageCitySelectUI;
    }

    @Override // ru0.c
    public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        MultiStageCitySelectUI multiStageCitySelectUI = this.f197528d;
        if (multiStageCitySelectUI.f196889z == null) {
            return false;
        }
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiStageCitySelectUI", "lat:%f lng:%f accuracy:%f", Float.valueOf(f17), Float.valueOf(f16), Double.valueOf(d17));
            nt0.n8.e().g(new x03.y(f17, f16));
        } else {
            ZoneRecommandPreference zoneRecommandPreference = multiStageCitySelectUI.f196888y;
            if (zoneRecommandPreference != null) {
                zoneRecommandPreference.N = 2;
                zoneRecommandPreference.T();
            }
            if (!multiStageCitySelectUI.f196886w && !com.tencent.mm.sdk.platformtools.l2.a()) {
                multiStageCitySelectUI.f196886w = true;
                tw4.e1.B(multiStageCitySelectUI, multiStageCitySelectUI.getString(R.string.fs_), multiStageCitySelectUI.getString(R.string.f46545yv), multiStageCitySelectUI.getString(R.string.g6z), multiStageCitySelectUI.getString(R.string.f46319sg), false, new x5(this), null);
            }
        }
        ru0.e eVar = multiStageCitySelectUI.f196889z;
        if (eVar != null) {
            ((ru0.p) eVar).k(multiStageCitySelectUI.E);
            multiStageCitySelectUI.f196889z = null;
        }
        return false;
    }
}
