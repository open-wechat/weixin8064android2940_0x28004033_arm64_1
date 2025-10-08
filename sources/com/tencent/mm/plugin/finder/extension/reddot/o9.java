package com.tencent.mm.plugin.finder.extension.reddot;

/* loaded from: classes9.dex */
public final class o9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f99969d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pp2.h9 f99970e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f99971f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o9(boolean z16, pp2.h9 h9Var, kotlin.jvm.internal.h0 h0Var) {
        super(0);
        this.f99969d = z16;
        this.f99970e = h9Var;
        this.f99971f = h0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f99969d + '_' + ((Object) this.f99970e.f329474d) + '_' + ((ra) this.f99971f.f292782d).field_tips_uuid;
    }
}
