package com.tencent.mm.plugin.appbrand.utils;

/* loaded from: classes3.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f85259d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Runnable f85260e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Runnable f85261f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(int i16, Runnable runnable, Runnable runnable2) {
        super(0);
        this.f85259d = i16;
        this.f85260e = runnable;
        this.f85261f = runnable2;
    }

    @Override // di5.a
    public Object invoke() {
        if (this.f85259d == 0) {
            Runnable runnable = this.f85260e;
            if (runnable != null) {
                runnable.run();
            }
        } else {
            Runnable runnable2 = this.f85261f;
            if (runnable2 != null) {
                runnable2.run();
            }
        }
        return oh5.f0.f319900a;
    }
}
