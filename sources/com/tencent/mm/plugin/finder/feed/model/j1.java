package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import qb2.xd;
import wq4.rv1;
import wq4.ua0;

/* loaded from: classes2.dex */
public final class j1 {

    /* renamed from: a */
    public static final j1 f102216a = new j1();

    /* renamed from: b */
    public static final ConcurrentHashMap f102217b = new ConcurrentHashMap();

    /* renamed from: c */
    public static final ConcurrentHashMap f102218c = new ConcurrentHashMap();

    /* renamed from: d */
    public static final List f102219d = Collections.synchronizedList(new ArrayList());

    /* renamed from: e */
    public static final ConcurrentHashMap f102220e = new ConcurrentHashMap();

    /* renamed from: f */
    public static final ConcurrentHashMap f102221f = new ConcurrentHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(String userName, String noticeId, rv1 info) {
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(noticeId, "noticeId");
        kotlin.jvm.internal.o.g(info, "info");
        ConcurrentHashMap concurrentHashMap = f102217b;
        synchronized (concurrentHashMap) {
            g1 g1Var = null;
            com.tencent.mm.sdk.platformtools.m2.j("FinderFeedLiveNoticeCache", "[add] userName:" + userName + " id: " + info.getString(4) + " status: " + info.getInteger(1), null);
            if (concurrentHashMap.containsKey(userName)) {
                ArrayList arrayList = (ArrayList) concurrentHashMap.get(userName);
                if (arrayList != null) {
                    Iterator it = arrayList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (kotlin.jvm.internal.o.b(((g1) next).f102013a.getString(4), noticeId)) {
                            g1Var = next;
                            break;
                        }
                    }
                    g1Var = g1Var;
                }
                if (g1Var == null || !g1Var.a()) {
                    ConcurrentHashMap concurrentHashMap2 = f102217b;
                    ArrayList arrayList2 = (ArrayList) concurrentHashMap2.get(userName);
                    if (arrayList2 != null) {
                        kotlin.jvm.internal.m0.a(arrayList2).remove(g1Var);
                    }
                    ArrayList arrayList3 = (ArrayList) concurrentHashMap2.get(userName);
                    if (arrayList3 != null) {
                        arrayList3.add(new g1(info, 0L, 2, null));
                    }
                }
            } else {
                concurrentHashMap.put(userName, new ArrayList());
                ArrayList arrayList4 = (ArrayList) concurrentHashMap.get(userName);
                if (arrayList4 != null) {
                    arrayList4.add(new g1(info, 0L, 2, null));
                }
            }
        }
    }

    public final void b(String userName, FinderObject info) {
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(info, "info");
        ConcurrentHashMap concurrentHashMap = f102218c;
        synchronized (concurrentHashMap) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderFeedLiveNoticeCache", "[add] userName:".concat(userName), null);
            concurrentHashMap.put(userName, new xd(info, 0L, 2, null));
        }
    }

    public final ua0 c(long j16, boolean z16) {
        ConcurrentHashMap concurrentHashMap = f102221f;
        Integer num = (Integer) concurrentHashMap.get(Long.valueOf(j16));
        ua0 ua0Var = (ua0) f102220e.get(Long.valueOf(j16));
        if (ua0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderFeedLiveNoticeCache", "getDiagnosisData null", null);
            return null;
        }
        if (z16) {
            return ua0Var;
        }
        int integer = ua0Var.getInteger(2);
        if (num != null && num.intValue() == integer) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderFeedLiveNoticeCache", "getDiagnosisData lastIndex: " + num, null);
            return null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderFeedLiveNoticeCache", "getDiagnosisData feedId: " + j16 + ", text: " + ua0Var.getString(1) + ", index: " + ua0Var.getInteger(2), null);
        concurrentHashMap.put(Long.valueOf(j16), Integer.valueOf(ua0Var.getInteger(2)));
        return ua0Var;
    }

    public final rv1 d(String userName) {
        rv1 rv1Var;
        rv1 rv1Var2;
        kotlin.jvm.internal.o.g(userName, "userName");
        ConcurrentHashMap concurrentHashMap = f102217b;
        synchronized (concurrentHashMap) {
            ArrayList arrayList = (ArrayList) concurrentHashMap.get(userName);
            rv1Var = null;
            g1 g1Var = arrayList != null ? (g1) ph5.n0.X(arrayList) : null;
            ArrayList<g1> arrayList2 = (ArrayList) concurrentHashMap.get(userName);
            if (arrayList2 != null) {
                for (g1 g1Var2 : arrayList2) {
                    int integer = 0;
                    int integer2 = g1Var2.f102013a.getInteger(0);
                    if (g1Var != null && (rv1Var2 = g1Var.f102013a) != null) {
                        integer = rv1Var2.getInteger(0);
                    }
                    if (integer2 < integer) {
                        g1Var = g1Var2;
                    }
                }
            }
            if (g1Var != null) {
                if (g1Var.a()) {
                    rv1Var = g1Var.f102013a;
                } else {
                    ArrayList arrayList3 = (ArrayList) f102217b.get(userName);
                    if (arrayList3 != null) {
                        arrayList3.remove(g1Var);
                    }
                }
            }
        }
        return rv1Var;
    }

    public final rv1 e(String userName, String noticeId) {
        rv1 rv1Var;
        g1 g1Var;
        rv1 rv1Var2;
        Object next;
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(noticeId, "noticeId");
        ConcurrentHashMap concurrentHashMap = f102217b;
        synchronized (concurrentHashMap) {
            ArrayList arrayList = (ArrayList) concurrentHashMap.get(userName);
            rv1Var = null;
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (kotlin.jvm.internal.o.b(((g1) next).f102013a.getString(4), noticeId)) {
                        break;
                    }
                }
                g1Var = (g1) next;
            } else {
                g1Var = null;
            }
            StringBuilder sb6 = new StringBuilder();
            sb6.append("[get] userName:");
            sb6.append(userName);
            sb6.append(" id: ");
            sb6.append(noticeId);
            sb6.append(" status: ");
            sb6.append((g1Var == null || (rv1Var2 = g1Var.f102013a) == null) ? -1 : rv1Var2.getInteger(1));
            com.tencent.mm.sdk.platformtools.m2.j("FinderFeedLiveNoticeCache", sb6.toString(), null);
            if (g1Var != null) {
                if (g1Var.a()) {
                    rv1Var = g1Var.f102013a;
                } else {
                    ArrayList arrayList2 = (ArrayList) f102217b.get(userName);
                    if (arrayList2 != null) {
                        arrayList2.remove(g1Var);
                    }
                }
            }
        }
        return rv1Var;
    }

    public final xd f(String userName) {
        xd xdVar;
        kotlin.jvm.internal.o.g(userName, "userName");
        ConcurrentHashMap concurrentHashMap = f102218c;
        synchronized (concurrentHashMap) {
            xd xdVar2 = (xd) concurrentHashMap.get(userName);
            xdVar = null;
            if (xdVar2 != null) {
                if (!(System.currentTimeMillis() - xdVar2.f335144b < 600000)) {
                    f102217b.remove(userName);
                    xdVar2 = null;
                }
                xdVar = xdVar2;
            }
        }
        return xdVar;
    }
}
