package com.tencent.mm.plugin.voip.model;

import android.app.Activity;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.widget.dialog.o3;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gl.d4;

/* loaded from: classes9.dex */
public final class g2 {

    /* renamed from: a */
    public String f166481a = "";

    /* renamed from: b */
    public boolean f166482b;

    /* renamed from: c */
    public boolean f166483c;

    /* renamed from: d */
    public boolean f166484d;

    /* renamed from: e */
    public o3 f166485e;

    /* renamed from: f */
    public boolean f166486f;

    public final void a(Activity activity, String str, di5.l doMinimize) {
        kotlin.jvm.internal.o.g(doMinimize, "doMinimize");
        boolean z16 = true;
        this.f166486f = true;
        jd4.q qVar = jd4.q.f279496a;
        jd4.q.f279509n = true;
        if (str != null && str.length() != 0) {
            z16 = false;
        }
        if (z16) {
            return;
        }
        tl3.f0 f0Var = tl3.f0.f365501a;
        cm3.i iVar = (cm3.i) tl3.f0.f365504d.getValue();
        if (iVar == null) {
            return;
        }
        AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
        if (appCompatActivity == null) {
            return;
        }
        androidx.lifecycle.o lifecycle = appCompatActivity.getLifecycle();
        kotlin.jvm.internal.o.f(lifecycle, "getLifecycle(...)");
        this.f166485e = jm3.q.b(appCompatActivity, lifecycle, "", iVar, 1L, 9, 0, "", false, false, new f2(iVar, doMinimize, appCompatActivity, str, this), null, 2112, null);
    }

    public final void b(String username, boolean z16, boolean z17, long j16, boolean z18) {
        kotlin.jvm.internal.o.g(username, "username");
        this.f166481a = username;
        this.f166482b = z16;
        this.f166483c = z17;
        Bundle bundle = new Bundle();
        bundle.putInt("isVideoCall", !z16 ? 1 : 0);
        bundle.putString(d4.COL_USERNAME, username);
        bundle.putBoolean("isOutCall", z17);
        bundle.putBoolean("isSpeakOn", z18);
        bundle.putString(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "start");
        long jCurrentTimeMillis = j16 > 0 ? System.currentTimeMillis() - j16 : 0L;
        bundle.putLong("seekStartMs", jCurrentTimeMillis);
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.VoipRingtoneLogic", "startRing() called with: username = " + username + ", videoCall = " + z16 + ", outCall = " + z17 + ", channelElapsedTimeMs = " + jCurrentTimeMillis, new Object[0]);
        this.f166484d = ((tl3.u) ((tl3.j) bv4.n0.c(tl3.j.class))).ma(tl3.i.ILINK_VOIP, bundle);
    }
}
