package m42;

import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.storage.y2;
import java.util.List;
import pa0.z2;
import pp2.z8;
import vj.q8;

/* loaded from: classes9.dex */
public final class i1 extends c0 {

    /* renamed from: s */
    public final String f302319s;

    /* renamed from: t */
    public final x1 f302320t;

    /* renamed from: u */
    public final x1 f302321u;

    /* renamed from: v */
    public final x1 f302322v;

    /* renamed from: w */
    public final y2 f302323w;

    /* JADX WARN: Illegal instructions before constructor call */
    public i1(g1 manager, q3 handler, z8 redDotManager, String str, String str2, List list, int i16, kotlin.jvm.internal.i iVar) {
        String leftEntrancePath = (i16 & 8) != 0 ? "" : str;
        String rightEntrancePath = (i16 & 16) != 0 ? "Listen.Entrance" : str2;
        List findTabPreferenceKey = (i16 & 32) != 0 ? ph5.c0.i("find_friends_by_ting", "find_friends_by_ting_play_state") : list;
        kotlin.jvm.internal.o.g(manager, "manager");
        kotlin.jvm.internal.o.g(handler, "handler");
        kotlin.jvm.internal.o.g(redDotManager, "redDotManager");
        kotlin.jvm.internal.o.g(leftEntrancePath, "leftEntrancePath");
        kotlin.jvm.internal.o.g(rightEntrancePath, "rightEntrancePath");
        kotlin.jvm.internal.o.g(findTabPreferenceKey, "findTabPreferenceKey");
        super(manager, handler, redDotManager, leftEntrancePath, rightEntrancePath, findTabPreferenceKey);
        this.f302319s = "FinderKaraInfoManager.Listen";
        this.f302320t = x1.f302435t;
        this.f302321u = x1.f302434s;
        this.f302322v = x1.f302436u;
        this.f302323w = y2.USERINFO_FINDER_KARA_LISTEN_LAST_EXIT_STRING_SYNC;
    }

    @Override // m42.c0
    public x1 b() {
        return this.f302320t;
    }

    @Override // m42.c0
    public x1 d() {
        return this.f302321u;
    }

    @Override // m42.c0
    public y2 g() {
        return this.f302323w;
    }

    @Override // m42.c0
    public x1 i() {
        return this.f302322v;
    }

    @Override // m42.c0
    public String m() {
        return this.f302319s;
    }

    @Override // m42.c0
    public boolean n() {
        return ((z2) ((q8) bv4.n0.c(q8.class))).Na();
    }
}
