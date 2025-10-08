package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class x8 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ b9 f128266d;

    /* renamed from: e */
    public final /* synthetic */ int f128267e;

    /* renamed from: f */
    public final /* synthetic */ List f128268f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x8(b9 b9Var, int i16, List list, Continuation continuation) {
        super(2, continuation);
        this.f128266d = b9Var;
        this.f128267e = i16;
        this.f128268f = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x8(this.f128266d, this.f128267e, this.f128268f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        x8 x8Var = (x8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        x8Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        b9 b9Var = this.f128266d;
        WxRecyclerAdapter wxRecyclerAdapter = b9Var.f125844m;
        if (wxRecyclerAdapter == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        wxRecyclerAdapter.notifyItemRangeInserted(this.f128267e, this.f128268f.size());
        b9Var.getRlLayout().f(true);
        if (!b9Var.f125848q) {
            b9Var.getRlLayout().E(true);
        }
        return oh5.f0.f319900a;
    }
}
