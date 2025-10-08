package com.tencent.mm.plugin.webwx.ui;

import android.content.DialogInterface;
import com.tencent.mm.R;
import com.tencent.mm.modelsimple.n1;
import nt0.n8;
import tw4.e1;

/* loaded from: classes7.dex */
public final class q implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f177866d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f177867e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f177868f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ LoginDeviceListUI f177869g;

    public q(int i16, int i17, String str, LoginDeviceListUI loginDeviceListUI) {
        this.f177866d = i16;
        this.f177867e = i17;
        this.f177868f = str;
        this.f177869g = loginDeviceListUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        n1 n1Var = new n1(1, this.f177866d, this.f177867e, this.f177868f);
        n8.e().g(n1Var);
        LoginDeviceListUI loginDeviceListUI = this.f177869g;
        loginDeviceListUI.f177793h = e1.P(loginDeviceListUI.getContext(), loginDeviceListUI.getString(R.string.f46545yv), loginDeviceListUI.getString(R.string.f46576zq), true, true, new p(n1Var, loginDeviceListUI));
    }
}
