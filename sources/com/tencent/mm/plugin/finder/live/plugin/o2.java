package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;
import wq4.t91;
import wq4.u91;

/* loaded from: classes.dex */
public final class o2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public int f107671d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l3 f107672e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t91 f107673f;

    public o2(l3 l3Var, t91 t91Var) {
        this.f107672e = l3Var;
        this.f107673f = t91Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        t91 t91Var = this.f107673f;
        Object obj = t91Var.getList(0).get(this.f107671d);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        l3 l3Var = this.f107672e;
        l3Var.x1((u91) obj);
        this.f107671d = (this.f107671d + 1) % t91Var.getList(0).size();
        l3Var.L.postDelayed(this, (t91Var.getInteger(1) > 0 ? Integer.valueOf(t91Var.getInteger(1)) : Float.valueOf(1000.0f)).longValue());
    }
}
