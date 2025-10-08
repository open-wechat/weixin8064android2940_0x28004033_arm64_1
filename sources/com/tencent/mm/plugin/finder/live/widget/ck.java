package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class ck extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f111446d;

    /* renamed from: e */
    public final /* synthetic */ View f111447e;

    /* renamed from: f */
    public final /* synthetic */ dk f111448f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ck(View view, dk dkVar, Continuation continuation) {
        super(2, continuation);
        this.f111447e = view;
        this.f111448f = dkVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ck(this.f111447e, this.f111448f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((ck) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f111446d;
        dk dkVar = this.f111448f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            int[] iArr = new int[2];
            View view = this.f111447e;
            view.getLocationOnScreen(iArr);
            oh5.l lVarA = dkVar.a(view, iArr);
            dkVar.showAtLocation(view, 0, ((Number) lVarA.f319907d).intValue(), ((Number) lVarA.f319908e).intValue());
            dkVar.f111600f.invoke();
            dkVar.getContentView().setOnClickListener(new bk(dkVar));
            long j16 = dkVar.f111597c;
            this.f111446d = 1;
            if (kotlinx.coroutines.j1.b(j16, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        dkVar.dismiss();
        dkVar.f111599e.invoke();
        return oh5.f0.f319900a;
    }
}
