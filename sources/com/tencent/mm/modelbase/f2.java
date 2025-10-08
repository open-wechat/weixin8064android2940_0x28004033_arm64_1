package com.tencent.mm.modelbase;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public class f2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f66526d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f66527e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f66528f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ n1 f66529g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ s1 f66530h;

    public f2(s1 s1Var, int i16, int i17, String str, n1 n1Var) {
        this.f66530h = s1Var;
        this.f66526d = i16;
        this.f66527e = i17;
        this.f66528f = str;
        this.f66529g = n1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        Set set = (Set) ((HashMap) this.f66530h.f66674i).get(-1);
        if (set == null || set.size() <= 0) {
            return;
        }
        HashSet hashSet = new HashSet();
        synchronized (set) {
            hashSet.addAll(set);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            u0 u0Var = (u0) it.next();
            if (u0Var != null && set.contains(u0Var)) {
                u0Var.onSceneEnd(this.f66526d, this.f66527e, this.f66528f, this.f66529g);
            }
        }
    }
}
