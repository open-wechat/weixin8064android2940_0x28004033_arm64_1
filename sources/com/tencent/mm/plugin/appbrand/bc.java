package com.tencent.mm.plugin.appbrand;

import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.os.Vibrator;
import com.tencent.mm.R;

/* loaded from: classes8.dex */
public final class bc extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ cc f72589d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.page.h7 f72590e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bc(cc ccVar, com.tencent.mm.plugin.appbrand.page.h7 h7Var) {
        super(0);
        this.f72589d = ccVar;
        this.f72590e = h7Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        cc ccVar = this.f72589d;
        if (!ccVar.f72751g) {
            ccVar.f72751g = true;
            com.tencent.mm.plugin.appbrand.page.h7 h7Var = this.f72590e;
            rd1.n nVar = h7Var.R1;
            kotlin.jvm.internal.o.d(nVar);
            int foregroundColor = nVar.getForegroundColor();
            int color = h7Var.getF139119d().getResources().getColor(R.color.ac);
            rd1.n nVar2 = h7Var.R1;
            kotlin.jvm.internal.o.d(nVar2);
            ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(nVar2.getSecurityTipsTextView(), "textColor", foregroundColor, color);
            objectAnimatorOfInt.setDuration(100L);
            objectAnimatorOfInt.setEvaluator(new ArgbEvaluator());
            objectAnimatorOfInt.addListener(new ac(objectAnimatorOfInt, this.f72590e, color, foregroundColor, this.f72589d));
            Object systemService = h7Var.getF139119d().getSystemService("vibrator");
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.os.Vibrator");
            ((Vibrator) systemService).vibrate(20L);
            objectAnimatorOfInt.start();
        }
        return oh5.f0.f319900a;
    }
}
