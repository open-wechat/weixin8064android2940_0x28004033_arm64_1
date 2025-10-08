package com.tencent.mm.plugin.finder.live.plugin;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import wq4.cr1;

/* loaded from: classes3.dex */
public final class z8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f109235d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f109236e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e9 f109237f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z8(int i16, int i17, e9 e9Var) {
        super(0);
        this.f109235d = i16;
        this.f109236e = i17;
        this.f109237f = e9Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        int i16 = this.f109235d;
        e9 e9Var = this.f109237f;
        if (i16 == 0 && this.f109236e == 0) {
            zd2.v0 v0Var = (zd2.v0) e9Var.P0(zd2.v0.class);
            cr1 cr1Var = new cr1();
            cr1Var.set(0, 0);
            cr1Var.set(2, 0);
            v0Var.V6(cr1Var, false, new y8(e9Var));
        } else if (((zd2.v0) e9Var.P0(zd2.v0.class)).W4()) {
            com.tencent.mm.plugin.finder.live.view.k0 k0VarR0 = e9Var.R0();
            Context context = e9Var.f3734d.getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
            k0VarR0.showAlertDialog((Activity) context, "", com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.e3o), "");
            if (ah0.v.y(((zd2.v0) e9Var.P0(zd2.v0.class)).W1, 524288)) {
                w8 w8Var = (w8) e9Var.W0(w8.class);
                if (w8Var != null) {
                    w8Var.s1();
                }
            } else {
                aj0.c.e(e9Var.f106480p, aj0.b.f3742b4, null, 2, null);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e(e9Var.f106481q, "handleResumeLiveResp liveState:" + ((zd2.v0) e9Var.P0(zd2.v0.class)).X1 + '!', null);
        }
        return oh5.f0.f319900a;
    }
}
