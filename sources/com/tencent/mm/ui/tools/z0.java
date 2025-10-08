package com.tencent.mm.ui.tools;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes13.dex */
public class z0 implements j7 {

    /* renamed from: d */
    public final /* synthetic */ CountryCodeUI f197539d;

    public z0(CountryCodeUI countryCodeUI) {
        this.f197539d = countryCodeUI;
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
        CountryCodeUI countryCodeUI = this.f197539d;
        countryCodeUI.getClass();
        w0 w0Var = countryCodeUI.f196764f;
        if (w0Var == null || str == null) {
            return;
        }
        w0Var.f197474g = str.trim();
        List list = w0Var.f197472e;
        list.clear();
        ArrayList arrayList = (ArrayList) w0Var.f197471d;
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            if (((cv0.a) arrayList.get(i16)).f206380c.toUpperCase().contains(w0Var.f197474g.toUpperCase()) || ((cv0.a) arrayList.get(i16)).f206381d.toUpperCase().contains(w0Var.f197474g.toUpperCase()) || ((cv0.a) arrayList.get(i16)).f206379b.contains(w0Var.f197474g)) {
                list.add((cv0.a) arrayList.get(i16));
            }
        }
        w0Var.c();
        w0Var.notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void T2() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public boolean h5(String str) {
        return false;
    }
}
