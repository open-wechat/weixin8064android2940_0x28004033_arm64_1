package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class r3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f108050d;

    /* renamed from: e, reason: collision with root package name */
    public int f108051e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s3 f108052f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r3(s3 s3Var, Continuation continuation) {
        super(2, continuation);
        this.f108052f = s3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r3(this.f108052f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        zk2.l lVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f108051e;
        s3 s3Var = this.f108052f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            zk2.d dVar = s3Var.f108211x;
            if (!(dVar instanceof zk2.l)) {
                dVar = null;
            }
            if (dVar != null) {
                this.f108050d = dVar;
                this.f108051e = 1;
                if (dVar.o(null, null, this) == aVar) {
                    return aVar;
                }
                lVar = dVar;
            }
            com.tencent.mm.sdk.platformtools.m2.j(s3Var.f108209v, "playAutoAnimate", null);
            return oh5.f0.f319900a;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        lVar = (zk2.l) this.f108050d;
        ResultKt.throwOnFailure(obj);
        lVar.q();
        com.tencent.mm.sdk.platformtools.m2.j(s3Var.f108209v, "playAutoAnimate", null);
        return oh5.f0.f319900a;
    }
}
