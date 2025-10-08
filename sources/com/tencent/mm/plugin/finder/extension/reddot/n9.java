package com.tencent.mm.plugin.finder.extension.reddot;

/* loaded from: classes9.dex */
public final class n9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f99947d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pp2.h9 f99948e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f99949f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n9(boolean z16, pp2.h9 h9Var, kotlin.jvm.internal.h0 h0Var) {
        super(0);
        this.f99947d = z16;
        this.f99948e = h9Var;
        this.f99949f = h0Var;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f99947d);
        sb6.append('_');
        sb6.append((Object) this.f99948e.f329474d);
        sb6.append('_');
        ra raVar = (ra) this.f99949f.f292782d;
        sb6.append(raVar != null ? raVar.field_tips_uuid : null);
        return sb6.toString();
    }
}
