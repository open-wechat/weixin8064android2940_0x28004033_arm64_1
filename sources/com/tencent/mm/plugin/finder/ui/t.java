package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import wq4.sw0;

/* loaded from: classes2.dex */
public final class t extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderActivityDescUI f122095d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(FinderActivityDescUI finderActivityDescUI) {
        super(1);
        this.f122095d = finderActivityDescUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        oh5.f0 f0Var;
        FinderJumpInfo finderJumpInfo;
        kotlin.jvm.internal.o.g((String) obj, "<anonymous parameter 0>");
        FinderActivityDescUI finderActivityDescUI = this.f122095d;
        sw0 sw0Var = finderActivityDescUI.I;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (sw0Var == null || (finderJumpInfo = (FinderJumpInfo) sw0Var.getCustom(19)) == null) {
            f0Var = null;
        } else {
            finderActivityDescUI.W6(finderActivityDescUI.I, finderJumpInfo);
            f0Var = f0Var2;
        }
        if (f0Var == null) {
            FinderActivityDescUI.V6(finderActivityDescUI);
        }
        return f0Var2;
    }
}
