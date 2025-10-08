package com.tencent.mm.ui.chatting.gallery;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class k9 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ w9 f189078d;

    /* renamed from: e */
    public final /* synthetic */ int f189079e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k9(w9 w9Var, int i16, Continuation continuation) {
        super(2, continuation);
        this.f189078d = w9Var;
        this.f189079e = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k9(this.f189078d, this.f189079e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        k9 k9Var = (k9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        k9Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        aw0.t2 t2VarG = aw0.b3.g(this.f189078d.f189496s);
        if (t2VarG != null) {
            int i16 = t2VarG.f9976m;
            int i17 = this.f189079e;
            if (i16 <= 0 || Math.abs(i16 - i17) > 2) {
                t2VarG.f9976m = i17;
                t2VarG.U = 4096;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoLogic", "repair video duration ret %b, duration[%d, %d]", Boolean.valueOf(aw0.b3.R(t2VarG)), Integer.valueOf(i16), Integer.valueOf(i17));
            }
        }
        return oh5.f0.f319900a;
    }
}
