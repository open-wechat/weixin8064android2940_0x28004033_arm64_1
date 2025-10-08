package com.tencent.mm.plugin.websearch;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes9.dex */
public class b0 implements Comparable {

    /* renamed from: d, reason: collision with root package name */
    public mh4.a f171465d;

    /* renamed from: e, reason: collision with root package name */
    public final ThreadPoolExecutor f171466e = new ThreadPoolExecutor(0, 10, 120, TimeUnit.SECONDS, new ArrayBlockingQueue(32));

    /* renamed from: f, reason: collision with root package name */
    public a0 f171467f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d0 f171468g;

    public b0(d0 d0Var, u uVar) {
        this.f171468g = d0Var;
    }

    public void a(mh4.l1 l1Var) {
        a0 a0Var = this.f171467f;
        if (a0Var != null) {
            a0Var.f171447e = true;
        }
        a0 a0Var2 = new a0(this, null);
        this.f171467f = a0Var2;
        a0Var2.f171446d = l1Var;
        this.f171468g.f171497h = l1Var;
        this.f171466e.execute(this.f171467f);
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        return 0;
    }
}
