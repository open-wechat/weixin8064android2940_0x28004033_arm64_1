package j20;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import s00.x0;

@cv4.b
/* loaded from: classes8.dex */
public final class u extends bv4.w implements x {

    /* renamed from: g */
    public static final r4 f276170g = r4.H("PluginGameLive");

    /* renamed from: d */
    public final oh5.g f276171d = oh5.h.a(t.f276169d);

    /* renamed from: e */
    public boolean f276172e;

    /* renamed from: f */
    public boolean f276173f;

    public final void Ba(String str) {
        f276170g.putString("onLiveAppId", str);
        if (a3.q()) {
            ya(((v4) ((x0) n0.c(x0.class))).Xd());
        }
    }

    public final String Ca(String str) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        sb6.append(" [appId:");
        r4 r4Var = f276170g;
        sb6.append(r4Var.getString("onLiveAppId", null));
        sb6.append(" versionType:");
        sb6.append(r4Var.getInt("onLiveVersionType", 0));
        sb6.append(']');
        return sb6.toString();
    }

    public final String aa() {
        return f276170g.getString("appbrandPackageName", "");
    }

    public final j da() {
        i iVar = j.f276131e;
        int i16 = f276170g.getInt("gameLiveCurrentState_", 0);
        iVar.getClass();
        return i16 != 1 ? i16 != 2 ? i16 != 3 ? i16 != 4 ? j.f276132f : j.f276136m : j.f276135i : j.f276134h : j.f276133g;
    }

    public Boolean fa(String appId, int i16) {
        kotlin.jvm.internal.o.g(appId, "appId");
        r4 r4Var = f276170g;
        boolean z16 = false;
        if (kotlin.jvm.internal.o.b(r4Var.getString("onLiveAppId", null), appId) && r4Var.getInt("onLiveVersionType", 0) == i16 && ga()) {
            z16 = true;
        }
        return Boolean.valueOf(z16);
    }

    public final boolean ga() {
        ya(a3.q() ? ((v4) ((x0) n0.c(x0.class))).Xd() : f276170g.getBoolean("isLiving", false));
        return this.f276172e;
    }

    public final void ma() {
        m2.j("MicroMsg.PluginGameLive", Ca("resetState"), null);
        Ba("");
        r4 r4Var = f276170g;
        r4Var.putInt("onLiveVersionType", 0);
        r4Var.putBoolean("isPushing", false);
        r4Var.putBoolean("disableMicInfo", false);
        r4Var.putBoolean("disableLiveInfo", false);
        sa(j.f276132f);
        r rVar = s.f276163e;
        r4Var.putInt("gameLivePrepareScene", 0);
        ga();
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        if (a3.q()) {
            m2.j("MicroMsg.PluginGameLive", "onAccountInitialized", null);
            ma();
            this.f276173f = f276170g.getBoolean("onLivingStatusForCrashCheck", false);
        }
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        m2.j("MicroMsg.PluginGameLive", "onAccountRelease", null);
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
    }

    public final void sa(j jVar) {
        if (jVar != null) {
            f276170g.putInt("gameLiveCurrentState_", jVar.f276138d);
        }
    }

    public final void ya(boolean z16) {
        this.f276172e = z16;
        if (a3.q()) {
            m2.j("MicroMsg.PluginGameLive", Ca("zbql:update isLiving: " + z16), null);
            f276170g.putBoolean("isLiving", z16);
        }
    }
}
