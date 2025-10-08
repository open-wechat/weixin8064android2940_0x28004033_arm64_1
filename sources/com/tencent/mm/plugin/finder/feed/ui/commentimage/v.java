package com.tencent.mm.plugin.finder.feed.ui.commentimage;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.j2;
import kotlinx.coroutines.flow.m2;

/* loaded from: classes2.dex */
public final class v extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f104146d;

    /* renamed from: e */
    public final /* synthetic */ FinderCommentImageFlowUI f104147e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(FinderCommentImageFlowUI finderCommentImageFlowUI, Continuation continuation) {
        super(2, continuation);
        this.f104147e = finderCommentImageFlowUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v(this.f104147e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((v) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f104146d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            int i17 = FinderCommentImageFlowUI.R;
            FinderCommentImageFlowUI finderCommentImageFlowUI = this.f104147e;
            m2 m2Var = finderCommentImageFlowUI.U6().f104066s;
            u uVar = new u(finderCommentImageFlowUI);
            this.f104146d = 1;
            if (((j2) m2Var).a(uVar, this) == aVar) {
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
