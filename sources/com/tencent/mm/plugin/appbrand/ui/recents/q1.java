package com.tencent.mm.plugin.appbrand.ui.recents;

import androidx.recyclerview.widget.h2;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes12.dex */
public class q1 implements h2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a2 f84911a;

    public q1(a2 a2Var) {
        this.f84911a = a2Var;
    }

    @Override // androidx.recyclerview.widget.h2
    public void a() {
        synchronized (this.f84911a.f84802w) {
            Iterator it = new HashSet(this.f84911a.f84802w).iterator();
            while (it.hasNext()) {
                ((h2) it.next()).a();
            }
        }
        this.f84911a.L = false;
    }
}
