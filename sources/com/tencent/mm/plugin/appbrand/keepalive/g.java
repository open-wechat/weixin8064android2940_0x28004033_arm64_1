package com.tencent.mm.plugin.appbrand.keepalive;

import com.tencent.mm.ipcinvoker.r;

/* loaded from: classes6.dex */
public class g implements r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f79223d;

    public g(Runnable runnable) {
        this.f79223d = runnable;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Runnable runnable = this.f79223d;
        if (runnable != null) {
            runnable.run();
        }
    }
}
