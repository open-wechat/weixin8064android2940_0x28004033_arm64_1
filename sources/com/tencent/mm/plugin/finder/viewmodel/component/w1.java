package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes.dex */
public final class w1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderObject f128144d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f128145e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f128146f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(FinderObject finderObject, long j16, boolean z16) {
        super(0);
        this.f128144d = finderObject;
        this.f128145e = j16;
        this.f128146f = z16;
    }

    @Override // di5.a
    public Object invoke() {
        return "feedId=" + ah0.v.t(this.f128144d.getId()) + " aid=" + this.f128145e + " hasComponent=" + this.f128146f;
    }
}
