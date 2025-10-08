package tr3;

import com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC;
import di5.l;
import kotlin.jvm.internal.q;

/* loaded from: classes4.dex */
public final class a extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ ImproveDataUIC f366737d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(ImproveDataUIC improveDataUIC) {
        super(1);
        this.f366737d = improveDataUIC;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x007e  */
    @Override // di5.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.String r0 = "invoke"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC$adConsecutiveCheck$1"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            java.util.List r13 = (java.util.List) r13
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            java.lang.String r2 = "list"
            kotlin.jvm.internal.o.g(r13, r2)
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r3 = ph5.d0.q(r13, r3)
            r2.<init>(r3)
            java.util.Iterator r13 = r13.iterator()
        L21:
            boolean r3 = r13.hasNext()
            if (r3 == 0) goto L35
            java.lang.Object r3 = r13.next()
            pz3.a r3 = (pz3.a) r3
            nz3.p r3 = r3.k()
            r2.add(r3)
            goto L21
        L35:
            java.util.List r13 = ph5.n0.T0(r2)
            java.util.List r2 = nr3.q4.i(r13)
            if (r2 == 0) goto La2
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            java.util.Iterator r2 = r2.iterator()
        L45:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto La2
            java.lang.Object r3 = r2.next()
            java.lang.Long r3 = (java.lang.Long) r3
            r4 = r13
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            java.util.Iterator r4 = r4.iterator()
        L58:
            boolean r5 = r4.hasNext()
            r6 = 1
            r7 = 0
            if (r5 == 0) goto L82
            java.lang.Object r5 = r4.next()
            r8 = r5
            nz3.p r8 = (nz3.p) r8
            boolean r9 = r8.isAd()
            if (r9 == 0) goto L7e
            long r8 = r8.G0()
            if (r3 != 0) goto L74
            goto L7e
        L74:
            long r10 = r3.longValue()
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 != 0) goto L7e
            r8 = r6
            goto L7f
        L7e:
            r8 = r7
        L7f:
            if (r8 == 0) goto L58
            goto L83
        L82:
            r5 = 0
        L83:
            nz3.p r5 = (nz3.p) r5
            if (r5 == 0) goto L45
            nz3.p r3 = new nz3.p
            r3.<init>()
            android.content.ContentValues r4 = r5.y0()
            r3.convertFrom(r4, r7)
            com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC r4 = r12.f366737d
            com.tencent.mm.plugin.mvvmlist.MvvmList r4 = r4.F3()
            pz3.a r5 = new pz3.a
            r5.<init>(r3, r6)
            r4.t(r5)
            goto L45
        La2:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            oh5.f0 r13 = oh5.f0.f319900a
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: tr3.a.invoke(java.lang.Object):java.lang.Object");
    }
}
