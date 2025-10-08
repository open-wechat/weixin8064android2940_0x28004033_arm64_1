package com.tencent.mm.sns_compose.page;

import java.util.List;
import wq4.q84;

/* loaded from: classes.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f183086d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f183087e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(di5.l lVar, List list) {
        super(0);
        this.f183086d = lVar;
        this.f183087e = list;
    }

    @Override // di5.a
    public Object invoke() {
        String Id = ((q84) this.f183087e.get(0)).f408099d;
        kotlin.jvm.internal.o.f(Id, "Id");
        this.f183086d.invoke(Id);
        return oh5.f0.f319900a;
    }
}
