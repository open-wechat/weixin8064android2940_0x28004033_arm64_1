package com.tencent.mm.plugin.ipcall.ui;

import com.tencent.mm.ui.tools.j7;

/* loaded from: classes10.dex */
public class l1 implements j7 {

    /* renamed from: d */
    public final /* synthetic */ IPCallCountryCodeSelectUI f134422d;

    public l1(IPCallCountryCodeSelectUI iPCallCountryCodeSelectUI) {
        this.f134422d = iPCallCountryCodeSelectUI;
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void I0() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void J1() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void O5() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void P4(String str) {
        IPCallCountryCodeSelectUI iPCallCountryCodeSelectUI = this.f134422d;
        iPCallCountryCodeSelectUI.f134114n = str;
        IPCallCountryCodeSelectUI.K6(iPCallCountryCodeSelectUI);
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void T2() {
        IPCallCountryCodeSelectUI iPCallCountryCodeSelectUI = this.f134422d;
        iPCallCountryCodeSelectUI.f134114n = "";
        IPCallCountryCodeSelectUI.K6(iPCallCountryCodeSelectUI);
    }

    @Override // com.tencent.mm.ui.tools.j7
    public boolean h5(String str) {
        return false;
    }
}
