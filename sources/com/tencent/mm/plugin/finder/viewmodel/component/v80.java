package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes2.dex */
public final class v80 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Class f128079d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f128080e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v80(Class cls, kotlin.jvm.internal.f0 f0Var) {
        super(1);
        this.f128079d = cls;
        this.f128080e = f0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        xm2.o9 it = (xm2.o9) obj;
        kotlin.jvm.internal.o.g(it, "it");
        Class cls = this.f128079d;
        if (cls == null || cls.isAssignableFrom(it.getClass())) {
            this.f128080e.f292775d++;
        }
        return Boolean.FALSE;
    }
}
