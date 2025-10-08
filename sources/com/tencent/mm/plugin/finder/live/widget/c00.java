package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import org.json.JSONException;
import wq4.fv6;
import wq4.ok1;

/* loaded from: classes3.dex */
public final class c00 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ok1 f111382d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.finder.live.plugin.i f111383e;

    /* renamed from: f */
    public final /* synthetic */ Context f111384f;

    /* renamed from: g */
    public final /* synthetic */ p00 f111385g;

    public c00(ok1 ok1Var, com.tencent.mm.plugin.finder.live.plugin.i iVar, Context context, p00 p00Var) {
        this.f111382d = ok1Var;
        this.f111383e = iVar;
        this.f111384f = context;
        this.f111385g = p00Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) throws JSONException {
        dialogInterface.dismiss();
        ok1 ok1Var = this.f111382d;
        fv6 fv6Var = (fv6) ok1Var.getCustom(18);
        if (fv6Var != null) {
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.p0.sd((yc2.p0) mVarC, 13, 0, null, ok1Var != null ? yc2.q0.b(ok1Var) : null, 6, null);
            com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f111383e;
            new g32.r1(((zd2.x0) iVar.P0(zd2.x0.class)).f444313m, ((zd2.x0) iVar.P0(zd2.x0.class)).f444317q.getLong(0), com.tencent.mm.protobuf.g.b(((zd2.x0) iVar.P0(zd2.x0.class)).f444314n), ((zd2.x0) iVar.P0(zd2.x0.class)).f444321u, 0).j();
            j11.w0 w0Var = new j11.w0();
            w0Var.f275952b = fv6Var.getString(0);
            w0Var.f275960f = fv6Var.getString(1);
            w0Var.f275954c = fv6Var.getInteger(2);
            AppBrandLaunchReferrer appBrandLaunchReferrer = new AppBrandLaunchReferrer();
            com.tencent.mm.protobuf.g byteString = fv6Var.getByteString(3);
            appBrandLaunchReferrer.f72906s = byteString != null ? byteString.i() : "";
            w0Var.f275975s = appBrandLaunchReferrer;
            w0Var.f275967k = 1219;
            w0Var.f275968l = String.valueOf(((zd2.x0) iVar.P0(zd2.x0.class)).f444317q.getLong(0));
            ((com.tencent.mm.plugin.appbrand.launching.oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ia(this.f111384f, w0Var);
            p00 p00Var = this.f111385g;
            if (p00Var != null) {
                p00Var.a(true);
            }
        }
    }
}
