package com.tencent.mm.ui.tools;

/* loaded from: classes13.dex */
public class b6 implements j7 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MultiStageCitySelectUI f197045d;

    public b6(MultiStageCitySelectUI multiStageCitySelectUI) {
        this.f197045d = multiStageCitySelectUI;
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void I0() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void J1() {
        MultiStageCitySelectUI multiStageCitySelectUI = this.f197045d;
        if (multiStageCitySelectUI.f196878o) {
            multiStageCitySelectUI.f196879p = 3;
        } else if (multiStageCitySelectUI.f196872f == null) {
            multiStageCitySelectUI.f196879p = 0;
        } else if (multiStageCitySelectUI.f196873g == null) {
            multiStageCitySelectUI.f196879p = 1;
        } else {
            multiStageCitySelectUI.f196879p = 2;
        }
        multiStageCitySelectUI.M6();
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void O5() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void P4(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        MultiStageCitySelectUI multiStageCitySelectUI = this.f197045d;
        multiStageCitySelectUI.C = str;
        ((com.tencent.mm.ui.base.preference.h0) multiStageCitySelectUI.f196871e).t();
        multiStageCitySelectUI.B.removeCallbacks(multiStageCitySelectUI.F);
        multiStageCitySelectUI.B.postDelayed(multiStageCitySelectUI.F, 50L);
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void T2() {
        MultiStageCitySelectUI multiStageCitySelectUI = this.f197045d;
        multiStageCitySelectUI.hideVKB();
        if (multiStageCitySelectUI.f196878o) {
            multiStageCitySelectUI.f196879p = 3;
        } else if (multiStageCitySelectUI.f196872f == null) {
            multiStageCitySelectUI.f196879p = 0;
        } else if (multiStageCitySelectUI.f196873g == null) {
            multiStageCitySelectUI.f196879p = 1;
        } else {
            multiStageCitySelectUI.f196879p = 2;
        }
        multiStageCitySelectUI.M6();
    }

    @Override // com.tencent.mm.ui.tools.j7
    public boolean h5(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return false;
        }
        MultiStageCitySelectUI multiStageCitySelectUI = this.f197045d;
        multiStageCitySelectUI.C = str;
        ((com.tencent.mm.ui.base.preference.h0) multiStageCitySelectUI.f196871e).t();
        multiStageCitySelectUI.B.removeCallbacks(multiStageCitySelectUI.F);
        multiStageCitySelectUI.B.postDelayed(multiStageCitySelectUI.F, 50L);
        return true;
    }
}
