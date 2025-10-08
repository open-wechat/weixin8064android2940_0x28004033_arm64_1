package com.tencent.mm.ui.conversation;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class e2 extends s65.n0 {
    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        f2 f2Var = f2.f194772a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConvItemExposureHelper", "notifymessage item explosure,isExposed = " + z16, null);
        if (z16) {
            Object tag = view.getTag(R.id.cip);
            kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.storage.Conversation");
            com.tencent.mm.storage.p3 p3Var = (com.tencent.mm.storage.p3) tag;
            int iG1 = p3Var.g1();
            String strG0 = p3Var.G0();
            Object tag2 = view.getTag(R.id.cir);
            kotlin.jvm.internal.o.e(tag2, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) tag2).intValue();
            if (kotlin.jvm.internal.o.b(p3Var.l1(), "notifymessage")) {
                ((rd5.t0) rd5.t0.f344539d).a(new d2(strG0, iIntValue, iG1));
            }
        }
    }
}
