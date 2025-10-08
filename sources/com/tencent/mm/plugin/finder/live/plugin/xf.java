package com.tencent.mm.plugin.finder.live.plugin;

import android.app.Activity;
import android.content.Context;

/* loaded from: classes3.dex */
public final class xf implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vf f108997d;

    public xf(vf vfVar) {
        this.f108997d = vfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.f108997d.f3734d.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) context).finish();
    }
}
