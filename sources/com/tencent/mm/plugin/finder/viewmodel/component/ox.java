package com.tencent.mm.plugin.finder.viewmodel.component;

import android.os.Looper;

/* loaded from: classes8.dex */
public final class ox extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qy f127327d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ox(qy qyVar) {
        super(0);
        this.f127327d = qyVar;
    }

    @Override // di5.a
    public Object invoke() {
        return new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper(), new nx(this.f127327d));
    }
}
