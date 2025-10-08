package com.tencent.mm.plugin.magicbrush;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import com.tencent.matrix.lifecycle.supervisor.AppUIForegroundOwner;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes8.dex */
public final class x5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f139441d;

    public x5(String str) {
        this.f139441d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        String str = z9.f182655g;
        if (x8.R0(context, str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MagicBrushPreloadFeatureService", "no need to preload", null);
            y33.i.J7(y33.j.f429387e, "PreloadMBIsAlive", 1, this.f139441d, 0.0f, 8, null);
            return;
        }
        StringBuilder sb6 = new StringBuilder("start preload MB2.0 env for ");
        String str2 = this.f139441d;
        sb6.append(str2);
        com.tencent.mm.sdk.platformtools.m2.j("MagicBrushPreloadFeatureService", sb6.toString(), null);
        y33.i.J7(y33.j.f429387e, "PreloadMBStart", 1, this.f139441d, 0.0f, 8, null);
        Bundle bundle = new Bundle();
        bundle.putInt("appStatus", AppUIForegroundOwner.INSTANCE.isForeground() ? 1 : 2);
        bundle.putLong("processStartTime", SystemClock.elapsedRealtime());
        bundle.putString(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, str2);
        com.tencent.mm.ipcinvoker.d0.d(str, bundle, v5.class, w5.f139429d);
    }
}
