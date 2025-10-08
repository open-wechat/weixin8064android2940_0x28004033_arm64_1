package com.tencent.mm.plugin.finder.playlist;

import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class k1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f115431d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t1 f115432e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f115433f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(boolean z16, t1 t1Var, List list, Continuation continuation) {
        super(2, continuation);
        this.f115431d = z16;
        this.f115432e = t1Var;
        this.f115433f = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k1(this.f115431d, this.f115432e, this.f115433f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        k1 k1Var = (k1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        k1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        boolean z16 = this.f115431d;
        List list = this.f115433f;
        t1 t1Var = this.f115432e;
        if (z16) {
            int size = t1Var.f115525b.f115399a.size();
            t1Var.f115525b.f115399a.addAll(list);
            WxRecyclerAdapter wxRecyclerAdapter = t1Var.f115529f;
            if (wxRecyclerAdapter == null) {
                kotlin.jvm.internal.o.o("adapter");
                throw null;
            }
            wxRecyclerAdapter.notifyItemRangeInserted(size, list.size());
        } else {
            t1Var.f115525b.f115399a.addAll(0, list);
            WxRecyclerAdapter wxRecyclerAdapter2 = t1Var.f115529f;
            if (wxRecyclerAdapter2 == null) {
                kotlin.jvm.internal.o.o("adapter");
                throw null;
            }
            wxRecyclerAdapter2.notifyDataSetChanged();
        }
        t1Var.g(z16, list.size());
        return oh5.f0.f319900a;
    }
}
