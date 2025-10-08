package com.tencent.mm.plugin.finder.feed.ui.commentimage;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.j2;
import kotlinx.coroutines.flow.m2;

/* loaded from: classes2.dex */
public final class s extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f104134d;

    /* renamed from: e */
    public final /* synthetic */ FinderCommentImageFlowUI f104135e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(FinderCommentImageFlowUI finderCommentImageFlowUI, Continuation continuation) {
        super(2, continuation);
        this.f104135e = finderCommentImageFlowUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s(this.f104135e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((s) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f104134d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            int i17 = FinderCommentImageFlowUI.R;
            FinderCommentImageFlowUI finderCommentImageFlowUI = this.f104135e;
            m2 m2Var = finderCommentImageFlowUI.U6().f104070w;
            r rVar = new r(finderCommentImageFlowUI);
            this.f104134d = 1;
            if (((j2) m2Var).a(rVar, this) == aVar) {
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
