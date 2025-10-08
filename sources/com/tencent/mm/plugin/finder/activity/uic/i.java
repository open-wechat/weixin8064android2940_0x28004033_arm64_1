package com.tencent.mm.plugin.finder.activity.uic;

import android.app.Activity;
import android.content.res.Resources;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import wq4.sw0;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class i extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f96401d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(o oVar) {
        super(1);
        this.f96401d = oVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, oh5.f0] */
    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        sw0 sw0Var;
        FinderJumpInfo finderJumpInfo;
        kotlin.jvm.internal.o.g((String) obj, "<anonymous parameter 0>");
        o oVar = this.f96401d;
        vr2 vr2Var = (vr2) oVar.f11289d;
        ?? r86 = oh5.f0.f319900a;
        if (vr2Var != null && (sw0Var = (sw0) vr2Var.getCustom(16)) != null && (finderJumpInfo = (FinderJumpInfo) sw0Var.getCustom(19)) != null) {
            Activity context = oVar.getContext();
            long j16 = oVar.T;
            vr2 vr2Var2 = (vr2) oVar.f11289d;
            oVar.K3(context, j16, vr2Var2 != null ? (sw0) vr2Var2.getCustom(16) : null, finderJumpInfo, "feed_jumpicon");
            sw0Var = r86;
        }
        if (sw0Var == null) {
            o.J3(oVar);
        }
        return r86;
    }
}
