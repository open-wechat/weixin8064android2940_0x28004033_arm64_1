package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import wq4.rv1;

/* loaded from: classes3.dex */
public final class k1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f114837d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f114838e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ rv1 f114839f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(l1 l1Var, String str, rv1 rv1Var) {
        super(2);
        this.f114837d = l1Var;
        this.f114838e = str;
        this.f114839f = rv1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        ((Boolean) obj2).booleanValue();
        ko2.e0 e0VarQ = this.f114837d.q();
        String username = this.f114838e;
        kotlin.jvm.internal.o.f(username, "$username");
        rv1 noticeInfo = this.f114839f;
        kotlin.jvm.internal.o.f(noticeInfo, "$noticeInfo");
        e0VarQ.w(username, noticeInfo, null);
        return oh5.f0.f319900a;
    }
}
