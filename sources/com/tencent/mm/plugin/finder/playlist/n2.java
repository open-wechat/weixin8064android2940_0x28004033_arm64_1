package com.tencent.mm.plugin.finder.playlist;

import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class n2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ q2 f115473d;

    /* renamed from: e */
    public final /* synthetic */ int f115474e;

    /* renamed from: f */
    public final /* synthetic */ List f115475f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(q2 q2Var, int i16, List list, Continuation continuation) {
        super(2, continuation);
        this.f115473d = q2Var;
        this.f115474e = i16;
        this.f115475f = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n2(this.f115473d, this.f115474e, this.f115475f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        n2 n2Var = (n2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        n2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        WxRecyclerAdapter wxRecyclerAdapter = this.f115473d.f115501d;
        if (wxRecyclerAdapter == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        wxRecyclerAdapter.notifyItemRangeInserted(this.f115474e, this.f115475f.size());
        q2 q2Var = this.f115473d;
        t2 t2Var = q2Var.f115500c;
        if (t2Var == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        t2Var.d().f(true);
        if (!q2Var.f115506i) {
            t2 t2Var2 = q2Var.f115500c;
            if (t2Var2 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            t2Var2.d().E(true);
        }
        return oh5.f0.f319900a;
    }
}
