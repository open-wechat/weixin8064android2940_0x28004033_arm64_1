package com.tencent.mm.plugin.appbrand.utils;

/* loaded from: classes6.dex */
public final class b5 implements c0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q2 f85155a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f85156b;

    public b5(q2 q2Var, boolean z16) {
        this.f85155a = q2Var;
        this.f85156b = z16;
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.c0
    public final void a(String str) {
        if (str == null || str.length() == 0) {
            str = null;
        }
        this.f85155a.a(str, true ^ this.f85156b);
    }
}
