package com.tencent.mm.plugin.finder.service;

import java.util.List;
import pp2.h5;

/* loaded from: classes9.dex */
public final class i1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h5 f118631d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(h5 h5Var) {
        super(1);
        this.f118631d = h5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        List it = (List) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f118631d.onDone(it);
        return oh5.f0.f319900a;
    }
}
