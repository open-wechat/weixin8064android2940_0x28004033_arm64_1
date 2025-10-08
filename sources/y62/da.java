package y62;

import java.util.HashMap;

/* loaded from: classes.dex */
public final class da {
    public da(kotlin.jvm.internal.i iVar) {
    }

    public final void a(tb2.e buContext, int i16, int i17, String str, Integer num) {
        kotlin.jvm.internal.o.g(buContext, "buContext");
        boolean zW4 = ((zd2.v0) buContext.a(zd2.v0.class)).W4();
        boolean zQ4 = ((zd2.v0) buContext.a(zd2.v0.class)).Q4();
        lf0.g gVar = new lf0.g();
        gVar.o("type", i16);
        gVar.o("style", i17);
        if (str != null) {
            gVar.h("taskId", str);
        }
        if (num != null) {
            gVar.o(oa.b.INDEX, num.intValue());
        }
        com.tencent.mm.sdk.platformtools.m2.j("AnchorLiveTaskReport", "[reportAction] js = " + gVar, null);
        if (zQ4) {
            return;
        }
        if (zW4) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa.L6((pp2.qa) mVarC, yc2.i4.O1, gVar.toString(), null, 4, null);
        } else {
            bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            yc2.a1 a1Var = yc2.a1.f433727e;
            pp2.qa.wf((pp2.qa) mVarC2, 54L, gVar.toString(), null, 4, null);
        }
    }

    public final void c(tb2.e buContext, yc2.q1 id6, String str) {
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(id6, "id");
        if (((zd2.v0) buContext.a(zd2.v0.class)).Q4()) {
            com.tencent.mm.sdk.platformtools.m2.j("AnchorLiveTaskReport", "[reportFinishExposed] id = " + id6, null);
            HashMap map = new HashMap();
            if (str != null) {
                map.put("task_id", str);
            }
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa.j5((pp2.qa) mVarC, id6, map, null, null, null, null, false, 124, null);
        }
    }

    public final void d(tb2.e buContext, yc2.r1 id6, String str) {
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(id6, "id");
        if (((zd2.v0) buContext.a(zd2.v0.class)).Q4()) {
            com.tencent.mm.sdk.platformtools.m2.j("AnchorLiveTaskReport", "[reportFinishExposed] id = " + id6, null);
            HashMap map = new HashMap();
            if (str != null) {
                map.put("task_id", str);
            }
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa.w4((pp2.qa) mVarC, id6, map, null, null, null, null, false, 124, null);
        }
    }
}
