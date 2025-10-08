package jz3;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.ting.widget.TingCategoryView;
import com.tencent.mm.ui.ad;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.Iterator;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class f3 extends i2 {

    /* renamed from: p1, reason: collision with root package name */
    public View f284967p1;

    /* renamed from: q1, reason: collision with root package name */
    public final oh5.g f284968q1;

    /* renamed from: r1, reason: collision with root package name */
    public final oh5.g f284969r1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f3(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f284968q1 = oh5.h.a(new d3(this));
        this.f284969r1 = oh5.h.a(new e3(this));
    }

    private final View getTingCategoryRoot() {
        SnsMethodCalculate.markStartTimeMs("getTingCategoryRoot", "com.tencent.mm.plugin.sns.ui.improve.item.MusicTingCategoryImproveTimelineItem");
        View view = (View) ((oh5.n) this.f284968q1).getValue();
        SnsMethodCalculate.markEndTimeMs("getTingCategoryRoot", "com.tencent.mm.plugin.sns.ui.improve.item.MusicTingCategoryImproveTimelineItem");
        return view;
    }

    private final TingCategoryView getTingCategoryView() {
        SnsMethodCalculate.markStartTimeMs("getTingCategoryView", "com.tencent.mm.plugin.sns.ui.improve.item.MusicTingCategoryImproveTimelineItem");
        TingCategoryView tingCategoryView = (TingCategoryView) ((oh5.n) this.f284969r1).getValue();
        SnsMethodCalculate.markEndTimeMs("getTingCategoryView", "com.tencent.mm.plugin.sns.ui.improve.item.MusicTingCategoryImproveTimelineItem");
        return tingCategoryView;
    }

    @Override // jz3.c2
    public boolean B() {
        SnsMethodCalculate.markStartTimeMs("enableRepeatLoad", "com.tencent.mm.plugin.sns.ui.improve.item.MusicTingCategoryImproveTimelineItem");
        SnsMethodCalculate.markEndTimeMs("enableRepeatLoad", "com.tencent.mm.plugin.sns.ui.improve.item.MusicTingCategoryImproveTimelineItem");
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    @Override // jz3.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object E(kotlin.coroutines.Continuation r10) {
        /*
            r9 = this;
            java.lang.String r0 = "loadCustomItemInfo"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.improve.item.MusicTingCategoryImproveTimelineItem"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            boolean r2 = r10 instanceof jz3.b3
            if (r2 == 0) goto L1b
            r2 = r10
            jz3.b3 r2 = (jz3.b3) r2
            int r3 = r2.f284934g
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L1b
            int r3 = r3 - r4
            r2.f284934g = r3
            goto L20
        L1b:
            jz3.b3 r2 = new jz3.b3
            r2.<init>(r9, r10)
        L20:
            java.lang.Object r10 = r2.f284932e
            uh5.a r3 = uh5.a.f373049d
            int r4 = r2.f284934g
            r5 = 1
            if (r4 == 0) goto L3e
            if (r4 != r5) goto L33
            java.lang.Object r2 = r2.f284931d
            com.tencent.mm.plugin.ting.widget.TingCategoryView r2 = (com.tencent.mm.plugin.ting.widget.TingCategoryView) r2
            kotlin.ResultKt.throwOnFailure(r10)
            goto L95
        L33:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r2)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            throw r10
        L3e:
            kotlin.ResultKt.throwOnFailure(r10)
            pz3.a r10 = r9.getData()
            if (r10 == 0) goto L9b
            nz3.p r10 = r10.k()
            if (r10 != 0) goto L4e
            goto L9b
        L4e:
            com.tencent.mm.protocal.protobuf.TimeLineObject r10 = r10.m1()
            wq4.r50 r4 = r10.ContentObj
            if (r4 != 0) goto L5c
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r10
        L5c:
            wq4.a96 r4 = r4.A
            if (r4 == 0) goto L95
            java.lang.String r4 = r4.f394558e
            gf5.jx r4 = x74.d.u(r4)
            android.content.Context r6 = r9.getContext()
            java.lang.String r7 = "getContext(...)"
            kotlin.jvm.internal.o.f(r6, r7)
            java.lang.String r10 = tv0.v.b(r10)
            wq4.b96 r10 = x74.d.c(r6, r4, r10)
            com.tencent.mm.plugin.ting.widget.TingCategoryView r4 = r9.getTingCategoryView()
            if (r4 == 0) goto L95
            kotlinx.coroutines.o0 r6 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r6 = kotlinx.coroutines.internal.b0.f293133a
            jz3.c3 r7 = new jz3.c3
            r8 = 0
            r7.<init>(r4, r10, r8)
            r2.f284931d = r4
            r2.f284934g = r5
            java.lang.Object r10 = kotlinx.coroutines.l.g(r6, r7, r2)
            if (r10 != r3) goto L95
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r3
        L95:
            java.lang.Boolean r10 = java.lang.Boolean.TRUE
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r10
        L9b:
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: jz3.f3.E(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // kz3.f1, jz3.s0
    public Object c(c75.s0 s0Var, pz3.a aVar, int i16, boolean z16, Continuation continuation) {
        kz3.g gVar;
        SnsMethodCalculate.markStartTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.ui.improve.item.MusicTingCategoryImproveTimelineItem");
        Iterator it = kz3.f1.J(this).iterator();
        while (true) {
            if (!it.hasNext()) {
                gVar = null;
                break;
            }
            gVar = (kz3.g) it.next();
            if (gVar instanceof kz3.v0) {
                break;
            }
        }
        if (gVar == null) {
            Context context = getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            kz3.v0 v0Var = new kz3.v0(context);
            kz3.g.l(v0Var, getTingCategoryRoot(), false, true, false, 10, null);
            getClickInstanceList().add(v0Var);
        }
        Object objC = super.c(s0Var, aVar, i16, z16, continuation);
        if (objC == uh5.a.f373049d) {
            SnsMethodCalculate.markEndTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.ui.improve.item.MusicTingCategoryImproveTimelineItem");
            return objC;
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.ui.improve.item.MusicTingCategoryImproveTimelineItem");
        return f0Var;
    }

    @Override // jz3.w1
    public int getViewType() {
        SnsMethodCalculate.markStartTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.improve.item.MusicTingCategoryImproveTimelineItem");
        SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ui.improve.item.MusicTingCategoryImproveTimelineItem");
        return 40;
    }

    @Override // jz3.w1
    public oh5.l k() {
        SnsMethodCalculate.markStartTimeMs("buildCustomView", "com.tencent.mm.plugin.sns.ui.improve.item.MusicTingCategoryImproveTimelineItem");
        View viewInflate = ad.b(getContext()).inflate(R.layout.csm, (ViewGroup) this, false);
        this.f284967p1 = viewInflate;
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(0, -2);
        layoutParams.f6583s = 0;
        oh5.l lVar = new oh5.l(viewInflate, layoutParams);
        SnsMethodCalculate.markEndTimeMs("buildCustomView", "com.tencent.mm.plugin.sns.ui.improve.item.MusicTingCategoryImproveTimelineItem");
        return lVar;
    }

    @Override // jz3.w1, jz3.s0
    public String name() {
        SnsMethodCalculate.markStartTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.improve.item.MusicTingCategoryImproveTimelineItem");
        SnsMethodCalculate.markEndTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.improve.item.MusicTingCategoryImproveTimelineItem");
        return "MusicTingCategoryImproveTimelineItem";
    }

    @Override // jz3.g2
    public void o() {
        SnsMethodCalculate.markStartTimeMs("customLayoutMeasureForReuse", "com.tencent.mm.plugin.sns.ui.improve.item.MusicTingCategoryImproveTimelineItem");
        super.o();
        TingCategoryView tingCategoryView = getTingCategoryView();
        if (tingCategoryView != null) {
            tingCategoryView.setContainerBackgroundColor(tingCategoryView.getContext().getResources().getColor(R.color.f35333d));
        }
        SnsMethodCalculate.markEndTimeMs("customLayoutMeasureForReuse", "com.tencent.mm.plugin.sns.ui.improve.item.MusicTingCategoryImproveTimelineItem");
    }
}
