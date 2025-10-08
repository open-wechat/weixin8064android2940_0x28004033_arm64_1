package com.tencent.mm.plugin.finder.assist;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import wq4.bj1;

/* loaded from: classes3.dex */
public final class t3 {

    /* renamed from: a, reason: collision with root package name */
    public static final t3 f97072a = new t3();

    public final void a(zd2.v0 v0Var, String tag, bj1 event_info) {
        kotlin.jvm.internal.o.g(v0Var, "<this>");
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(event_info, "event_info");
        v0Var.Z = event_info.getInteger(0);
        v0Var.f444196p0 = event_info.getInteger(2);
        v0Var.f444245x0 = event_info.getInteger(1);
        v0Var.D6(event_info.getInteger(3));
        List list = v0Var.f444175l1;
        ((ArrayList) list).clear();
        LinkedList list2 = event_info.getList(4);
        kotlin.jvm.internal.o.f(list2, "getRelated_events(...)");
        ((ArrayList) list).addAll(list2);
        StringBuilder sb6 = new StringBuilder("setEventInfo ");
        sb6.append(tag);
        sb6.append(", id:");
        sb6.append(event_info.getInteger(0));
        sb6.append(", event_status:");
        sb6.append(event_info.getInteger(2));
        sb6.append(", participant_identity:");
        sb6.append(event_info.getInteger(1));
        sb6.append(", stream_status:");
        sb6.append(event_info.getInteger(3));
        sb6.append("related_events:");
        LinkedList list3 = event_info.getList(4);
        kotlin.jvm.internal.o.f(list3, "getRelated_events(...)");
        sb6.append(ph5.n0.e0(list3, null, null, null, 0, null, s3.f97059d, 31, null));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.OlympicsLiveRoomUtil", sb6.toString(), null);
    }
}
