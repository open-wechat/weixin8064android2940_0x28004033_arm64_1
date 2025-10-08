package com.tencent.mm.plugin.finder.extension.reddot;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes9.dex */
public final class e1 {

    /* renamed from: a */
    public static final e1 f99664a = new e1();

    /* renamed from: b */
    public static final HashSet f99665b;

    /* renamed from: c */
    public static final oh5.g f99666c;

    static {
        HashSet hashSet = new HashSet();
        hashSet.add(2);
        hashSet.add(29);
        hashSet.add(1006);
        hashSet.add(15);
        f99665b = hashSet;
        f99666c = oh5.h.a(d1.f99643d);
    }

    public final void a(LinkedList redDotList) {
        kotlin.jvm.internal.o.g(redDotList, "redDotList");
        Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_FINDER_REDDOT_MULTI_USERNAME_UPDATE_BOOLEAN_SYNC, Boolean.FALSE);
        kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Boolean");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.MultiUserChecker", "check isUpdate:" + ((Boolean) objM).booleanValue() + " username: " + k12.b.f285577e.m0(), null);
        Iterator it = redDotList.iterator();
        while (it.hasNext()) {
            ra raVar = (ra) it.next();
            if (f99665b.contains(Integer.valueOf(raVar.field_ctrInfo.f404135e)) && com.tencent.mm.sdk.platformtools.x8.K0(raVar.field_ctrInfo.f404144q)) {
                raVar.field_ctrInfo.f404144q = k12.b.f285577e.m0();
            }
        }
        k12.b bVar = k12.b.f285577e;
        q12.h hVarP3 = bVar.p3();
        CopyOnWriteArraySet copyOnWriteArraySet = hVarP3.f332221h;
        oh5.g gVar = f99666c;
        if (!copyOnWriteArraySet.contains((p12.c) ((oh5.n) gVar).getValue())) {
            hVarP3.f332221h.add((p12.c) ((oh5.n) gVar).getValue());
            com.tencent.mm.sdk.platformtools.m2.j("Finder.MultiUserChecker", "add accountChangeListener", null);
        }
        int iR = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_MSG_SYSTEM_INT_SYNC, 0);
        String strM0 = bVar.m0();
        if (strM0 == null) {
            strM0 = "";
        }
        q12.c cVar = new q12.c(strM0);
        cVar.field_systemMsgCount = iR;
        bVar.P2(cVar, q12.j.A);
    }
}
