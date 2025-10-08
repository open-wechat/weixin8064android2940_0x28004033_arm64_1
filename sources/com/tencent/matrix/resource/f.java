package com.tencent.matrix.resource;

import android.content.Intent;

/* loaded from: classes11.dex */
public final class f implements g {

    /* renamed from: a, reason: collision with root package name */
    public final Intent f34358a;

    /* renamed from: b, reason: collision with root package name */
    public final int f34359b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MatrixJobIntentService f34360c;

    public f(MatrixJobIntentService matrixJobIntentService, Intent intent, int i16) {
        this.f34360c = matrixJobIntentService;
        this.f34358a = intent;
        this.f34359b = i16;
    }

    @Override // com.tencent.matrix.resource.g
    public void complete() {
        this.f34360c.stopSelf(this.f34359b);
    }

    @Override // com.tencent.matrix.resource.g
    public Intent getIntent() {
        return this.f34358a;
    }
}
