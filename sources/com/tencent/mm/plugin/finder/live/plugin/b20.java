package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.MiniAppInfo;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class b20 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f106044d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qd2.b0 f106045e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b20(Context context, qd2.b0 b0Var) {
        super(0);
        this.f106044d = context;
        this.f106045e = b0Var;
    }

    @Override // di5.a
    public Object invoke() {
        String app_id;
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        Context context = this.f106044d;
        String string = context.getString(R.string.f46576zq);
        a20 a20Var = a20.f105909d;
        qp2.f fVar = new qp2.f();
        fVar.f338743c = 1000L;
        new WeakReference(context);
        qp2.q qVar = new qp2.q();
        if (string != null) {
            qVar.f338764c = string;
        }
        qVar.f338765d = a20Var;
        qVar.f338767a = new WeakReference(context);
        fVar.f338742b = qVar;
        h0Var.f292782d = fVar;
        fVar.a();
        com.tencent.mm.plugin.appbrand.service.z4 z4Var = (com.tencent.mm.plugin.appbrand.service.z4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.z4.class);
        qd2.b0 b0Var = this.f106045e;
        MiniAppInfo mini_app_info = b0Var.f335569v.getMini_app_info();
        if (mini_app_info == null || (app_id = mini_app_info.getApp_id()) == null) {
            app_id = "";
        }
        ((h21.m3) z4Var).ga(app_id, new z10(h0Var, context, b0Var));
        return oh5.f0.f319900a;
    }
}
