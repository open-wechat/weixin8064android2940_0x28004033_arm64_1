package com.tencent.mm.plugin.finder.live.viewmodel;

import com.tencent.mm.protocal.protobuf.FinderMedia;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class d0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f110562d;

    /* renamed from: e */
    public final /* synthetic */ tb2.e f110563e;

    /* renamed from: f */
    public final /* synthetic */ a1 f110564f;

    /* renamed from: g */
    public final /* synthetic */ FinderMedia f110565g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(tb2.e eVar, a1 a1Var, FinderMedia finderMedia, Continuation continuation) {
        super(2, continuation);
        this.f110563e = eVar;
        this.f110564f = a1Var;
        this.f110565g = finderMedia;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d0(this.f110563e, this.f110564f, this.f110565g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f110562d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            md2.k4 k4Var = md2.k4.f304092a;
            a1 a1Var = this.f110564f;
            FinderMedia finderMedia = this.f110565g;
            tb2.e eVar = this.f110563e;
            c0 c0Var = new c0(eVar, a1Var, finderMedia);
            this.f110562d = 1;
            if (k4Var.t2(eVar, c0Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
