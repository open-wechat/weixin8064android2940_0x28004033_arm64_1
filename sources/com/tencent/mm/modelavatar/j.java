package com.tencent.mm.modelavatar;

import com.tencent.mm.sdk.platformtools.k6;

/* loaded from: classes8.dex */
public class j implements de5.h {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k6 f66347d;

    public j(r rVar, k6 k6Var) {
        this.f66347d = k6Var;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "AvatarService#putAsyncTask";
    }

    @Override // java.lang.Runnable
    public void run() {
        k6 k6Var = this.f66347d;
        k6Var.a();
        k6Var.b();
    }
}
