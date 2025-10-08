package com.tencent.mm.plugin.setting.ui.setting;

import android.content.DialogInterface;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class ja implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ka f151701d;

    public ja(ka kaVar) {
        this.f151701d = kaVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        SettingsCreateAliasUI settingsCreateAliasUI = this.f151701d.f151737d;
        if (settingsCreateAliasUI.f150977h.equals(nt0.w1.s())) {
            tw4.e1.i(settingsCreateAliasUI.getContext(), R.string.gyd, R.string.gyb);
            return;
        }
        if (!com.tencent.mm.sdk.platformtools.x8.X0(settingsCreateAliasUI.f150977h)) {
            tw4.e1.i(settingsCreateAliasUI.getContext(), R.string.f49170k61, R.string.hv7);
            return;
        }
        settingsCreateAliasUI.f150975f = tw4.e1.P(settingsCreateAliasUI.getContext(), settingsCreateAliasUI.getString(R.string.gyb), settingsCreateAliasUI.getString(R.string.gy7), false, true, new la(settingsCreateAliasUI));
        if (settingsCreateAliasUI.f150976g != null) {
            rg0.j1.d().d(settingsCreateAliasUI.f150976g);
        }
        settingsCreateAliasUI.f150976g = new lp3.y(1, settingsCreateAliasUI.f150977h, null);
        rg0.j1.d().g(settingsCreateAliasUI.f150976g);
    }
}
