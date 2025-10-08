package com.tencent.mm.plugin.finder.convert;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class t1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f98871d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f98872e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f98873f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(RecyclerView recyclerView, int i16, int i17, Continuation continuation) {
        super(2, continuation);
        this.f98871d = recyclerView;
        this.f98872e = i16;
        this.f98873f = i17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t1(this.f98871d, this.f98872e, this.f98873f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        androidx.recyclerview.widget.c2 adapter = this.f98871d.getAdapter();
        if (adapter == null) {
            return null;
        }
        adapter.notifyItemRangeChanged(this.f98872e, this.f98873f);
        return oh5.f0.f319900a;
    }
}
