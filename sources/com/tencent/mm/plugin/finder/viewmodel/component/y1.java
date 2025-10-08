package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes2.dex */
public final class y1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n2 f128346d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f128347e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f128348f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(n2 n2Var, Object obj, int i16) {
        super(0);
        this.f128346d = n2Var;
        this.f128347e = obj;
        this.f128348f = i16;
    }

    @Override // di5.a
    public Object invoke() {
        try {
            n2 n2Var = this.f128346d;
            Object item = this.f128347e;
            kotlin.jvm.internal.o.f(item, "$item");
            n2.B3(n2Var, (sf2.r1) item, this.f128348f);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderAddHistoryUIC", "addOrUpdateHistory: addToTaskbar, ", th6);
        }
        return oh5.f0.f319900a;
    }
}
