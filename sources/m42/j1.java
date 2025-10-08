package m42;

import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.storage.y2;
import java.util.List;
import pp2.z8;

/* loaded from: classes9.dex */
public final class j1 extends c0 {

    /* renamed from: s */
    public final String f302325s;

    /* renamed from: t */
    public final x1 f302326t;

    /* renamed from: u */
    public final x1 f302327u;

    /* renamed from: v */
    public final x1 f302328v;

    /* renamed from: w */
    public final y2 f302329w;

    /* JADX WARN: Illegal instructions before constructor call */
    public j1(g1 manager, q3 handler, z8 redDotManager, String str, String str2, List list, int i16, kotlin.jvm.internal.i iVar) {
        String leftEntrancePath = (i16 & 8) != 0 ? "" : str;
        String rightEntrancePath = (i16 & 16) != 0 ? "FinderLiveEntrance" : str2;
        List findTabPreferenceKey = (i16 & 32) != 0 ? ph5.c0.i("find_friends_by_finder_live", "find_friends_by_finder_live_above_look") : list;
        kotlin.jvm.internal.o.g(manager, "manager");
        kotlin.jvm.internal.o.g(handler, "handler");
        kotlin.jvm.internal.o.g(redDotManager, "redDotManager");
        kotlin.jvm.internal.o.g(leftEntrancePath, "leftEntrancePath");
        kotlin.jvm.internal.o.g(rightEntrancePath, "rightEntrancePath");
        kotlin.jvm.internal.o.g(findTabPreferenceKey, "findTabPreferenceKey");
        super(manager, handler, redDotManager, leftEntrancePath, rightEntrancePath, findTabPreferenceKey);
        this.f302325s = "FinderKaraInfoManager.Live";
        this.f302326t = x1.f302432q;
        this.f302327u = x1.f302431p;
        this.f302328v = x1.f302433r;
        this.f302329w = y2.USERINFO_FINDER_KARA_FINDER_LIVE_LAST_EXIT_STRING_SYNC;
    }

    @Override // m42.c0
    public x1 b() {
        return this.f302326t;
    }

    @Override // m42.c0
    public x1 d() {
        return this.f302327u;
    }

    @Override // m42.c0
    public y2 g() {
        return this.f302329w;
    }

    @Override // m42.c0
    public x1 i() {
        return this.f302328v;
    }

    @Override // m42.c0
    public String m() {
        return this.f302325s;
    }

    @Override // m42.c0
    public boolean n() {
        return ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).se();
    }
}
