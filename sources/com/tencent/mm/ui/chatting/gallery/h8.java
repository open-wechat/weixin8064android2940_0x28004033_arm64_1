package com.tencent.mm.ui.chatting.gallery;

import android.widget.TextView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class h8 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f188994d;

    /* renamed from: e */
    public final /* synthetic */ TextView f188995e;

    /* renamed from: f */
    public final /* synthetic */ String f188996f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h8(TextView textView, String str, Continuation continuation) {
        super(2, continuation);
        this.f188995e = textView;
        this.f188996f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h8(this.f188995e, this.f188996f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f188994d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Object objM = nt0.n8.b().q().m(com.tencent.mm.storage.y2.USERINFO_LOCAL_SIGHT_DEBUGINFO_INT_SYNC, new Integer(0));
            kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Int");
            if (((Integer) objM).intValue() == 1) {
                kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293216c;
                g8 g8Var = new g8(this.f188996f, null);
                this.f188994d = 1;
                obj = kotlinx.coroutines.l.g(o0Var, g8Var, this);
                if (obj == aVar) {
                    return aVar;
                }
            }
            return oh5.f0.f319900a;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        TextView textView = this.f188995e;
        textView.setVisibility(0);
        textView.setText((String) obj);
        return oh5.f0.f319900a;
    }
}
