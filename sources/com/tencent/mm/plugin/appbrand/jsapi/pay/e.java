package com.tencent.mm.plugin.appbrand.jsapi.pay;

import android.content.Intent;

/* loaded from: classes8.dex */
public final class e implements ue.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77724a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ue.k f77725b;

    public e(int i16, ue.k kVar) {
        this.f77724a = i16;
        this.f77725b = kVar;
    }

    @Override // ue.l
    public final boolean a(int i16, int i17, Intent intent) {
        if (this.f77724a != i16) {
            return false;
        }
        this.f77725b.onResult(i17, intent);
        return true;
    }
}
