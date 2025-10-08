package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import com.tencent.mm.plugin.finder.storage.FinderItem;

/* loaded from: classes2.dex */
public final class n5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98380d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderItem f98381e;

    public n5(c75.s0 s0Var, FinderItem finderItem) {
        this.f98380d = s0Var;
        this.f98381e = finderItem;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y42.t2 t2Var = y42.t2.f429717a;
        Context context = this.f98380d.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        t2Var.q0(context, this.f98381e);
    }
}
