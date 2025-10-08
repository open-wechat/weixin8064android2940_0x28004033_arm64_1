package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import wq4.ko1;

/* loaded from: classes3.dex */
public final class vc implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ko1 f110338d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ yc f110339e;

    public vc(ko1 ko1Var, yc ycVar) {
        this.f110338d = ko1Var;
        this.f110339e = ycVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        oh5.f0 f0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/LiveProductGiftCardWidget$bindVisitorResultView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderJumpInfo finderJumpInfo = new FinderJumpInfo();
        ko1 ko1Var = this.f110338d;
        com.tencent.mm.protobuf.g byteString = ko1Var.getByteString(10);
        byte[] bArrG = byteString != null ? byteString.g() : null;
        if (bArrG == null) {
            finderJumpInfo = null;
        } else {
            try {
                finderJumpInfo.parseFrom(bArrG);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        yc ycVar = this.f110339e;
        if (finderJumpInfo != null) {
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            Context context = ycVar.f110430f.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            y42.t2 t2Var = y42.t2.f429717a;
            y42.l0 l0Var = new y42.l0(finderJumpInfo);
            l0Var.f429624n = 0;
            y42.t2.g(t2Var, context, l0Var, 0, null, 8, null);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s(ycVar.f110427c, "visitorNoAttendResultContainer lottery_page_jump_info null", null);
        }
        ycVar.b("visitorNoAttendResultContainer:" + ko1Var.getInteger(6));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/LiveProductGiftCardWidget$bindVisitorResultView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
