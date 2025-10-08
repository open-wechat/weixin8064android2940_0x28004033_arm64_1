package com.tencent.mm.feature.finder.live;

import java.util.LinkedHashMap;
import pp2.qa;

@cv4.b
/* loaded from: classes9.dex */
public final class c extends bv4.w implements s00.p0 {
    public void aa(String str, String str2) {
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa qaVar = (qa) mVarC;
        yc2.r1 r1Var = yc2.r1.f434467w;
        ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("liveId", str);
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put("feedId", str2);
        linkedHashMap.put("share_id", "");
        qa.w4(qaVar, r1Var, linkedHashMap, null, null, null, null, false, 124, null);
    }

    public void da(String scene) {
        kotlin.jvm.internal.o.g(scene, "scene");
        ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
        yc2.h4 h4Var = yc2.h0.f433913i;
        h4Var.getClass();
        h4Var.f433939a = scene;
    }
}
