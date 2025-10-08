package com.tencent.mm.plugin.wallet_core.id_verify;

import android.app.Activity;
import wq4.n75;

/* loaded from: classes10.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f169345d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f169346e;

    public e(a aVar, Activity activity, com.tencent.mm.modelbase.f fVar) {
        this.f169345d = activity;
        this.f169346e = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.wallet_core.utils.y1.c(this.f169345d, ((n75) this.f169346e.f66523d).f405463g, null);
    }
}
