package sf2;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.ld0;
import wq4.al2;

/* loaded from: classes2.dex */
public final class c2 {

    /* renamed from: a */
    public static final c2 f355287a = new c2();

    public static void a(c2 c2Var, al2 contextObj, long j16, String objectNonceId, ld0 comment, boolean z16, int i16, boolean z17, com.tencent.mm.protobuf.g gVar, int i17, String str, jm2.h1 h1Var, int i18, Object obj) {
        com.tencent.mm.protobuf.g gVar2 = (i18 & 128) != 0 ? null : gVar;
        int i19 = (i18 & 256) != 0 ? 0 : i17;
        String str2 = (i18 & 512) != 0 ? null : str;
        jm2.h1 h1Var2 = (i18 & 1024) != 0 ? null : h1Var;
        c2Var.getClass();
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        kotlin.jvm.internal.o.g(objectNonceId, "objectNonceId");
        kotlin.jvm.internal.o.g(comment, "comment");
        if (xp2.d.f425846a.a("like")) {
            return;
        }
        int i26 = (((Number) a20.f118939a.j().p()).intValue() == 1 || a20.I != 1) ? i16 : 1;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLikeLogic", "likeComment scene: " + i26 + ", scene1:" + i16, null);
        ql3.f.INSTANCE.idkeyStat(1278L, z16 ? 2L : 3L, 1L, false);
        int i27 = z16 ? 2 : 1;
        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((fk2.f3) mVarC).Jb(contextObj, j16, 4, i27, 1, comment.e1(), i26, (y61.h.CTRL_INDEX & 128) != 0 ? false : false, (y61.h.CTRL_INDEX & 256) != 0 ? false : false, (y61.h.CTRL_INDEX & 512) != 0 ? 0 : 0);
        jm2.m1.f281151h.e(j16, objectNonceId, comment, z16 ? jm2.w1.f281224d : jm2.w1.f281225e, i26, h1Var2, contextObj, z17, gVar2, i19, str2);
    }

    public final void b(al2 contextObj, int i16, FinderItem finderObject, boolean z16, boolean z17, int i17, boolean z18, boolean z19, boolean z26) {
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        kotlin.jvm.internal.o.g(finderObject, "finderObject");
        if (xp2.d.f425846a.a("like")) {
            return;
        }
        ql3.f.INSTANCE.idkeyStat(1278L, z16 ? 0L : 1L, 1L, false);
        ((fk2.f3) bv4.n0.c(fk2.f3.class)).Jb(contextObj, finderObject.getId(), (z17 || z19) ? 6 : 1, z16 ? 2 : 1, i16, "", i17, z18, z26, (z26 || z17 || z19 || dl2.c0.f214813a.e(finderObject.getFeedObject().getObjectType()) == null) ? 0 : 1);
        int i18 = (i16 == 1 || i16 != 2) ? 0 : 1;
        if (((Boolean) a20.f118939a.O0().p()).booleanValue()) {
            jm2.d1 d1Var = jm2.d1.f281081b;
            jm2.d1.b(jm2.d1.f281081b, finderObject, z16, z17, i17, i18, contextObj, null, 64, null);
        } else {
            jm2.g1 g1Var = jm2.m1.f281150g;
            jm2.m1.c(jm2.m1.f281151h, finderObject, z16, z17, i17, i18, null, contextObj, null, 160, null);
        }
    }
}
