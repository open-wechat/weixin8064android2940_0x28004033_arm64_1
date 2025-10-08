package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class g0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f126404d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r0 f126405e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ IResponse f126406f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(boolean z16, r0 r0Var, IResponse iResponse, Continuation continuation) {
        super(2, continuation);
        this.f126404d = z16;
        this.f126405e = r0Var;
        this.f126406f = iResponse;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g0(this.f126404d, this.f126405e, this.f126406f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        g0 g0Var = (g0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        g0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        androidx.recyclerview.widget.c2 adapter;
        List incrementList;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        boolean z16 = this.f126404d;
        r0 r0Var = this.f126405e;
        if (z16) {
            com.tencent.mm.sdk.platformtools.u2 u2Var = r0.f127568s;
            RecyclerView recyclerView = r0Var.getRlLayout().getRecyclerView();
            IResponse iResponse = this.f126406f;
            if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null && (incrementList = iResponse.getIncrementList()) != null) {
                if (!(!incrementList.isEmpty())) {
                    incrementList = null;
                }
                if (incrementList != null) {
                    int size = r0Var.f127576n.size();
                    r0Var.f127576n.addAll(incrementList);
                    adapter.notifyItemRangeInserted(size, incrementList.size());
                }
            }
            if (iResponse.getHasMore()) {
                r0Var.getRlLayout().f(true);
            } else {
                r0Var.getRlLayout().h();
            }
        } else {
            com.tencent.mm.sdk.platformtools.u2 u2Var2 = r0.f127568s;
            r0Var.getRlLayout().f(false);
        }
        return oh5.f0.f319900a;
    }
}
