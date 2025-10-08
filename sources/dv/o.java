package dv;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ String f216224d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(String str, Continuation continuation) {
        super(2, continuation);
        this.f216224d = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o(this.f216224d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0071  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            r17 = this;
            r0 = r17
            uh5.a r1 = uh5.a.f373049d
            kotlin.ResultKt.throwOnFailure(r18)
            dv.p r1 = dv.p.f216225a
            java.lang.String r2 = r0.f216224d
            java.lang.String r1 = r1.b(r2)
            java.lang.String r3 = "image_"
            java.lang.String r6 = r3.concat(r1)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = dv.p.f216228d
            r3.append(r4)
            r3.append(r6)
            java.lang.String r3 = r3.toString()
            java.util.Map r10 = dv.p.f216226b
            r5 = r10
            java.util.LinkedHashMap r5 = (java.util.LinkedHashMap) r5
            java.util.Set r5 = r5.keySet()
            boolean r5 = r5.contains(r2)
            oh5.f0 r11 = oh5.f0.f319900a
            r12 = 0
            java.lang.String r13 = " md5:"
            java.lang.String r14 = "MicroMsg.BizSelectPhotoCompressHelper"
            if (r5 == 0) goto L55
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "preCompress has deal! path:"
            r3.<init>(r4)
            r3.append(r2)
            r3.append(r13)
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r14, r1, r12)
            return r11
        L55:
            qy1.d r5 = qy1.d.g()
            com.tencent.mm.repairer.config.newlife.RepairerConfigNewLifePostUseMaxShort r7 = new com.tencent.mm.repairer.config.newlife.RepairerConfigNewLifePostUseMaxShort
            r7.<init>()
            int r5 = r5.c(r7)
            if (r5 == 0) goto L71
            r7 = 1
            if (r5 == r7) goto L6e
            r7 = 2
            if (r5 == r7) goto L6b
            goto L71
        L6b:
            r5 = 2160(0x870, float:3.027E-42)
            goto L73
        L6e:
            r5 = 1440(0x5a0, float:2.018E-42)
            goto L73
        L71:
            r5 = 1080(0x438, float:1.513E-42)
        L73:
            r9 = r5
            java.lang.Class<r90.t4> r5 = r90.t4.class
            bv4.m r5 = bv4.n0.c(r5)
            r90.t4 r5 = (r90.t4) r5
            java.lang.String r7 = r0.f216224d
            r8 = 0
            r15 = 0
            q90.b5 r5 = (q90.b5) r5
            r5.getClass()
            java.lang.String r5 = "createPic"
            java.lang.String r12 = "com.tencent.mm.feature.sns.SnsUtilService"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r5, r12)
            r16 = r5
            r5 = r7
            r7 = r8
            r8 = r15
            boolean r4 = com.tencent.mm.plugin.sns.storage.h2.d1(r4, r5, r6, r7, r8, r9)
            r5 = r16
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r12)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "preCompress:"
            r5.<init>(r6)
            r5.append(r4)
            java.lang.String r6 = " path:"
            r5.append(r6)
            r5.append(r2)
            r5.append(r13)
            r5.append(r1)
            java.lang.String r1 = " preCompressPath:"
            r5.append(r1)
            r5.append(r3)
            java.lang.String r1 = r5.toString()
            r5 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r14, r1, r5)
            if (r4 == 0) goto Lc8
            r10.put(r2, r3)
        Lc8:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: dv.o.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
