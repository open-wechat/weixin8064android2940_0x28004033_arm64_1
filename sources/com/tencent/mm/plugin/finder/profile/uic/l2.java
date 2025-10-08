package com.tencent.mm.plugin.finder.profile.uic;

/* loaded from: classes2.dex */
public final class l2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ n2 f117040d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(n2 n2Var) {
        super(0);
        this.f117040d = n2Var;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f117040d.getIntent().getBooleanExtra("KEY_FINDER_SELF_FLAG", false));
    }
}
