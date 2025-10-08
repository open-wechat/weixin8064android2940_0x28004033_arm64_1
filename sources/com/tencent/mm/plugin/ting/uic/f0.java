package com.tencent.mm.plugin.ting.uic;

import com.tencent.mm.api.TingMemberShipSubscribeRequest;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.ting.TingWecoinSubscribeResult;
import com.tencent.pigeon.ting.TingWecoinSubscribeStatus;
import vj.ga;

/* loaded from: classes12.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ j0 f164790d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(j0 j0Var) {
        super(1);
        this.f164790d = j0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        di5.l lVar;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        StringBuilder sb6 = new StringBuilder("checkMembershipStatus success: ");
        sb6.append(zBooleanValue);
        sb6.append(", isDestroyed: ");
        j0 j0Var = this.f164790d;
        sb6.append(j0Var.f164807n);
        m2.j("MicroMsg.TingMembershipUIC", sb6.toString(), null);
        if (!j0Var.f164807n) {
            TingWecoinSubscribeResult tingWecoinSubscribeResult = j0Var.f164805i;
            if (tingWecoinSubscribeResult != null) {
                j0Var.f164805i = TingWecoinSubscribeResult.copy$default(tingWecoinSubscribeResult, (zBooleanValue ? TingWecoinSubscribeStatus.SUCCEED : TingWecoinSubscribeStatus.FAIL).ordinal(), null, null, 6, null);
                TingMemberShipSubscribeRequest tingMemberShipSubscribeRequest = j0Var.f164802f;
                if (tingMemberShipSubscribeRequest != null && j0Var.f164803g != null) {
                    ga gaVar = j0Var.f164803g;
                    kotlin.jvm.internal.o.d(gaVar);
                    j0Var.C3(tingMemberShipSubscribeRequest, gaVar);
                }
            }
            TingWecoinSubscribeResult tingWecoinSubscribeResult2 = j0Var.f164805i;
            if (tingWecoinSubscribeResult2 != null && (lVar = j0Var.f164804h) != null) {
                lVar.invoke(tingWecoinSubscribeResult2);
            }
        }
        return oh5.f0.f319900a;
    }
}
