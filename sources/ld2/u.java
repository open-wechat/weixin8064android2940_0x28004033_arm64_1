package ld2;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController;
import com.tencent.mm.plugin.finder.live.view.kc;

/* loaded from: classes3.dex */
public abstract class u {
    public static kotlinx.coroutines.q2 a(com.tencent.mm.plugin.finder.live.plugin.i iVar, th5.l context, kotlinx.coroutines.z0 start, di5.p block, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            context = th5.m.f364638d;
        }
        if ((i16 & 2) != 0) {
            start = kotlinx.coroutines.z0.DEFAULT;
        }
        kotlin.jvm.internal.o.g(iVar, "<this>");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(start, "start");
        kotlin.jvm.internal.o.g(block, "block");
        aj0.c cVar = iVar.f106920g;
        kotlin.jvm.internal.o.e(cVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.view.FinderBaseLivePluginLayout");
        return kotlinx.coroutines.l.c(((com.tencent.mm.plugin.finder.live.view.k0) cVar).getActivityScope(), context, start, block);
    }

    public static final kotlinx.coroutines.q2 b(LiveRoomController liveRoomController, th5.l context, kotlinx.coroutines.z0 start, di5.p block) {
        kotlin.jvm.internal.o.g(liveRoomController, "<this>");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(start, "start");
        kotlin.jvm.internal.o.g(block, "block");
        return kotlinx.coroutines.l.c(liveRoomController.getStore().getLiveRoomData().f363005i, context, start, block);
    }

    public static final kotlinx.coroutines.q2 c(com.tencent.mm.plugin.finder.live.view.k0 k0Var, th5.l context, kotlinx.coroutines.z0 start, di5.p block) {
        kotlin.jvm.internal.o.g(k0Var, "<this>");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(start, "start");
        kotlin.jvm.internal.o.g(block, "block");
        return kotlinx.coroutines.l.c(k0Var.getBuContext().f363005i, context, start, block);
    }

