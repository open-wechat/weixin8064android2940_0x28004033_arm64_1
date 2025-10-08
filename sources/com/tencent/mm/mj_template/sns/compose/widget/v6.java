package com.tencent.mm.mj_template.sns.compose.widget;

import java.util.List;

/* loaded from: classes6.dex */
public final class v6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f66189d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l7 f66190e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v6(List list, l7 l7Var) {
        super(1);
        this.f66189d = list;
        this.f66190e = l7Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        a1.u0 LazyRow = (a1.u0) obj;
        kotlin.jvm.internal.o.g(LazyRow, "$this$LazyRow");
        List list = this.f66189d;
        a1.r0.b(LazyRow, list.size(), new q6(list), null, q1.i.c(-1228641848, true, new u6(list, this.f66190e)), 4, null);
        return oh5.f0.f319900a;
    }
}
