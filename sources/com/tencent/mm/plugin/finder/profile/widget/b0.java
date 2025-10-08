package com.tencent.mm.plugin.finder.profile.widget;

/* loaded from: classes2.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ d0 f117622d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(d0 d0Var) {
        super(0);
        this.f117622d = d0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f117622d.f117664a.getIntent().getBooleanExtra("KEY_FINDER_SELF_FLAG", false));
    }
}
