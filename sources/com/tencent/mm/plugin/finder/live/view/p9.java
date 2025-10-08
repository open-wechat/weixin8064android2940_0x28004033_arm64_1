package com.tencent.mm.plugin.finder.live.view;

import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class p9 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f110216d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.h0 f110217e;

    /* renamed from: f */
    public final /* synthetic */ FinderLiveProductRecordView f110218f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p9(kotlin.jvm.internal.h0 h0Var, FinderLiveProductRecordView finderLiveProductRecordView, Continuation continuation) {
        super(2, continuation);
        this.f110217e = h0Var;
        this.f110218f = finderLiveProductRecordView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p9(this.f110217e, this.f110218f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f110216d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f110216d = 1;
            if (kotlinx.coroutines.j1.b(1000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        FinderLiveProductRecordView finderLiveProductRecordView = this.f110218f;
        this.f110217e.f292782d = com.tencent.mm.ui.widget.dialog.r3.g(finderLiveProductRecordView.getContext(), finderLiveProductRecordView.getContext().getString(R.string.ggc), false, 0, null);
        return oh5.f0.f319900a;
    }
}
