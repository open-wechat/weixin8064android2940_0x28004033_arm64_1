package com.tencent.mm.plugin.appbrand.appusage;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Locale;

/* loaded from: classes8.dex */
public final class e3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f3 f72020a;

    public e3(f3 f3Var, b3 b3Var) {
        this.f72020a = f3Var;
    }

    public ArrayList a(long j16, int i16) {
        ht4.i0 i0Var = this.f72020a.f72026e;
        Locale locale = Locale.US;
        return f3.S0(i0Var.k("AppBrandLauncherLayoutItem", null, String.format(locale, "%s=? and %s<? ", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, gl.d4.COL_UPDATETIME), new String[]{String.valueOf(2), String.valueOf(j16)}, null, null, String.format(locale, "%s desc limit %d offset 0 ", gl.d4.COL_UPDATETIME, Integer.valueOf(i16)), 2));
    }
}
