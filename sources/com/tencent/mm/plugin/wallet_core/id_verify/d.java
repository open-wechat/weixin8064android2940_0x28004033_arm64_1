package com.tencent.mm.plugin.wallet_core.id_verify;

import android.app.Activity;
import android.os.Bundle;
import wq4.n75;

/* loaded from: classes10.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f169332d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f169333e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bundle f169334f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a f169335g;

    public d(a aVar, Activity activity, com.tencent.mm.modelbase.f fVar, Bundle bundle) {
        this.f169335g = aVar;
        this.f169332d = activity;
        this.f169333e = fVar;
        this.f169334f = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.wallet_core.utils.y1.d(this.f169332d, ((n75) this.f169333e.f66523d).f405463g, null, null, null, new b(this));
    }
}
