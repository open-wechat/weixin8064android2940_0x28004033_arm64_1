package com.tencent.mm.plugin.finder.extension.reddot;

import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes2.dex */
public final class z1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderObject f100261d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f100262e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(FinderObject finderObject, int i16) {
        super(0);
        this.f100261d = finderObject;
        this.f100262e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        return "redDotFeedId = " + ah0.v.t(a2.f99565b) + ", realShowFeedId=" + ah0.v.t(this.f100261d.getId()) + ", tabType = " + this.f100262e + ", redDotTipsId = " + a2.f99566c;
    }
}
