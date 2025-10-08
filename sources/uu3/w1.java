package uu3;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;
import org.json.JSONException;

/* loaded from: classes4.dex */
public final class w1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f376062d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f376063e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m2 f376064f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f376065g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ d3 f376066h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(SnsInfo snsInfo, m2 m2Var, String str, d3 d3Var, Continuation continuation) {
        super(2, continuation);
        this.f376063e = snsInfo;
        this.f376064f = m2Var;
        this.f376065g = str;
        this.f376066h = d3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2$4");
        w1 w1Var = new w1(this.f376063e, this.f376064f, this.f376065g, this.f376066h, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2$4");
        return w1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2$4");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2$4");
        Object objInvokeSuspend = ((w1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2$4");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2$4");
        return objInvokeSuspend;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00cb  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) throws org.json.JSONException {
        /*
            r17 = this;
            r0 = r17
            java.lang.String r1 = "invokeSuspend"
            java.lang.String r2 = "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2$4"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r1, r2)
            uh5.a r3 = uh5.a.f373049d
            int r4 = r0.f376062d
            r5 = 1
            if (r4 == 0) goto L22
            if (r4 != r5) goto L17
            kotlin.ResultKt.throwOnFailure(r18)
            goto Lce
        L17:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r2)
            throw r3
        L22:
            kotlin.ResultKt.throwOnFailure(r18)
            com.tencent.mm.plugin.sns.storage.SnsInfo r4 = r0.f376063e
            boolean r4 = mt3.x.h(r4)
            if (r4 == 0) goto Lce
            mt3.x r4 = mt3.x.f306855d
            uu3.m2 r6 = r0.f376064f
            uu3.d3 r6 = r6.C()
            r4.getClass()
            java.lang.String r7 = "updateProductWithLocalCache"
            java.lang.String r8 = "com.tencent.mm.plugin.sns.ad.model.AdFinderLiveProductModelManager"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r7, r8)
            java.lang.String r9 = r0.f376065g
            if (r6 != 0) goto L4b
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r7, r8)
        L47:
            r5 = r1
            r16 = r2
            goto Laf
        L4b:
            if (r9 != 0) goto L51
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r7, r8)
            goto L47
        L51:
            java.util.concurrent.ConcurrentHashMap r10 = mt3.x.f306857f
            java.lang.Object r10 = r10.get(r9)
            mt3.w r10 = (mt3.w) r10
            if (r10 != 0) goto L5f
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r7, r8)
            goto L47
        L5f:
            java.lang.String r11 = r4.d()
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r13 = "updateAdFinderLivingProductWithLocalCache, snsId="
            r12.<init>(r13)
            r12.append(r9)
            java.lang.String r13 = ", component.size="
            r12.append(r13)
            java.lang.String r13 = "getAttrArray"
            java.lang.String r14 = "com.tencent.mm.plugin.sns.ad.model.AdFinderLiveProductModelManager$LivingProductResp"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r13, r14)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r13, r14)
            org.json.JSONArray r15 = r10.f306852c
            int r5 = r15.length()
            r12.append(r5)
            java.lang.String r5 = ", productId="
            r12.append(r5)
            java.lang.String r5 = "getProductId"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r5, r14)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r14)
            r5 = r1
            r16 = r2
            long r1 = r10.f306851b
            r12.append(r1)
            java.lang.String r1 = r12.toString()
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r11, r1, r2)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r13, r14)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r13, r14)
            r4.j(r6, r15)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r7, r8)
        Laf:
            kotlinx.coroutines.flow.j r1 = r4.e(r9)
            uu3.v1 r2 = new uu3.v1
            uu3.d3 r4 = r0.f376066h
            r2.<init>(r4, r9)
            r4 = 1
            r0.f376062d = r4
            kotlinx.coroutines.flow.g3 r1 = (kotlinx.coroutines.flow.g3) r1
            java.lang.Object r1 = r1.a(r2, r0)
            if (r1 != r3) goto Lcb
            r1 = r16
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r1)
            return r3
        Lcb:
            r1 = r16
            goto Ld0
        Lce:
            r5 = r1
            r1 = r2
        Ld0:
            oh5.f0 r2 = oh5.f0.f319900a
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: uu3.w1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
