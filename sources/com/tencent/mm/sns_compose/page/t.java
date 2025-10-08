package com.tencent.mm.sns_compose.page;

import java.util.List;
import wq4.q84;

/* loaded from: classes.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f183099d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f183100e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f183101f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(di5.l lVar, List list, int i16) {
        super(0);
        this.f183099d = lVar;
        this.f183100e = list;
        this.f183101f = i16;
    }

    @Override // di5.a
    public Object invoke() {
        String Id = ((q84) this.f183100e.get(this.f183101f)).f408099d;
        kotlin.jvm.internal.o.f(Id, "Id");
        this.f183099d.invoke(Id);
        return oh5.f0.f319900a;
    }
}
