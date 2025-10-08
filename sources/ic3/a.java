package ic3;

import di5.p;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes4.dex */
public final class a extends l implements p {

    /* renamed from: d */
    public final /* synthetic */ String f269267d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(String str, Continuation continuation) {
        super(2, continuation);
        this.f269267d = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f269267d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x008a  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) throws java.lang.Throwable {
        /*
            r17 = this;
            r0 = r17
            uh5.a r1 = uh5.a.f373049d
            kotlin.ResultKt.throwOnFailure(r18)
            java.util.Map r1 = ic3.b.f269268a
            java.lang.String r1 = r0.f269267d
            java.lang.String r2 = "path"
            kotlin.jvm.internal.o.g(r1, r2)
            java.util.Map r2 = ic3.b.f269269b
            r3 = r2
            java.util.LinkedHashMap r3 = (java.util.LinkedHashMap) r3
            java.lang.Object r3 = r3.get(r1)
            java.lang.String r3 = (java.lang.String) r3
            if (r3 != 0) goto L28
            java.lang.String r3 = com.tencent.mm.vfs.w6.q(r1)
            kotlin.jvm.internal.o.d(r3)
            r2.put(r1, r3)
        L28:
            java.lang.String r2 = "image_"
            java.lang.String r6 = r2.concat(r3)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = h60.a.f259219c
            r2.append(r4)
            r2.append(r6)
            java.lang.String r2 = r2.toString()
            java.util.Map r10 = ic3.b.f269268a
            r5 = r10
            java.util.LinkedHashMap r5 = (java.util.LinkedHashMap) r5
            java.util.Set r5 = r5.keySet()
            boolean r5 = r5.contains(r1)
            oh5.f0 r11 = oh5.f0.f319900a
            r12 = 0
            java.lang.String r13 = " md5:"
            java.lang.String r14 = "MicroMsg.NewLifeSelectPhotoCompressHelper"
            if (r5 == 0) goto L6e
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "preCompress has deal! path:"
            r2.<init>(r4)
            r2.append(r1)
            r2.append(r13)
            r2.append(r3)
            java.lang.String r1 = r2.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r14, r1, r12)
            return r11
        L6e:
            qy1.d r5 = qy1.d.g()
            com.tencent.mm.repairer.config.newlife.RepairerConfigNewLifePostUseMaxShort r7 = new com.tencent.mm.repairer.config.newlife.RepairerConfigNewLifePostUseMaxShort
            r7.<init>()
            int r5 = r5.c(r7)
            if (r5 == 0) goto L8a
            r7 = 1
            if (r5 == r7) goto L87
            r7 = 2
            if (r5 == r7) goto L84
            goto L8a
        L84:
            r5 = 2160(0x870, float:3.027E-42)
            goto L8c
        L87:
            r5 = 1440(0x5a0, float:2.018E-42)
            goto L8c
        L8a:
            r5 = 1080(0x438, float:1.513E-42)
        L8c:
            r9 = r5
            java.lang.Class<r90.t4> r5 = r90.t4.class
            bv4.m r5 = bv4.n0.c(r5)
            r90.t4 r5 = (r90.t4) r5
            java.lang.String r7 = r0.f269267d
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
            r5.append(r1)
            r5.append(r13)
            r5.append(r3)
            java.lang.String r3 = " preCompressPath:"
            r5.append(r3)
            r5.append(r2)
            java.lang.String r3 = r5.toString()
            r5 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r14, r3, r5)
            if (r4 == 0) goto Le1
            r10.put(r1, r2)
        Le1:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: ic3.a.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
