package f12;

import java.util.HashMap;
import java.util.Map;
import pp2.qa;
import wq4.s12;

@cv4.b
/* loaded from: classes9.dex */
public final class y0 extends bv4.w implements m00.i0 {
    public void aa(boolean z16, Map map) {
        kotlin.jvm.internal.o.g(map, "map");
        if (z16) {
            bv4.m mVarC = bv4.n0.c(qa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa.w4((qa) mVarC, yc2.r1.f434439m, map, null, null, null, null, false, 124, null);
        } else {
            bv4.m mVarC2 = bv4.n0.c(qa.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            qa.j5((qa) mVarC2, yc2.q1.f434294i, map, null, null, null, null, false, 124, null);
        }
    }

    public void da(boolean z16, s12 shareObj) {
        kotlin.jvm.internal.o.g(shareObj, "shareObj");
        oh5.l[] lVarArr = new oh5.l[3];
        lVarArr[0] = new oh5.l("share_scene", String.valueOf(shareObj.getInteger(44)));
        lVarArr[1] = new oh5.l("liveid", String.valueOf(shareObj.getString(0)));
        String string = shareObj.getString(2);
        if (string == null) {
            string = "";
        }
        lVarArr[2] = new oh5.l("feedid", string);
        HashMap mapH = ph5.c1.h(lVarArr);
        if (z16) {
            bv4.m mVarC = bv4.n0.c(qa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa.w4((qa) mVarC, yc2.r1.P2, mapH, null, null, null, null, false, 124, null);
        } else {
            bv4.m mVarC2 = bv4.n0.c(qa.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            qa.j5((qa) mVarC2, yc2.q1.Q2, mapH, null, null, null, null, false, 124, null);
        }
    }

    public void fa(boolean z16, Map map) {
        kotlin.jvm.internal.o.g(map, "map");
        if (z16) {
            bv4.m mVarC = bv4.n0.c(qa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa.w4((qa) mVarC, yc2.r1.Q2, map, null, null, null, null, false, 124, null);
        } else {
            bv4.m mVarC2 = bv4.n0.c(qa.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            qa.j5((qa) mVarC2, yc2.q1.R2, map, null, null, null, null, false, 124, null);
        }
    }
}
