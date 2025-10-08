package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import wq4.ws2;

/* loaded from: classes2.dex */
public final class kw implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f126944a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ mw f126945b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f126946c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderItem f126947d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.protobuf.g f126948e;

    public kw(String str, mw mwVar, String str2, FinderItem finderItem, com.tencent.mm.protobuf.g gVar) {
        this.f126944a = str;
        this.f126945b = mwVar;
        this.f126946c = str2;
        this.f126947d = finderItem;
        this.f126948e = gVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        Object next;
        String str;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            cl2.g0 g0Var = cl2.g0.f24678a;
            String userName = this.f126944a;
            ws2 ws2Var = (ws2) fVar.f66523d;
            kotlin.jvm.internal.o.g(userName, "userName");
            synchronized (g0Var) {
                Map map = cl2.g0.f24679b;
                if (map.containsKey(userName)) {
                    cl2.f0 f0Var = (cl2.f0) ((LinkedHashMap) map).get(userName);
                    if (f0Var != null) {
                        f0Var.f24675c = ws2Var;
                    }
                } else {
                    if (map.size() >= cl2.g0.f24680c) {
                        Iterator it = ((LinkedHashMap) map).entrySet().iterator();
                        if (it.hasNext()) {
                            next = it.next();
                            if (it.hasNext()) {
                                long j16 = ((cl2.f0) ((Map.Entry) next).getValue()).f24673a;
                                do {
                                    Object next2 = it.next();
                                    long j17 = ((cl2.f0) ((Map.Entry) next2).getValue()).f24673a;
                                    if (j16 > j17) {
                                        next = next2;
                                        j16 = j17;
                                    }
                                } while (it.hasNext());
                            }
                        } else {
                            next = null;
                        }
                        Map.Entry entry = (Map.Entry) next;
                        if (entry != null && (str = (String) entry.getKey()) != null) {
                        }
                    }
                    Map map2 = cl2.g0.f24679b;
                    cl2.f0 f0Var2 = new cl2.f0(0L, null, null, null, 15, null);
                    f0Var2.f24675c = ws2Var;
                    map2.put(userName, f0Var2);
                }
            }
            kotlinx.coroutines.q2 q2Var = this.f126945b.f127132g;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
            mw mwVar = this.f126945b;
            mwVar.f127132g = d05.e.launch$default(mwVar, null, null, new jw(fVar, mwVar, this.f126944a, this.f126946c, this.f126947d, this.f126948e, null), 3, null);
        }
        return oh5.f0.f319900a;
    }
}
