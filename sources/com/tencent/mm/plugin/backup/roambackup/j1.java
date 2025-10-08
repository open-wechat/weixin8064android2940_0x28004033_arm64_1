package com.tencent.mm.plugin.backup.roambackup;

/* loaded from: classes7.dex */
public final class j1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f87214d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(kotlin.jvm.internal.h0 h0Var) {
        super(1);
        this.f87214d = h0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean z16;
        jh1.j0 it = (jh1.j0) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if (it instanceof jh1.f0) {
            this.f87214d.f292782d = it;
            z16 = true;
        } else {
            z16 = false;
        }
        return Boolean.valueOf(z16);
    }
}
