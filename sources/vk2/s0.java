package vk2;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class s0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f383892d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(m82.h hVar, Continuation continuation) {
        super(2, continuation);
        this.f383892d = hVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s0(this.f383892d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        s0 s0Var = (s0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        s0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m2.j("Finder.LiveShoppingListAdapter", "FinderLiveGetProductPromoteReplayWidgetRequest failed", null);
        return oh5.f0.f319900a;
    }
}
