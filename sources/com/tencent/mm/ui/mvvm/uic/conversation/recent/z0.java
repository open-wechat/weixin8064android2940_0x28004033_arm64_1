package com.tencent.mm.ui.mvvm.uic.conversation.recent;

import java.util.HashMap;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;

/* loaded from: classes.dex */
public final class z0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f196219d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h2 f196220e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f196221f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d1 f196222g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ HashMap f196223h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h2 f196224i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(h2 h2Var, List list, d1 d1Var, HashMap map, h2 h2Var2, Continuation continuation) {
        super(2, continuation);
        this.f196220e = h2Var;
        this.f196221f = list;
        this.f196222g = d1Var;
        this.f196223h = map;
        this.f196224i = h2Var2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z0(this.f196220e, this.f196221f, this.f196222g, this.f196223h, this.f196224i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((z0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f196219d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            y0 y0Var = new y0(this.f196221f, this.f196222g, this.f196223h, this.f196224i);
            this.f196219d = 1;
            if (this.f196220e.a(y0Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new oh5.d();
    }
}
