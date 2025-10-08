package m42;

import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.storage.y2;
import java.util.List;
import pp2.z8;

/* loaded from: classes9.dex */
public final class k1 extends c0 {

    /* renamed from: s */
    public final String f302350s;

    /* renamed from: t */
    public final x1 f302351t;

    /* renamed from: u */
    public final x1 f302352u;

    /* renamed from: v */
    public final x1 f302353v;

    /* renamed from: w */
    public final y2 f302354w;

    /* JADX WARN: Illegal instructions before constructor call */
    public k1(g1 manager, q3 handler, z8 redDotManager, String str, String str2, List list, int i16, kotlin.jvm.internal.i iVar) {
        String leftEntrancePath = (i16 & 8) != 0 ? "NewLife.MentionEntrance" : str;
        String rightEntrancePath = (i16 & 16) != 0 ? "NewLife.Entrance" : str2;
        List findTabPreferenceKey = (i16 & 32) != 0 ? ph5.b0.c("find_friends_by_look") : list;
        kotlin.jvm.internal.o.g(manager, "manager");
        kotlin.jvm.internal.o.g(handler, "handler");
        kotlin.jvm.internal.o.g(redDotManager, "redDotManager");
        kotlin.jvm.internal.o.g(leftEntrancePath, "leftEntrancePath");
        kotlin.jvm.internal.o.g(rightEntrancePath, "rightEntrancePath");
        kotlin.jvm.internal.o.g(findTabPreferenceKey, "findTabPreferenceKey");
        super(manager, handler, redDotManager, leftEntrancePath, rightEntrancePath, findTabPreferenceKey);
        this.f302350s = "FinderKaraInfoManager.Newlife";
        this.f302351t = x1.f302438w;
        this.f302352u = x1.f302437v;
        this.f302353v = x1.f302439x;
        this.f302354w = y2.USERINFO_FINDER_KARA_NEWLIFE_LAST_EXIT_STRING_SYNC;
    }

    @Override // m42.c0
    public x1 b() {
        return this.f302351t;
    }

    @Override // m42.c0
    public x1 d() {
        return this.f302352u;
    }

    @Override // m42.c0
    public y2 g() {
        return this.f302354w;
    }

    @Override // m42.c0
    public x1 i() {
        return this.f302353v;
    }

    @Override // m42.c0
    public String m() {
        return this.f302350s;
    }

    @Override // m42.c0
    public boolean n() {
        return ((wa0.h0) ((xa0.g0) bv4.n0.c(xa0.g0.class))).ma();
    }
}
