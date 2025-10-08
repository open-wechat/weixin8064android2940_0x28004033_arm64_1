package uu3;

import android.view.View;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.protocal.protobuf.TimeLineObject;

/* loaded from: classes4.dex */
public final class c2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f375709d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m2 f375710e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ au3.n f375711f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f375712g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ TimeLineObject f375713h;

    public c2(int i16, m2 m2Var, au3.n nVar, SnsInfo snsInfo, TimeLineObject timeLineObject) {
        this.f375709d = i16;
        this.f375710e = m2Var;
        this.f375711f = nVar;
        this.f375712g = snsInfo;
        this.f375713h = timeLineObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x007c  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onClick(android.view.View r17) {
        /*
            r16 = this;
            r6 = r16
            r8 = r17
            java.lang.String r15 = "onClick"
            java.lang.String r14 = "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$processGridElementContainer$1$3"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r15, r14)
            java.lang.String r0 = "com/tencent/mm/plugin/sns/ad/timeline/item/dynamicview/DynamicComponent$processGridElementContainer$1$3"
            java.lang.String r1 = "android/view/View$OnClickListener"
            java.lang.String r2 = "onClick"
            java.lang.String r3 = "(Landroid/view/View;)V"
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r4.add(r8)
            java.lang.Object[] r5 = r4.toArray()
            r4.clear()
            r4 = r16
            ie0.a.b(r0, r1, r2, r3, r4, r5)
            int r0 = r6.f375709d
            r1 = 0
            uu3.m2 r2 = r6.f375710e
            if (r0 != 0) goto L98
            r0 = 2131296767(0x7f0901ff, float:1.821146E38)
            java.lang.Object r3 = r8.getTag(r0)
            boolean r4 = r3 instanceof java.lang.Boolean
            if (r4 == 0) goto L3e
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            goto L3f
        L3e:
            r3 = r1
        L3f:
            if (r3 == 0) goto L46
            boolean r3 = r3.booleanValue()
            goto L47
        L46:
            r3 = 0
        L47:
            java.lang.String r4 = r2.j()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r7 = "onGridElementClick, isFakeClick="
            r5.<init>(r7)
            r5.append(r3)
            java.lang.String r5 = r5.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r4, r5, r1)
            if (r3 != 0) goto L8e
            uu3.d3 r3 = r2.C()
            if (r3 == 0) goto L7c
            java.lang.String r4 = "getView2JumpAnimMap"
            java.lang.String r5 = "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r4, r5)
            java.util.Map r3 = r3.f375746r
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r4, r5)
            if (r3 == 0) goto L7c
            java.util.LinkedHashMap r3 = (java.util.LinkedHashMap) r3
            java.lang.Object r3 = r3.get(r8)
            au3.x r3 = (au3.x) r3
            goto L7d
        L7c:
            r3 = r1
        L7d:
            java.lang.String r4 = "setIAdLandingPageJumpAnimInfoFromView"
            java.lang.String r5 = "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.IAdLandingPageJumpAnimInfo$Companion"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r4, r5)
            r7 = 2131296766(0x7f0901fe, float:1.8211458E38)
            r8.setTag(r7, r3)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r4, r5)
        L8e:
            au3.n r3 = r6.f375711f
            r3.x(r1)
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            r8.setTag(r0, r3)
        L98:
            com.tencent.mm.plugin.sns.ad.widget.living.u r0 = com.tencent.mm.plugin.sns.ad.widget.living.v.f153980e
            com.tencent.mm.plugin.sns.storage.SnsInfo r3 = r6.f375712g
            r0.d(r3)
            nr3.i4 r7 = nr3.i4.f313689a
            kotlin.jvm.internal.o.d(r17)
            java.lang.Object r0 = r2.i()
            com.tencent.mm.plugin.sns.storage.SnsInfo r0 = (com.tencent.mm.plugin.sns.storage.SnsInfo) r0
            if (r0 == 0) goto Lb0
            java.lang.String r1 = r0.getLocalid()
        Lb0:
            if (r1 != 0) goto Lb6
            java.lang.String r0 = ""
            r9 = r0
            goto Lb7
        Lb6:
            r9 = r1
        Lb7:
            com.tencent.mm.protocal.protobuf.TimeLineObject r10 = r6.f375713h
            java.lang.String r0 = "getSnsContext"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            com.tencent.mm.plugin.sns.model.k4 r11 = r2.f375947r
            int r12 = r2.G()
            mt3.a1 r13 = r2.F()
            au3.n r0 = r6.f375711f
            r1 = 0
            r8 = r17
            r2 = r14
            r14 = r0
            r0 = r15
            r15 = r1
            r7.a(r8, r9, r10, r11, r12, r13, r14, r15)
            java.lang.String r1 = "(Landroid/view/View;)V"
            java.lang.String r3 = "com/tencent/mm/plugin/sns/ad/timeline/item/dynamicview/DynamicComponent$processGridElementContainer$1$3"
            java.lang.String r4 = "android/view/View$OnClickListener"
            ie0.a.h(r6, r3, r4, r0, r1)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: uu3.c2.onClick(android.view.View):void");
    }
}
