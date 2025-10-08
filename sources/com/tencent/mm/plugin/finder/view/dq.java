package com.tencent.mm.plugin.finder.view;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class dq extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f124074d;

    /* renamed from: e */
    public final /* synthetic */ LoadingSwitchBtn f124075e;

    /* renamed from: f */
    public final /* synthetic */ di5.p f124076f;

    /* renamed from: g */
    public final /* synthetic */ boolean f124077g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dq(LoadingSwitchBtn loadingSwitchBtn, di5.p pVar, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f124075e = loadingSwitchBtn;
        this.f124076f = pVar;
        this.f124077g = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new dq(this.f124075e, this.f124076f, this.f124077g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((dq) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f124074d;
        boolean z16 = this.f124077g;
        LoadingSwitchBtn loadingSwitchBtn = this.f124075e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            com.tencent.mm.sdk.platformtools.m2.j(loadingSwitchBtn.R, "startLoading", null);
            qp2.f loadingComponent = loadingSwitchBtn.getLoadingComponent();
            if (loadingComponent != null) {
                loadingComponent.a();
            }
            Boolean boolValueOf = Boolean.valueOf(z16);
            this.f124074d = 1;
            obj = this.f124076f.invoke(boolValueOf, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        qp2.f loadingComponent2 = loadingSwitchBtn.getLoadingComponent();
        if (loadingComponent2 != null) {
            loadingComponent2.b();
        }
        com.tencent.mm.sdk.platformtools.m2.j(loadingSwitchBtn.R, "endLoading", null);
        loadingSwitchBtn.setEnabled(true);
        if (!zBooleanValue) {
            com.tencent.mm.sdk.platformtools.m2.j(loadingSwitchBtn.R, "reset state", null);
            loadingSwitchBtn.setCheck(!z16);
        }
        return oh5.f0.f319900a;
    }
}
