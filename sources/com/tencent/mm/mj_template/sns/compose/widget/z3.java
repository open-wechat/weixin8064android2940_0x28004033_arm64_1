package com.tencent.mm.mj_template.sns.compose.widget;

import com.tencent.maas.model.MJTemplateInfo;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class z3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f66243d;

    /* renamed from: e, reason: collision with root package name */
    public int f66244e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MJTemplateInfo f66245f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ j1.u2 f66246g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z3(MJTemplateInfo mJTemplateInfo, j1.u2 u2Var, Continuation continuation) {
        super(2, continuation);
        this.f66245f = mJTemplateInfo;
        this.f66246g = u2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z3(this.f66245f, this.f66246g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((z3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        j1.u2 u2Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f66244e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            MJTemplateInfo mJTemplateInfo = this.f66245f;
            String previewImageWxAMURL = mJTemplateInfo.getPreviewImageWxAMURL();
            kotlin.jvm.internal.o.f(previewImageWxAMURL, "getPreviewImageWxAMURL(...)");
            String previewImageGifURL = mJTemplateInfo.getPreviewImageGifURL();
            kotlin.jvm.internal.o.f(previewImageGifURL, "getPreviewImageGifURL(...)");
            j1.u2 u2Var2 = this.f66246g;
            this.f66243d = u2Var2;
            this.f66244e = 1;
            obj = kotlinx.coroutines.l.g(kotlinx.coroutines.p1.f293216c, new ws0.c(previewImageGifURL, previewImageWxAMURL, null), this);
            if (obj == aVar) {
                return aVar;
            }
            u2Var = u2Var2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            u2Var = (j1.u2) this.f66243d;
            ResultKt.throwOnFailure(obj);
        }
        u2Var.setValue((com.tencent.mm.plugin.gif.b) obj);
        return oh5.f0.f319900a;
    }
}
