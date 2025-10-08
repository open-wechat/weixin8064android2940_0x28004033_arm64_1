package com.tencent.mm.mj_template.sns.compose.widget;

import wq4.ow5;

/* loaded from: classes6.dex */
public final class t1 extends kotlin.jvm.internal.q implements di5.s {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f66137d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s2 f66138e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j1.d5 f66139f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(float f16, s2 s2Var, j1.d5 d5Var) {
        super(5);
        this.f66137d = f16;
        this.f66138e = s2Var;
        this.f66139f = d5Var;
    }

    @Override // di5.s
    public Object v(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        a1.g itemsIndexed = (a1.g) obj;
        ((Number) obj2).intValue();
        e1 e1Var = (e1) obj3;
        j1.o oVar = (j1.o) obj4;
        ((Number) obj5).intValue();
        kotlin.jvm.internal.o.g(itemsIndexed, "$this$itemsIndexed");
        Object obj6 = j1.e1.f275590a;
        if (e1Var != null) {
            float f16 = this.f66137d;
            ow5 ow5Var = (ow5) e1Var.f65831a;
            String str = ow5Var.f406857g;
            String str2 = str == null ? "" : str;
            String str3 = ow5Var.f406858h;
            String str4 = str3 == null ? "" : str3;
            r1 r1Var = new r1(ow5Var);
            boolean zB = kotlin.jvm.internal.o.b(((ow5) ((e1) this.f66139f.getValue()).f65831a).f406854d, ow5Var.f406854d);
            s2 s2Var = this.f66138e;
            n2.e(f16, str2, str4, r1Var, zB, s2Var.f66124o, new s1(s2Var, e1Var), oVar, 0, 0);
        }
        return oh5.f0.f319900a;
    }
}
