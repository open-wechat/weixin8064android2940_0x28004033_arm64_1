package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class p7 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ t7 f127355d;

    /* renamed from: e */
    public final /* synthetic */ int f127356e;

    /* renamed from: f */
    public final /* synthetic */ List f127357f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p7(t7 t7Var, int i16, List list, Continuation continuation) {
        super(2, continuation);
        this.f127355d = t7Var;
        this.f127356e = i16;
        this.f127357f = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p7(this.f127355d, this.f127356e, this.f127357f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        p7 p7Var = (p7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        p7Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        t7 t7Var = this.f127355d;
        WxRecyclerAdapter wxRecyclerAdapter = t7Var.f127876m;
        if (wxRecyclerAdapter == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        wxRecyclerAdapter.notifyItemRangeInserted(this.f127356e, this.f127357f.size());
        t7Var.getRlLayout().f(true);
        if (!t7Var.f127881r) {
            t7Var.getRlLayout().E(true);
        }
        return oh5.f0.f319900a;
    }
}
