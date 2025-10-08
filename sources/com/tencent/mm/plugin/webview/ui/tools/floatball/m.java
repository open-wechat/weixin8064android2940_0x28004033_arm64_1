package com.tencent.mm.plugin.webview.ui.tools.floatball;

import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.plugin.ball.model.BallInfo;
import vt.i0;

/* loaded from: classes6.dex */
public final class m extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f174158d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n nVar) {
        super(1);
        this.f174158d = nVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (zBooleanValue) {
            n nVar = this.f174158d;
            nVar.d2(2);
            nVar.U1(2);
            BallInfo ballInfo = nVar.f87720d;
            ballInfo.f87642o.f87657d = zBooleanValue;
            ballInfo.f87633J = false;
            ballInfo.I = true;
            Bundle extra = ballInfo.G;
            kotlin.jvm.internal.o.f(extra, "extra");
            extra.putBoolean("key_state_float_ball_need_persist", true);
            nVar.c1();
            ((i0) ((wt.e0) n0.c(wt.e0.class))).da().a0(56, p.f174161a);
        }
        return oh5.f0.f319900a;
    }
}
