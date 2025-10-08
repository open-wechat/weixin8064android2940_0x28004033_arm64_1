package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.opensdk.constants.Build;
import com.tencent.mm.opensdk.modelmsg.WXAppExtendObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import wq4.hk1;

/* loaded from: classes3.dex */
public final class j00 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f112134d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f112135e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.live.plugin.i f112136f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f112137g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f112138h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f112139i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j00(kotlin.jvm.internal.h0 h0Var, String str, com.tencent.mm.plugin.finder.live.plugin.i iVar, boolean z16, Context context, String str2) {
        super(0);
        this.f112134d = h0Var;
        this.f112135e = str;
        this.f112136f = iVar;
        this.f112137g = z16;
        this.f112138h = context;
        this.f112139i = str2;
    }

    @Override // di5.a
    public Object invoke() {
        boolean zMa;
        WXAppExtendObject wXAppExtendObject = new WXAppExtendObject();
        kotlin.jvm.internal.h0 h0Var = this.f112134d;
        wXAppExtendObject.extInfo = (String) h0Var.f292782d;
        WXMediaMessage wXMediaMessage = new WXMediaMessage(wXAppExtendObject);
        wXMediaMessage.sdkVer = Build.SDK_INT;
        wXMediaMessage.messageExt = (String) h0Var.f292782d;
        ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
        String str = this.f112135e;
        com.tencent.mm.pluginsdk.model.app.m mVarH = com.tencent.mm.pluginsdk.model.app.w.h(str, Integer.MAX_VALUE);
        StringBuilder sb6 = new StringBuilder("jumpGame, openId:");
        sb6.append(mVarH != null ? mVarH.field_openId : null);
        sb6.append(", appInfo:");
        sb6.append(mVarH == null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorGameTeamWidget", sb6.toString(), null);
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f112136f;
        new g32.r1(((zd2.x0) iVar.P0(zd2.x0.class)).f444313m, ((zd2.x0) iVar.P0(zd2.x0.class)).f444317q.getLong(0), com.tencent.mm.protobuf.g.b(((zd2.x0) iVar.P0(zd2.x0.class)).f444314n), ((zd2.x0) iVar.P0(zd2.x0.class)).f444321u, 0).j();
        hk1 hk1Var = ((zd2.v0) iVar.P0(zd2.v0.class)).S5;
        Integer numValueOf = hk1Var != null ? Integer.valueOf(hk1Var.getInteger(5)) : null;
        StringBuilder sb7 = new StringBuilder("jumpGame platformId:");
        sb7.append(numValueOf);
        sb7.append(", passEmptyOpenId:");
        boolean z16 = this.f112137g;
        sb7.append(z16);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorGameTeamWidget", sb7.toString(), null);
        if ((numValueOf != null && numValueOf.intValue() == 1) || z16) {
            String str2 = mVarH.field_packageName;
            if (str2 == null) {
                str2 = "";
            }
            String str3 = str2;
            ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
            Context context = this.f112138h;
            String str4 = this.f112135e;
            h00 h00Var = h00.f111945a;
            Bundle bundle = new Bundle();
            ((cs.c) i0Var).getClass();
            zMa = com.tencent.mm.pluginsdk.model.app.w.v(context, str3, wXMediaMessage, str4, "", 2, h00Var, bundle);
        } else {
            zMa = ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ma(this.f112138h, this.f112135e, wXMediaMessage, 2, i00.f112031a, new Bundle());
        }
        if (!zMa) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderLiveVisitorGameTeamWidget", "launchAppByWeChat failed, request and toast", null);
            ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).sa(str, this.f112139i, null);
            tw4.u7.makeText(this.f112138h, R.string.dgq, 0).show();
        }
        return oh5.f0.f319900a;
    }
}