    public static /* synthetic */ kotlinx.coroutines.q2 d(LiveRoomController liveRoomController, th5.l lVar, kotlinx.coroutines.z0 z0Var, di5.p pVar, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            lVar = th5.m.f364638d;
        }
        if ((i16 & 2) != 0) {
            z0Var = kotlinx.coroutines.z0.DEFAULT;
        }
        return b(liveRoomController, lVar, z0Var, pVar);
    }

    public static kotlinx.coroutines.q2 e(com.tencent.mm.plugin.finder.live.plugin.i iVar, th5.l context, kotlinx.coroutines.z0 start, di5.p block, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            context = th5.m.f364638d;
        }
        if ((i16 & 2) != 0) {
            start = kotlinx.coroutines.z0.DEFAULT;
        }
        kotlin.jvm.internal.o.g(iVar, "<this>");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(start, "start");
        kotlin.jvm.internal.o.g(block, "block");
        aj0.c cVar = iVar.f106920g;
        kotlin.jvm.internal.o.e(cVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.view.FinderBaseLivePluginLayout");
        return c((com.tencent.mm.plugin.finder.live.view.k0) cVar, context, start, block);
    }

    public static /* synthetic */ kotlinx.coroutines.q2 f(com.tencent.mm.plugin.finder.live.view.k0 k0Var, th5.l lVar, kotlinx.coroutines.z0 z0Var, di5.p pVar, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            lVar = th5.m.f364638d;
        }
        if ((i16 & 2) != 0) {
            z0Var = kotlinx.coroutines.z0.DEFAULT;
        }
        return c(k0Var, lVar, z0Var, pVar);
    }

    public static final kotlinx.coroutines.e1 g(com.tencent.mm.plugin.finder.live.plugin.i iVar, th5.l context, kotlinx.coroutines.z0 start, di5.p block) {
        kotlin.jvm.internal.o.g(iVar, "<this>");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(start, "start");
        kotlin.jvm.internal.o.g(block, "block");
        aj0.c cVar = iVar.f106920g;
        kotlin.jvm.internal.o.e(cVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.view.FinderBaseLivePluginLayout");
        return h((com.tencent.mm.plugin.finder.live.view.k0) cVar, context, start, block);
    }

    public static final kotlinx.coroutines.e1 h(com.tencent.mm.plugin.finder.live.view.k0 k0Var, th5.l context, kotlinx.coroutines.z0 start, di5.p block) {
        kotlin.jvm.internal.o.g(k0Var, "<this>");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(start, "start");
        kotlin.jvm.internal.o.g(block, "block");
        return kotlinx.coroutines.l.a(k0Var.getViewScope(), context, start, block);
    }

    public static final kotlinx.coroutines.e1 i(d72.b bVar, th5.l context, kotlinx.coroutines.z0 start, di5.p block) {
        kotlin.jvm.internal.o.g(bVar, "<this>");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(start, "start");
        kotlin.jvm.internal.o.g(block, "block");
        kc kcVar = bVar.f208501e;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = kcVar instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) kcVar : null;
        if (k0Var != null) {
            return h(k0Var, context, start, block);
        }
        return null;
    }

    public static /* synthetic */ kotlinx.coroutines.e1 j(com.tencent.mm.plugin.finder.live.plugin.i iVar, th5.l lVar, kotlinx.coroutines.z0 z0Var, di5.p pVar, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            lVar = th5.m.f364638d;
        }
        if ((i16 & 2) != 0) {
            z0Var = kotlinx.coroutines.z0.DEFAULT;
        }
        return g(iVar, lVar, z0Var, pVar);
    }

    public static final kotlinx.coroutines.q2 k(com.tencent.mm.plugin.finder.live.plugin.i iVar, th5.l context, kotlinx.coroutines.z0 start, di5.p block) {
        kotlin.jvm.internal.o.g(iVar, "<this>");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(start, "start");
        kotlin.jvm.internal.o.g(block, "block");
        aj0.c cVar = iVar.f106920g;
        kotlin.jvm.internal.o.e(cVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.view.FinderBaseLivePluginLayout");
        return l((com.tencent.mm.plugin.finder.live.view.k0) cVar, context, start, block);
    }

    public static final kotlinx.coroutines.q2 l(com.tencent.mm.plugin.finder.live.view.k0 k0Var, th5.l context, kotlinx.coroutines.z0 start, di5.p block) {
        kotlin.jvm.internal.o.g(k0Var, "<this>");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(start, "start");
        kotlin.jvm.internal.o.g(block, "block");
        return kotlinx.coroutines.l.c(k0Var.getViewScope(), context, start, block);
    }

    public static final kotlinx.coroutines.q2 m(d72.b bVar, th5.l context, kotlinx.coroutines.z0 start, di5.p block) {
        kotlin.jvm.internal.o.g(bVar, "<this>");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(start, "start");
        kotlin.jvm.internal.o.g(block, "block");
        kc kcVar = bVar.f208501e;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = kcVar instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) kcVar : null;
        if (k0Var != null) {
            return l(k0Var, context, start, block);
        }
        return null;
    }

    public static /* synthetic */ kotlinx.coroutines.q2 n(com.tencent.mm.plugin.finder.live.plugin.i iVar, th5.l lVar, kotlinx.coroutines.z0 z0Var, di5.p pVar, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            lVar = th5.m.f364638d;
        }
        if ((i16 & 2) != 0) {
            z0Var = kotlinx.coroutines.z0.DEFAULT;
        }
        return k(iVar, lVar, z0Var, pVar);
    }

    public static /* synthetic */ kotlinx.coroutines.q2 o(com.tencent.mm.plugin.finder.live.view.k0 k0Var, th5.l lVar, kotlinx.coroutines.z0 z0Var, di5.p pVar, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            lVar = th5.m.f364638d;
        }
        if ((i16 & 2) != 0) {
            z0Var = kotlinx.coroutines.z0.DEFAULT;
        }
        return l(k0Var, lVar, z0Var, pVar);
    }

    public static /* synthetic */ kotlinx.coroutines.q2 p(d72.b bVar, th5.l lVar, kotlinx.coroutines.z0 z0Var, di5.p pVar, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            lVar = th5.m.f364638d;
        }
        if ((i16 & 2) != 0) {
            z0Var = kotlinx.coroutines.z0.DEFAULT;
        }
        return m(bVar, lVar, z0Var, pVar);
    }
}
