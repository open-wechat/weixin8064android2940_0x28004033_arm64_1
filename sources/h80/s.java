package h80;

import bv4.w;
import com.tencent.mm.repairer.config.remark.RepairerConfigRecommendRemarkChat;
import com.tencent.mm.repairer.config.remark.RepairerConfigRecommendRemarkEnable;
import com.tencent.mm.repairer.config.remark.RepairerConfigRecommendRemarkProfile;
import com.tencent.mm.repairer.config.remark.RepairerConfigRecommendRemarkVerify;
import kotlin.coroutines.Continuation;
import nt0.kc;
import u70.m2;

@cv4.b
/* loaded from: classes.dex */
public final class s extends w implements i80.o {

    /* renamed from: d, reason: collision with root package name */
    public final String f259771d = "MicroMsg.RemarkRecommendFeatureService";

    public Object aa(int i16, String str, Continuation continuation) {
        if (str != null) {
            m2 m2Var = m2.f370542a;
            long jB = m2Var.b(str);
            long jA = m2Var.a();
            boolean z16 = kc.c() - jA < jB;
            com.tencent.mm.sdk.platformtools.m2.j(this.f259771d, "canRecommendRemark:" + z16 + ", " + str + ", scene:" + i16 + ' ' + jB + ' ' + jA, null);
            if (!z16) {
                return Boolean.FALSE;
            }
        }
        return da(i16, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object da(int r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof h80.r
            if (r0 == 0) goto L13
            r0 = r6
            h80.r r0 = (h80.r) r0
            int r1 = r0.f259770g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f259770g = r1
            goto L18
        L13:
            h80.r r0 = new h80.r
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f259768e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f259770g
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r5 = r0.f259767d
            h80.s r5 = (h80.s) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4d
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            kotlin.ResultKt.throwOnFailure(r6)
            boolean r5 = r4.fa(r5)
            if (r5 != 0) goto L3f
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            return r5
        L3f:
            u70.z2 r5 = u70.z2.f370708a
            r0.f259767d = r4
            r0.f259770g = r3
            java.lang.Object r6 = r5.h(r0)
            if (r6 != r1) goto L4c
            return r1
        L4c:
            r5 = r4
        L4d:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 != 0) goto L5d
            java.lang.String r5 = r5.f259771d
            r0 = 0
            java.lang.String r1 = "canUseRecommendRemark() tryInitRes false"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r1, r0)
        L5d:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: h80.s.da(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public boolean fa(int i16) {
        boolean z16 = qy1.d.g().c(new RepairerConfigRecommendRemarkEnable()) == 1;
        String str = this.f259771d;
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "isRecommendRemarkOpen scene:" + i16 + " mainSwitch disable", null);
            return false;
        }
        if (i16 == 1) {
            if (!(qy1.d.g().c(new RepairerConfigRecommendRemarkVerify()) == 1)) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "isRecommendRemarkOpen Verify scene disable", null);
                return false;
            }
        } else if (i16 == 2) {
            if (!(qy1.d.g().c(new RepairerConfigRecommendRemarkProfile()) == 1)) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "isRecommendRemarkOpen Profile scene disable", null);
                return false;
            }
        } else if (i16 == 3) {
            if (!(qy1.d.g().c(new RepairerConfigRecommendRemarkChat()) == 1)) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "isRecommendRemarkOpen Chat scene disable", null);
                return false;
            }
        }
        return true;
    }
}
