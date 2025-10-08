package com.tencent.mm.plugin.finder.extension.reddot;

import java.util.List;
import wq4.kr2;

/* loaded from: classes5.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f100223d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(List list) {
        super(1);
        this.f100223d = list;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return Boolean.valueOf(!ph5.n0.M(this.f100223d, ((kr2) obj).f403377i));
    }
}
