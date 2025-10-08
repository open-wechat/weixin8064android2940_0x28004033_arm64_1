package com.tencent.mm.plugin.sns.ui.widget;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.g3;

/* loaded from: classes3.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f161301d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f161302e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f161303f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f161304g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f161305h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f161306i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(l lVar, View view, Object obj, Object obj2, Continuation continuation) {
        super(2, continuation);
        this.f161303f = lVar;
        this.f161304g = view;
        this.f161305h = obj;
        this.f161306i = obj2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent$triggerPreDraw$1$1");
        j jVar = new j(this.f161303f, this.f161304g, this.f161305h, this.f161306i, continuation);
        jVar.f161302e = obj;
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent$triggerPreDraw$1$1");
        return jVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent$triggerPreDraw$1$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent$triggerPreDraw$1$1");
        ((j) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        uh5.a aVar = uh5.a.f373049d;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent$triggerPreDraw$1$1");
        uh5.a aVar2 = uh5.a.f373049d;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent$triggerPreDraw$1$1");
        return aVar2;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent$triggerPreDraw$1$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f161301d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f161302e;
            SnsMethodCalculate.markStartTimeMs("access$getAttachedFlow$p", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
            kotlinx.coroutines.flow.i2 i2Var = this.f161303f.f161333n;
            SnsMethodCalculate.markEndTimeMs("access$getAttachedFlow$p", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent");
            i iVar = new i(this.f161303f, this.f161304g, this.f161305h, x0Var, this.f161306i);
            this.f161301d = 1;
            if (((g3) i2Var).a(iVar, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent$triggerPreDraw$1$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent$triggerPreDraw$1$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        oh5.d dVar = new oh5.d();
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent$triggerPreDraw$1$1");
        throw dVar;
    }
}
