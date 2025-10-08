package m42;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.storage.y2;
import java.util.List;
import mh4.l2;
import pp2.z8;
import sb0.e3;

/* loaded from: classes9.dex */
public final class m1 extends c0 {

    /* renamed from: s */
    public final String f302359s;

    /* renamed from: t */
    public final x1 f302360t;

    /* renamed from: u */
    public final x1 f302361u;

    /* renamed from: v */
    public final x1 f302362v;

    /* renamed from: w */
    public final y2 f302363w;

    /* JADX WARN: Illegal instructions before constructor call */
    public m1(g1 manager, q3 handler, z8 redDotManager, String str, String str2, List list, int i16, kotlin.jvm.internal.i iVar) {
        String leftEntrancePath = (i16 & 8) != 0 ? "" : str;
        String rightEntrancePath = (i16 & 16) != 0 ? "Search.Entrance" : str2;
        List findTabPreferenceKey = (i16 & 32) != 0 ? ph5.b0.c("find_friends_by_search") : list;
        kotlin.jvm.internal.o.g(manager, "manager");
        kotlin.jvm.internal.o.g(handler, "handler");
        kotlin.jvm.internal.o.g(redDotManager, "redDotManager");
        kotlin.jvm.internal.o.g(leftEntrancePath, "leftEntrancePath");
        kotlin.jvm.internal.o.g(rightEntrancePath, "rightEntrancePath");
        kotlin.jvm.internal.o.g(findTabPreferenceKey, "findTabPreferenceKey");
        super(manager, handler, redDotManager, leftEntrancePath, rightEntrancePath, findTabPreferenceKey);
        this.f302359s = "FinderKaraInfoManager.Search";
        this.f302360t = x1.f302441z;
        this.f302361u = x1.f302440y;
        this.f302362v = x1.A;
        this.f302363w = y2.USERINFO_FINDER_KARA_SEARCH_LAST_EXIT_STRING_SYNC;
    }

    @Override // m42.c0
    public x1 b() {
        return this.f302360t;
    }

    @Override // m42.c0
    public x1 d() {
        return this.f302361u;
    }

    @Override // m42.c0
    public y2 g() {
        return this.f302363w;
    }

    @Override // m42.c0
    public x1 i() {
        return this.f302362v;
    }

    @Override // m42.c0
    public String m() {
        return this.f302359s;
    }

    @Override // m42.c0
    public boolean n() {
        if ((nt0.w1.k() & 2097152) != 0) {
            m2.j("Finder.RedDotManagerPathChecker", "isShowSearchEntrance settingClose!", null);
        } else {
            ((e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
            if (!l2.l()) {
                return true;
            }
            m2.j("Finder.RedDotManagerPathChecker", "isShowSearchEntrance in teen mode!", null);
        }
        return false;
    }
}
