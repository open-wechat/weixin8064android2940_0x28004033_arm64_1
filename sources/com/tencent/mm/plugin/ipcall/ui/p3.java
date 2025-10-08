package com.tencent.mm.plugin.ipcall.ui;

import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class p3 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IPCallRechargeUI f134506d;

    public p3(IPCallRechargeUI iPCallRechargeUI) {
        this.f134506d = iPCallRechargeUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = IPCallRechargeUI.A;
        IPCallRechargeUI iPCallRechargeUI = this.f134506d;
        tw4.e1.h(iPCallRechargeUI.getContext(), null, null, iPCallRechargeUI.getResources().getString(R.string.g5z), false, new s3(iPCallRechargeUI));
        return true;
    }
}
