package xj2;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import com.tencent.thumbplayer.api.ITPPlayer;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class i1 implements com.tencent.mm.pluginsdk.ui.h1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k1 f424147d;

    public i1(k1 k1Var) {
        this.f424147d = k1Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void F(String str, String str2) {
        StringBuilder sb6 = new StringBuilder("onVideoEnded,");
        u0 u0Var = k1.f424159r;
        k1 k1Var = this.f424147d;
        sb6.append(k1Var.i());
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayService", sb6.toString(), null);
        ek2.a0 a0Var = k1Var.f424176o;
        if (a0Var != null) {
            a0Var.i();
        }
        k1.b(k1Var, 1);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void H5(String str, String str2, Boolean bool) {
        bool.booleanValue();
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayService", "onVideoWaiting sessionId:" + str + ",mediaId:" + str2, null);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void J(String str, String str2, int i16, int i17) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Context uIContext;
        Resources resources;
        Configuration configuration;
        k1 k1Var = this.f424147d;
        zd2.v0 v0Var = (zd2.v0) k1Var.e(zd2.v0.class);
        if (v0Var != null) {
            v0Var.f444162i2 = i16;
        }
        zd2.v0 v0Var2 = (zd2.v0) k1Var.e(zd2.v0.class);
        if (v0Var2 != null) {
            v0Var2.f444167j2 = i17;
        }
        zd2.v0 v0Var3 = (zd2.v0) k1Var.e(zd2.v0.class);
        boolean z16 = v0Var3 != null && v0Var3.M6();
        zd2.v0 v0Var4 = (zd2.v0) k1Var.e(zd2.v0.class);
        boolean z17 = v0Var4 != null && v0Var4.N4();
        ek2.b0 b0Var = k1Var.f424166e;
        boolean z18 = (b0Var == null || (uIContext = b0Var.getUIContext()) == null || (resources = uIContext.getResources()) == null || (configuration = resources.getConfiguration()) == null || configuration.orientation != 2) ? false : true;
        dk2.j jVar = (dk2.j) k1Var.e(dk2.j.class);
        boolean z19 = jVar != null && jVar.f212127p;
        ek2.a0 a0Var = k1Var.f424176o;
        if (a0Var != null) {
            boolValueOf = Boolean.valueOf(a0Var.f221889a.getScaleType() == 1);
        } else {
            boolValueOf = null;
        }
        ek2.a0 a0Var2 = k1Var.f424176o;
        if (a0Var2 != null) {
            boolValueOf2 = Boolean.valueOf(a0Var2.f221889a.getScaleType() == 0);
        } else {
            boolValueOf2 = null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayService", "onGetVideoSize sessionId:" + str + ",mediaId:" + str2 + ",width:" + i16 + "-height:" + i17 + ",supportScreenRotation:" + z16 + ",isLandscapeVideo:" + z17 + ",orientationLandscape:" + z18 + ",isScreenShareMode:" + z19 + ",isFitScaleType:" + boolValueOf + ",isFillScaleType:" + boolValueOf2 + ',' + k1Var.i(), null);
        if ((z16 && z17) || z18 || z19) {
            ek2.a0 a0Var3 = k1Var.f424176o;
            if (a0Var3 != null) {
                a0Var3.h();
            }
        } else {
            ek2.a0 a0Var4 = k1Var.f424176o;
            if (a0Var4 != null) {
                a0Var4.g();
            }
        }
        ek2.b0 b0Var2 = k1Var.f424166e;
        if (b0Var2 != null) {
            b0Var2.l(i16, i17);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void M(String str, String str2, String str3, int i16, int i17) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void g2(String str, String str2, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayService", "onVideoWaitingEnd sessionId:" + str + ",mediaId:" + str2, null);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void h(String str, String str2) {
        StringBuilder sb6 = new StringBuilder("onVideoPause,");
        u0 u0Var = k1.f424159r;
        k1 k1Var = this.f424147d;
        sb6.append(k1Var.i());
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayService", sb6.toString(), null);
        ek2.b0 b0Var = k1Var.f424166e;
        if (b0Var != null) {
            b0Var.k();
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void i2(String str, String str2) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayService", "onVideoFirstFrameDraw sessionId:" + str + ",mediaId:" + str2, null);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void k(String str, String str2) {
        StringBuilder sb6 = new StringBuilder("onVideoPlay,");
        u0 u0Var = k1.f424159r;
        k1 k1Var = this.f424147d;
        sb6.append(k1Var.i());
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayService", sb6.toString(), null);
        ek2.b0 b0Var = k1Var.f424166e;
        if (b0Var != null) {
            b0Var.d();
        }
        dk2.j jVar = (dk2.j) k1Var.e(dk2.j.class);
        if (jVar == null) {
            return;
        }
        jVar.R3(1);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void n(String str, String str2) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void onSeekComplete(ITPPlayer iTPPlayer) {
        int currentPositionMs = (int) ((iTPPlayer != null ? iTPPlayer.getCurrentPositionMs() : 0L) / 1000);
        k1 k1Var = this.f424147d;
        dk2.j jVar = (dk2.j) k1Var.e(dk2.j.class);
        int i16 = jVar != null ? jVar.f212128q : 0;
        int i17 = currentPositionMs > 0 ? currentPositionMs : i16;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayService", "onSeekComplete playCurPositionMs:" + currentPositionMs + ",curOffset:" + i16, null);
        k1.c(k1Var, i17);
        Iterator it = k1Var.f424172k.iterator();
        while (it.hasNext()) {
            ((yj2.a1) it.next()).a(i17);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void r3(String str, String str2, int i16, int i17, int i18) {
    }
}
