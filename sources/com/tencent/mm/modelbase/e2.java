package com.tencent.mm.modelbase;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes13.dex */
public class e2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n1 f66514d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f66515e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f66516f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f66517g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ s1 f66518h;

    public e2(s1 s1Var, n1 n1Var, int i16, int i17, String str) {
        this.f66518h = s1Var;
        this.f66514d = n1Var;
        this.f66515e = i16;
        this.f66516f = i17;
        this.f66517g = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        zq.g.c(j1.class, Integer.valueOf(this.f66514d.getType()), new c2(this));
        zq.g.c(j1.class, -1, new d2(this));
        Set set = (Set) ((HashMap) this.f66518h.f66674i).get(Integer.valueOf(this.f66514d.getType()));
        if (set != null && set.size() > 0) {
            HashSet hashSet = new HashSet();
            synchronized (set) {
                hashSet.addAll(set);
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                u0 u0Var = (u0) it.next();
                if (u0Var != null && set.contains(u0Var)) {
                    u0Var.onSceneEnd(this.f66515e, this.f66516f, this.f66517g, this.f66514d);
                }
            }
        }
        Set set2 = (Set) ((HashMap) this.f66518h.f66674i).get(-1);
        if (set2 == null || set2.size() <= 0) {
            return;
        }
        HashSet hashSet2 = new HashSet();
        synchronized (set2) {
            hashSet2.addAll(set2);
        }
        Iterator it5 = hashSet2.iterator();
        while (it5.hasNext()) {
            u0 u0Var2 = (u0) it5.next();
            if (u0Var2 != null && set2.contains(u0Var2)) {
                u0Var2.onSceneEnd(this.f66515e, this.f66516f, this.f66517g, this.f66514d);
            }
        }
    }
}
