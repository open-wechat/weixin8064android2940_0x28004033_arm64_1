package com.tencent.mm.udr;

import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import rg0.j1;

@cv4.b
/* loaded from: classes.dex */
public final class v0 extends bv4.w implements c0 {

    /* renamed from: g, reason: collision with root package name */
    public static final ConcurrentHashMap f184930g = new ConcurrentHashMap();

    /* renamed from: h, reason: collision with root package name */
    public static final CopyOnWriteArrayList f184931h = new CopyOnWriteArrayList();

    /* renamed from: d, reason: collision with root package name */
    public int f184932d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f184933e = oh5.h.a(u0.f184928d);

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f184934f = oh5.h.a(t0.f184927d);

    static {
        Iterable iterableAll = ((zq.c) zq.g.f(wv4.h.class)).all();
        kotlin.jvm.internal.o.f(iterableAll, "all(...)");
        ArrayList arrayList = new ArrayList(ph5.d0.q(iterableAll, 10));
        Iterator it = iterableAll.iterator();
        while (it.hasNext()) {
            arrayList.add((wv4.h) ((zq.q) it.next()).get());
        }
        for (wv4.h hVar : ph5.n0.T(arrayList)) {
            String projectId = hVar.getProjectId();
            if (projectId != null) {
                m2.j("MicroMsg.UDRGlobalConfigFeatureService", "build class:%s for project:%s", hVar.getClass().getName(), projectId);
                f184930g.put(projectId, hVar);
                f184931h.add(projectId);
            }
            List projectIdList = hVar.getProjectIdList();
            List<String> listQ0 = projectIdList != null ? ph5.n0.Q0(projectIdList) : null;
            if (listQ0 != null) {
                for (String str : listQ0) {
                    m2.j("MicroMsg.UDRGlobalConfigFeatureService", "build class:%s for projectId:%s", hVar.getClass().getName(), str);
                    f184930g.put(str, hVar);
                    f184931h.add(str);
                }
            }
        }
    }

    public int aa(String projectId, String name) {
        kotlin.jvm.internal.o.g(projectId, "projectId");
        kotlin.jvm.internal.o.g(name, "name");
        HashMap map = (HashMap) ((oh5.n) this.f184934f).getValue();
        if (map == null) {
            return 14;
        }
        String str = (String) map.get(projectId + '#' + name);
        if (str != null) {
            return Integer.parseInt(str);
        }
        String str2 = (String) map.get(LiteAppCenter.FRAMEWORK_TYPE_BASE);
        if (str2 != null) {
            return Integer.parseInt(str2);
        }
        return 14;
    }

    public r4 da(String name) {
        kotlin.jvm.internal.o.g(name, "name");
        if (this.f184932d == 0) {
            this.f184932d = a3.q() ? j1.b().h() : rg0.m.i();
        }
        int i16 = this.f184932d;
        if (i16 == 0) {
            return null;
        }
        return r4.H(name + '#' + i16);
    }

    public float fa(String projectId, String name) {
        kotlin.jvm.internal.o.g(projectId, "projectId");
        kotlin.jvm.internal.o.g(name, "name");
        HashMap map = (HashMap) ((oh5.n) this.f184933e).getValue();
        if (map == null) {
            return 0.01f;
        }
        String str = (String) map.get(projectId + '#' + name);
        if (str != null) {
            return Float.parseFloat(str);
        }
        String str2 = (String) map.get(LiteAppCenter.FRAMEWORK_TYPE_BASE);
        if (str2 != null) {
            return Float.parseFloat(str2);
        }
        return 0.01f;
    }

    public wv4.h ga(String projectId) {
        kotlin.jvm.internal.o.g(projectId, "projectId");
        ConcurrentHashMap concurrentHashMap = f184930g;
        if (concurrentHashMap.containsKey(projectId)) {
            return (wv4.h) concurrentHashMap.get(projectId);
        }
        if (wk5.i0.w(projectId, "wxalite", false)) {
            return (wv4.h) concurrentHashMap.get("wxalite");
        }
        return null;
    }
}
