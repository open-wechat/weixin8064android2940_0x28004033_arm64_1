package com.tencent.mm.plugin.appbrand.jsapi.auth;

/* loaded from: classes4.dex */
public final /* synthetic */ class l1 implements wd1.j2, kotlin.jvm.internal.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f75160a;

    public l1(y yVar) {
        this.f75160a = yVar;
    }

    @Override // wd1.j2
    public final void a() {
        this.f75160a.f75324c = true;
    }

    @Override // kotlin.jvm.internal.j
    public final oh5.b b() {
        return new kotlin.jvm.internal.m(0, this.f75160a, y.class, "markHadTriggerUserUserAgreementAlert", "markHadTriggerUserUserAgreementAlert()V", 0);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof wd1.j2) && (obj instanceof kotlin.jvm.internal.j)) {
            return kotlin.jvm.internal.o.b(b(), ((kotlin.jvm.internal.j) obj).b());
        }
        return false;
    }

    public final int hashCode() {
        return b().hashCode();
    }
}
