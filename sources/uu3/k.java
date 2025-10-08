package uu3;

import android.view.View;
import com.google.android.flexbox.FlexboxLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class k implements au3.x {

    /* renamed from: b, reason: collision with root package name */
    public final String f375856b;

    /* renamed from: c, reason: collision with root package name */
    public final int f375857c;

    /* renamed from: d, reason: collision with root package name */
    public final List f375858d;

    /* renamed from: e, reason: collision with root package name */
    public final List f375859e;

    /* renamed from: f, reason: collision with root package name */
    public final au3.w f375860f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ o0 f375861g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ JSONObject f375862h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ View f375863i;

    /* JADX WARN: Removed duplicated region for block: B:19:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public k(com.tencent.mm.plugin.sns.storage.SnsInfo r6, int r7, uu3.o0 r8, org.json.JSONObject r9, android.view.View r10) {
        /*
            r5 = this;
            r5.f375861g = r8
            r5.f375862h = r9
            r5.f375863i = r10
            r5.<init>()
            java.lang.String r6 = r6.getSnsId()
            if (r6 != 0) goto L11
            java.lang.String r6 = ""
        L11:
            r5.f375856b = r6
            r5.f375857c = r7
            uu3.d3 r6 = r8.C()
            java.lang.String r7 = "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext"
            java.lang.String r9 = "true"
            java.lang.String r10 = "no-transition-anim"
            r0 = 0
            if (r6 == 0) goto L62
            java.lang.String r1 = "getMainElementContainerSubAbsoluteViews"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r1, r7)
            java.util.List r6 = r6.C
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r7)
            if (r6 == 0) goto L62
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.ArrayList r6 = (java.util.ArrayList) r6
            java.util.Iterator r6 = r6.iterator()
        L3b:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L63
            java.lang.Object r2 = r6.next()
            r3 = r2
            android.view.View r3 = (android.view.View) r3
            uu3.p4 r4 = uu3.p4.f375976a
            org.json.JSONObject r3 = r4.g(r3)
            if (r3 == 0) goto L55
            java.lang.String r3 = r3.optString(r10)
            goto L56
        L55:
            r3 = r0
        L56:
            boolean r3 = kotlin.jvm.internal.o.b(r3, r9)
            r3 = r3 ^ 1
            if (r3 == 0) goto L3b
            r1.add(r2)
            goto L3b
        L62:
            r1 = r0
        L63:
            r5.f375858d = r1
            uu3.d3 r6 = r8.C()
            if (r6 == 0) goto Laa
            java.lang.String r1 = "getOtherAlphaAnimViews"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r1, r7)
            java.util.List r6 = r6.f375749u
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r7)
            if (r6 == 0) goto Laa
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.ArrayList r6 = (java.util.ArrayList) r6
            java.util.Iterator r6 = r6.iterator()
        L82:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto La9
            java.lang.Object r1 = r6.next()
            r2 = r1
            android.view.View r2 = (android.view.View) r2
            uu3.p4 r3 = uu3.p4.f375976a
            org.json.JSONObject r2 = r3.g(r2)
            if (r2 == 0) goto L9c
            java.lang.String r2 = r2.optString(r10)
            goto L9d
        L9c:
            r2 = r0
        L9d:
            boolean r2 = kotlin.jvm.internal.o.b(r2, r9)
            r2 = r2 ^ 1
            if (r2 == 0) goto L82
            r7.add(r1)
            goto L82
        La9:
            r0 = r7
        Laa:
            r5.f375859e = r0
            uu3.j r6 = new uu3.j
            r6.<init>(r8)
            r5.f375860f = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: uu3.k.<init>(com.tencent.mm.plugin.sns.storage.SnsInfo, int, uu3.o0, org.json.JSONObject, android.view.View):void");
    }

    @Override // au3.x
    public au3.u a() {
        SnsMethodCalculate.markStartTimeMs("getBackAnimListener", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$bindComponentModel$6$animInfo$1");
        SnsMethodCalculate.markEndTimeMs("getBackAnimListener", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$bindComponentModel$6$animInfo$1");
        return null;
    }

    @Override // au3.x
    public String b() {
        SnsMethodCalculate.markStartTimeMs("getSnsId", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$bindComponentModel$6$animInfo$1");
        SnsMethodCalculate.markEndTimeMs("getSnsId", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$bindComponentModel$6$animInfo$1");
        return this.f375856b;
    }

    @Override // au3.x
    public View c() {
        FlexboxLayout flexboxLayoutJ;
        FlexboxLayout flexboxLayoutJ2;
        FlexboxLayout flexboxLayoutJ3;
        FlexboxLayout flexboxLayoutJ4;
        SnsMethodCalculate.markStartTimeMs("getMainElement", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$bindComponentModel$6$animInfo$1");
        JSONObject jSONObject = this.f375862h;
        boolean zB = kotlin.jvm.internal.o.b(jSONObject.optString("click-type"), "gridElementClick");
        o0 o0Var = this.f375861g;
        if (zB) {
            if (kotlin.jvm.internal.o.b(jSONObject.optString("type"), "gridElement")) {
                SnsMethodCalculate.markEndTimeMs("getMainElement", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$bindComponentModel$6$animInfo$1");
                return this.f375863i;
            }
            d3 d3VarC = o0Var.C();
            if (((d3VarC == null || (flexboxLayoutJ4 = d3VarC.j()) == null) ? 0 : flexboxLayoutJ4.getChildCount()) > 0) {
                d3 d3VarC2 = o0Var.C();
                if (d3VarC2 != null && (flexboxLayoutJ3 = d3VarC2.j()) != null) {
                    childAt = flexboxLayoutJ3.getChildAt(0);
                }
                SnsMethodCalculate.markEndTimeMs("getMainElement", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$bindComponentModel$6$animInfo$1");
                return childAt;
            }
        }
        d3 d3VarC3 = o0Var.C();
        if ((d3VarC3 != null ? d3VarC3.n() : null) != null) {
            d3 d3VarC4 = o0Var.C();
            childAt = d3VarC4 != null ? d3VarC4.n() : null;
            SnsMethodCalculate.markEndTimeMs("getMainElement", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$bindComponentModel$6$animInfo$1");
            return childAt;
        }
        d3 d3VarC5 = o0Var.C();
        if (((d3VarC5 == null || (flexboxLayoutJ2 = d3VarC5.j()) == null) ? 0 : flexboxLayoutJ2.getChildCount()) <= 0) {
            SnsMethodCalculate.markEndTimeMs("getMainElement", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$bindComponentModel$6$animInfo$1");
            return null;
        }
        d3 d3VarC6 = o0Var.C();
        if (d3VarC6 != null && (flexboxLayoutJ = d3VarC6.j()) != null) {
            childAt = flexboxLayoutJ.getChildAt(0);
        }
        SnsMethodCalculate.markEndTimeMs("getMainElement", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$bindComponentModel$6$animInfo$1");
        return childAt;
    }

    @Override // au3.x
    public au3.w d() {
        SnsMethodCalculate.markStartTimeMs("getSeekable", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$bindComponentModel$6$animInfo$1");
        au3.w wVar = this.f375860f;
        SnsMethodCalculate.markEndTimeMs("getSeekable", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$bindComponentModel$6$animInfo$1");
        return wVar;
    }

    @Override // au3.x
    public List h() {
        SnsMethodCalculate.markStartTimeMs("getHideAnimElementList", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$bindComponentModel$6$animInfo$1");
        List list = this.f375859e;
        SnsMethodCalculate.markEndTimeMs("getHideAnimElementList", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$bindComponentModel$6$animInfo$1");
        return list;
    }

    @Override // au3.x
    public com.tencent.mm.plugin.sns.ui.listener.i i() {
        SnsMethodCalculate.markStartTimeMs("getTimelineClickListener", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$bindComponentModel$6$animInfo$1");
        com.tencent.mm.plugin.sns.ui.listener.i iVarF = this.f375861g.B().f();
        SnsMethodCalculate.markEndTimeMs("getTimelineClickListener", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$bindComponentModel$6$animInfo$1");
        return iVarF;
    }

    @Override // au3.x
    public List k() {
        SnsMethodCalculate.markStartTimeMs("getMainElementList", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$bindComponentModel$6$animInfo$1");
        List list = this.f375858d;
        SnsMethodCalculate.markEndTimeMs("getMainElementList", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$bindComponentModel$6$animInfo$1");
        return list;
    }

    @Override // au3.x
    public int l() {
        SnsMethodCalculate.markStartTimeMs("getTransitionAnimType", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$bindComponentModel$6$animInfo$1");
        SnsMethodCalculate.markEndTimeMs("getTransitionAnimType", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$bindComponentModel$6$animInfo$1");
        return this.f375857c;
    }
}
