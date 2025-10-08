package com.tencent.mm.plugin.teenmode.ui;

import android.view.MenuItem;
import com.tencent.mm.R;
import tw4.u7;

/* loaded from: classes7.dex */
public class p4 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ SettingsTeenModeMain f163198d;

    public p4(SettingsTeenModeMain settingsTeenModeMain) {
        this.f163198d = settingsTeenModeMain;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 0) {
            ((l44.a0) bv4.n0.c(l44.a0.class)).R4();
            SettingsTeenModeMain settingsTeenModeMain = this.f163198d;
            u7.h(settingsTeenModeMain, settingsTeenModeMain.getString(R.string.jrl));
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_TEEN_MODE_ENJOY_TIME_LONG_SYNC, 0L);
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LAST_SHOW_TEENAGER_REST_TIME_LONG_SYNC, 0L);
            String strJ = "default";
            if (((l44.a0) bv4.n0.c(l44.a0.class)).xc()) {
                if (rg0.j1.a()) {
                    strJ = rg0.j1.b().j();
                    kotlin.jvm.internal.o.f(strJ, "getUinString(...)");
                }
                com.tencent.mm.sdk.platformtools.r4 r4VarH = com.tencent.mm.sdk.platformtools.r4.H("MicroMsg.TeenModeStatusManager_".concat(strJ));
                kotlin.jvm.internal.o.f(r4VarH, "getMMKV(...)");
                r4VarH.putBoolean("MMKVKey_ManuallyClose", true);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TeenModeStatusManager", "resetManuallyClose:true", null);
            } else {
                if (rg0.j1.a()) {
                    strJ = rg0.j1.b().j();
                    kotlin.jvm.internal.o.f(strJ, "getUinString(...)");
                }
                com.tencent.mm.sdk.platformtools.r4 r4VarH2 = com.tencent.mm.sdk.platformtools.r4.H("MicroMsg.TeenModeStatusManager_".concat(strJ));
                kotlin.jvm.internal.o.f(r4VarH2, "getMMKV(...)");
                r4VarH2.putBoolean("MMKVKey_ManuallyClose", false);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TeenModeStatusManager", "resetManuallyClose:false", null);
            }
            com.tencent.mm.sdk.platformtools.x3.i(new o4(this), 2000L);
        }
    }
}
