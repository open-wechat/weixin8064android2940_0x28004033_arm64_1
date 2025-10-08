package com.tencent.mm.plugin.finder.assist;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import wq4.di2;

/* loaded from: classes2.dex */
public final class w5 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public static final w5 f97161a = new w5();

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.plugin.finder.feed.model.p pVar;
        com.tencent.mm.plugin.finder.feed.model.internal.s0 s0Var;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        di2 di2Var = (di2) fVar.f66523d;
        int i16 = fVar.f66520a;
        int i17 = fVar.f66521b;
        String str = fVar.f66522c;
        if (di2Var == null) {
            pVar = null;
        } else {
            pVar = new com.tencent.mm.plugin.finder.feed.model.p(i16, i17, str, true);
            pVar.setHasMore(di2Var.getInteger(2) != 0);
            pVar.setPullType(0);
            if (i16 == 0 && i17 == 0) {
                pVar.setLastBuffer(di2Var.getByteString(3));
                LinkedList<FinderObject> list = di2Var.getList(1);
                kotlin.jvm.internal.o.f(list, "getObject(...)");
                ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
                for (FinderObject finderObject : list) {
                    o30 o30Var = FinderItem.Companion;
                    kotlin.jvm.internal.o.d(finderObject);
                    arrayList.add(dl2.t.f214868a.p(o30Var.a(finderObject, 458752)));
                }
                pVar.setIncrementList(arrayList);
            }
            StringBuilder sb6 = new StringBuilder("[handleResponse] errType:");
            sb6.append(i16);
            sb6.append(" errCode:");
            sb6.append(i17);
            sb6.append(", pullType:");
            sb6.append(pVar.getPullType());
            sb6.append(" incrementList size: ");
            List incrementList = pVar.getIncrementList();
            sb6.append(incrementList != null ? Integer.valueOf(incrementList.size()) : null);
            sb6.append(" hasMore:");
            sb6.append(pVar.getHasMore());
            com.tencent.mm.sdk.platformtools.m2.j("FinderPostTipsUtils", sb6.toString(), null);
        }
        y5.f97203b = pVar;
        if (pVar == null || (s0Var = y5.f97202a) == null) {
            return null;
        }
        ((com.tencent.mm.plugin.finder.feed.model.internal.z0) s0Var).d(pVar);
        return oh5.f0.f319900a;
    }
}
