package com.tencent.mm.plugin.finder.assist;

import wq4.bj1;

/* loaded from: classes9.dex */
public final class x0 {

    /* renamed from: a, reason: collision with root package name */
    public static final x0 f97168a = new x0();

    public final ph0.g a(ph0.g gVar, String tag, bj1 bj1Var) {
        kotlin.jvm.internal.o.g(gVar, "<this>");
        kotlin.jvm.internal.o.g(tag, "tag");
        if (bj1Var != null) {
            gVar.E = bj1Var.getInteger(0);
            gVar.F = bj1Var.getInteger(1);
            gVar.G = bj1Var.getInteger(2);
            gVar.H = bj1Var.getInteger(3);
            StringBuilder sb6 = new StringBuilder("setLiveEventInfo ");
            sb6.append(tag);
            sb6.append(", objectId:");
            sb6.append(ah0.v.t(gVar.f327135k));
            sb6.append(", liveId:");
            sb6.append(ah0.v.t(gVar.f327127c));
            sb6.append(", username:");
            sb6.append(gVar.f327130f);
            sb6.append(", ");
            sb6.append("event_id:" + bj1Var.getInteger(0) + ", participant_identity:" + bj1Var.getInteger(1) + ", event_status:" + bj1Var.getInteger(2) + ", stream_status:" + bj1Var.getInteger(3));
            com.tencent.mm.sdk.platformtools.m2.j("Finder.OlympicsCommon", sb6.toString(), null);
        } else {
            gVar.E = 0;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.OlympicsCommon", "setLiveEventInfo " + tag + ", objectId:" + ah0.v.t(gVar.f327135k) + ", liveId:" + ah0.v.t(gVar.f327127c) + ", username:" + gVar.f327130f + ", null", null);
        }
        return gVar;
    }
}
