package com.tencent.mm.sns_compose.page;

import com.tencent.mm.sdk.coroutines.LifecycleScope;

/* loaded from: classes12.dex */
public final class f1 extends kotlin.jvm.internal.q implements di5.s {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.x0 f182977d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p1 f182978e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a1.f1 f182979f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.compose.e f182980g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(kotlinx.coroutines.x0 x0Var, p1 p1Var, a1.f1 f1Var, androidx.paging.compose.e eVar) {
        super(5);
        this.f182977d = x0Var;
        this.f182978e = p1Var;
        this.f182979f = f1Var;
        this.f182980g = eVar;
    }

    @Override // di5.s
    public Object v(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        a1.g itemsIndexed = (a1.g) obj;
        int iIntValue = ((Number) obj2).intValue();
        iu4.t tVar = (iu4.t) obj3;
        j1.o oVar = (j1.o) obj4;
        int iIntValue2 = ((Number) obj5).intValue();
        kotlin.jvm.internal.o.g(itemsIndexed, "$this$itemsIndexed");
        Object obj6 = j1.e1.f275590a;
        if (tVar != null) {
            kotlinx.coroutines.x0 x0Var = this.f182977d;
            a1.f1 f1Var = this.f182979f;
            androidx.paging.compose.e eVar = this.f182980g;
            kotlinx.coroutines.l.b(x0Var, null, null, new e1(tVar, tVar, null), 3, null);
            p1 p1Var = this.f182978e;
            LifecycleScope lifecycleScope = p1Var.f183083d;
            kotlin.jvm.internal.o.d(lifecycleScope);
            j1.a(p1Var, f1Var, iIntValue, tVar, eVar, lifecycleScope, oVar, ((iIntValue2 << 3) & y61.h.CTRL_INDEX) | 266248 | 32768);
        }
        return oh5.f0.f319900a;
    }
}
