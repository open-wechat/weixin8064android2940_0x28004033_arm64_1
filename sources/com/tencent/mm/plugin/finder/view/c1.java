package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.view.ViewGroup;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.dd0;

/* loaded from: classes3.dex */
public final class c1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f123900d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ECProductCardView f123901e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ dd0 f123902f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(ECProductCardView eCProductCardView, dd0 dd0Var, Continuation continuation) {
        super(2, continuation);
        this.f123901e = eCProductCardView;
        this.f123902f = dd0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c1(this.f123901e, this.f123902f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f123900d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m1 m1Var = m1.f124601a;
            ECProductCardView eCProductCardView = this.f123901e;
            Context context = eCProductCardView.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            LinkedList list = this.f123902f.getList(20);
            kotlin.jvm.internal.o.f(list, "getShow_box_items(...)");
            ViewGroup showBoxContainer = eCProductCardView.getShowBoxContainer();
            int width = eCProductCardView.getShowBoxContainer().getWidth();
            this.f123900d = 1;
            if (m1Var.e(context, list, showBoxContainer, width, this) == aVar) {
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
