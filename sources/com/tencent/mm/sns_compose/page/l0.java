package com.tencent.mm.sns_compose.page;

import j1.p4;
import java.util.Iterator;

/* loaded from: classes12.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f183038d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f183039e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a1.f1 f183040f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.compose.e f183041g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ iu4.t f183042h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(int i16, int i17, a1.f1 f1Var, androidx.paging.compose.e eVar, iu4.t tVar) {
        super(0);
        this.f183038d = i16;
        this.f183039e = i17;
        this.f183040f = f1Var;
        this.f183041g = eVar;
        this.f183042h = tVar;
    }

    @Override // di5.a
    public Object invoke() {
        iu4.t tVar;
        a1.f1 listState = this.f183040f;
        kotlin.jvm.internal.o.g(listState, "listState");
        androidx.paging.compose.e items = this.f183041g;
        kotlin.jvm.internal.o.g(items, "items");
        iu4.t tVar2 = null;
        if (!listState.b()) {
            a1.h0 h0VarF = listState.f();
            Iterator it = h0VarF.b().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                a1.q0 q0Var = (a1.q0) ((a1.n) it.next());
                int i16 = q0Var.f296b;
                if (i16 <= 0 || i16 >= items.c()) {
                    tVar = null;
                } else {
                    tVar = (iu4.t) ((z4.u0) ((p4) items.f7392b).getValue()).get(i16 - 1);
                }
                if (tVar != null && (tVar instanceof iu4.s)) {
                    int iF = h0VarF.f();
                    int i17 = q0Var.f295a;
                    if (iF - i17 < this.f183039e) {
                        break;
                    }
                    if (i17 > (-this.f183038d)) {
                        tVar2 = tVar;
                        break;
                    }
                }
            }
        }
        return Boolean.valueOf(kotlin.jvm.internal.o.b(tVar2, this.f183042h));
    }
}
