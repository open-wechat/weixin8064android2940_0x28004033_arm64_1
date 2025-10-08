package com.tencent.mm.plugin.finder.extension.reddot;

import wq4.ms0;

/* loaded from: classes4.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ms0 f99951d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f99952e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f99953f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(ms0 ms0Var, int i16, int i17) {
        super(0);
        this.f99951d = ms0Var;
        this.f99952e = i16;
        this.f99953f = i17;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("cmdId=");
        ms0 ms0Var = this.f99951d;
        sb6.append(ms0Var.getInteger(0));
        sb6.append(" selector=");
        sb6.append(this.f99952e);
        sb6.append(" scene=");
        sb6.append(this.f99953f);
        sb6.append(", ");
        sb6.append(ms0Var.getString(2));
        return sb6.toString();
    }
}
