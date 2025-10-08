package com.tencent.mm.mj_template.sns.compose.widget;

/* loaded from: classes6.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final j1.u2 f66097a;

    public r(boolean z16, String templateId, String tag) {
        kotlin.jvm.internal.o.g(templateId, "templateId");
        kotlin.jvm.internal.o.g(tag, "tag");
        this.f66097a = j1.r4.c(Boolean.valueOf(z16), null, 2, null);
    }

    public final boolean a() {
        return ((Boolean) ((j1.p4) this.f66097a).getValue()).booleanValue();
    }

    public final void b(boolean z16) {
        j1.u2 u2Var = this.f66097a;
        ((Boolean) ((j1.p4) u2Var).getValue()).booleanValue();
        ((j1.p4) u2Var).setValue(Boolean.valueOf(z16));
    }
}
