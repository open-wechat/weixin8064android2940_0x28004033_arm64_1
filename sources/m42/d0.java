package m42;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.storage.y2;
import java.util.List;
import pp2.z8;

/* loaded from: classes9.dex */
public final class d0 extends c0 {

    /* renamed from: s */
    public final String f302254s;

    /* renamed from: t */
    public final x1 f302255t;

    /* renamed from: u */
    public final x1 f302256u;

    /* renamed from: v */
    public final x1 f302257v;

    /* renamed from: w */
    public final y2 f302258w;

    /* JADX WARN: Illegal instructions before constructor call */
    public d0(g1 manager, q3 handler, z8 redDotManager, String str, String str2, List list, int i16, kotlin.jvm.internal.i iVar) {
        String leftEntrancePath = (i16 & 8) != 0 ? "" : str;
        String rightEntrancePath = (i16 & 16) != 0 ? "Game.Entrance" : str2;
        List findTabPreferenceKey = (i16 & 32) != 0 ? ph5.b0.c("more_tab_game_recommend") : list;
        kotlin.jvm.internal.o.g(manager, "manager");
        kotlin.jvm.internal.o.g(handler, "handler");
        kotlin.jvm.internal.o.g(redDotManager, "redDotManager");
        kotlin.jvm.internal.o.g(leftEntrancePath, "leftEntrancePath");
        kotlin.jvm.internal.o.g(rightEntrancePath, "rightEntrancePath");
        kotlin.jvm.internal.o.g(findTabPreferenceKey, "findTabPreferenceKey");
        super(manager, handler, redDotManager, leftEntrancePath, rightEntrancePath, findTabPreferenceKey);
        this.f302254s = "FinderKaraInfoManager.GameCenter";
        this.f302255t = x1.C;
        this.f302256u = x1.B;
        this.f302257v = x1.D;
        this.f302258w = y2.USERINFO_FINDER_KARA_GAMECENTER_LAST_EXIT_STRING_SYNC;
    }

    @Override // m42.c0
    public x1 b() {
        return this.f302255t;
    }

    @Override // m42.c0
    public x1 d() {
        return this.f302256u;
    }

    @Override // m42.c0
    public y2 g() {
        return this.f302258w;
    }

    @Override // m42.c0
    public x1 i() {
        return this.f302257v;
    }

    @Override // m42.c0
    public String m() {
        return this.f302254s;
    }

    @Override // m42.c0
    public boolean n() {
        if (!((com.tencent.mm.plugin.game.h0) ((vt2.b1) bv4.n0.c(vt2.b1.class))).Ba(a3.f181960a)) {
            m2.j("Finder.RedDotManagerPathChecker", "isShowGameEntrance switch off", null);
            return false;
        }
        if (!((nt0.w1.k() & 8388608) != 0)) {
            return true;
        }
        m2.j("Finder.RedDotManagerPathChecker", "isShowGameEntrance setting close", null);
        return false;
    }
}
