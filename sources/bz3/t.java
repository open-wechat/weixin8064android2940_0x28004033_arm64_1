package bz3;

import android.app.Activity;
import android.view.View;
import com.tencent.mm.plugin.sns.cover.api.AbsSnsBackPreview;
import com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes4.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f18815d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImproveHeaderUIC f18816e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f18817f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(kotlin.jvm.internal.h0 h0Var, ImproveHeaderUIC improveHeaderUIC, int i16, Continuation continuation) {
        super(2, continuation);
        this.f18815d = h0Var;
        this.f18816e = improveHeaderUIC;
        this.f18817f = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC$loadCover$2");
        t tVar = new t(this.f18815d, this.f18816e, this.f18817f, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC$loadCover$2");
        return tVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC$loadCover$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC$loadCover$2");
        t tVar = (t) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        tVar.invokeSuspend(f0Var);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC$loadCover$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC$loadCover$2");
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        AbsSnsBackPreview absSnsBackPreview;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC$loadCover$2");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        nw3.a aVar2 = nw3.a.f314871a;
        ImproveHeaderUIC improveHeaderUIC = this.f18816e;
        Activity context = improveHeaderUIC.getContext();
        int i16 = this.f18817f;
        AbsSnsBackPreview absSnsBackPreviewA = aVar2.a(context, i16);
        kotlin.jvm.internal.h0 h0Var = this.f18815d;
        h0Var.f292782d = absSnsBackPreviewA;
        AbsSnsBackPreview absSnsBackPreviewAccess$getBackPreview$p = ImproveHeaderUIC.access$getBackPreview$p(improveHeaderUIC);
        if (absSnsBackPreviewAccess$getBackPreview$p != null) {
            absSnsBackPreviewAccess$getBackPreview$p.onPause();
        }
        AbsSnsBackPreview absSnsBackPreviewAccess$getBackPreview$p2 = ImproveHeaderUIC.access$getBackPreview$p(improveHeaderUIC);
        if (absSnsBackPreviewAccess$getBackPreview$p2 != null) {
            absSnsBackPreviewAccess$getBackPreview$p2.onDestroy();
        }
        ImproveHeaderUIC.access$getCoverLayout(improveHeaderUIC).removeAllViews();
        ImproveHeaderUIC.access$getCoverLayout(improveHeaderUIC).d();
        ImproveHeaderUIC.access$getSnsCoverStatus$p(improveHeaderUIC).f274829a = true;
        ImproveHeaderUIC.access$getCoverLayout(improveHeaderUIC).addView((View) h0Var.f292782d);
        ImproveHeaderUIC.access$setupPreviewMask(improveHeaderUIC, (AbsSnsBackPreview) h0Var.f292782d);
        if (i16 == 0 && (absSnsBackPreview = (AbsSnsBackPreview) h0Var.f292782d) != null) {
            absSnsBackPreview.setOnClickListener(new s(improveHeaderUIC));
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC$loadCover$2");
        return f0Var;
    }
}
