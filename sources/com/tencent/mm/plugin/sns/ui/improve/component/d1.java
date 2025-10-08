package com.tencent.mm.plugin.sns.ui.improve.component;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.component.UIComponent;
import java.util.Iterator;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class d1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f158975d;

    /* renamed from: e, reason: collision with root package name */
    public Object f158976e;

    /* renamed from: f, reason: collision with root package name */
    public Object f158977f;

    /* renamed from: g, reason: collision with root package name */
    public int f158978g;

    /* renamed from: h, reason: collision with root package name */
    public int f158979h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Set f158980i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f158981m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ o1 f158982n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f158983o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(Set set, RecyclerView recyclerView, o1 o1Var, int i16, Continuation continuation) {
        super(2, continuation);
        this.f158980i = set;
        this.f158981m = recyclerView;
        this.f158982n = o1Var;
        this.f158983o = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$onScrollStateChanged$2");
        d1 d1Var = new d1(this.f158980i, this.f158981m, this.f158982n, this.f158983o, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$onScrollStateChanged$2");
        return d1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$onScrollStateChanged$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$onScrollStateChanged$2");
        Object objInvokeSuspend = ((d1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$onScrollStateChanged$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$onScrollStateChanged$2");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        RecyclerView recyclerView;
        int i16;
        o1 o1Var;
        Iterator it;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$onScrollStateChanged$2");
        uh5.a aVar = uh5.a.f373049d;
        int i17 = this.f158979h;
        if (i17 == 0) {
            ResultKt.throwOnFailure(obj);
            Iterator it5 = this.f158980i.iterator();
            RecyclerView recyclerView2 = this.f158981m;
            o1 o1Var2 = this.f158982n;
            recyclerView = recyclerView2;
            i16 = this.f158983o;
            o1Var = o1Var2;
            it = it5;
        } else {
            if (i17 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$onScrollStateChanged$2");
                throw illegalStateException;
            }
            i16 = this.f158978g;
            it = (Iterator) this.f158977f;
            o1Var = (o1) this.f158976e;
            recyclerView = (RecyclerView) this.f158975d;
            ResultKt.throwOnFailure(obj);
        }
        while (it.hasNext()) {
            UIComponent uIComponent = (UIComponent) it.next();
            if (uIComponent instanceof j) {
                this.f158975d = recyclerView;
                this.f158976e = o1Var;
                this.f158977f = it;
                this.f158978g = i16;
                this.f158979h = 1;
                if (((j) uIComponent).onScrollStateChanged(recyclerView, o1Var, i16, this) == aVar) {
                    SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$onScrollStateChanged$2");
                    return aVar;
                }
            }
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$onScrollStateChanged$2");
        return f0Var;
    }
}
