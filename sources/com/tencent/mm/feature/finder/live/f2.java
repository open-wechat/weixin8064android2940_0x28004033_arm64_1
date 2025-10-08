package com.tencent.mm.feature.finder.live;

import android.content.Context;
import wq4.q32;

/* loaded from: classes.dex */
public final class f2 implements i62.h0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f62838a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.l f62839b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f62840c;

    public f2(Context context, di5.l lVar, int i16) {
        this.f62838a = context;
        this.f62839b = lVar;
        this.f62840c = i16;
    }

    @Override // i62.h0
    public void a(int i16, int i17, String str) {
        ah0.v.V(new d2(this.f62839b, str, this.f62838a));
    }

    @Override // i62.h0
    public void b(q32 resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        ah0.v.V(new e2(this.f62838a, this.f62839b, this.f62840c));
    }
}
