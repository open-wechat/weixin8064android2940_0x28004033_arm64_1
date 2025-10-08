package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.ui.nk;
import qb2.ge;
import wq4.cu2;
import wq4.ko1;
import wq4.la0;
import wq4.so1;
import x52.nl;
import y62.to;

/* loaded from: classes3.dex */
public final class yc {

    /* renamed from: a, reason: collision with root package name */
    public final ViewGroup f110425a;

    /* renamed from: b, reason: collision with root package name */
    public final to f110426b;

    /* renamed from: c, reason: collision with root package name */
    public final String f110427c;

    /* renamed from: d, reason: collision with root package name */
    public final View f110428d;

    /* renamed from: e, reason: collision with root package name */
    public final View f110429e;

    /* renamed from: f, reason: collision with root package name */
    public final View f110430f;

    /* renamed from: g, reason: collision with root package name */
    public kotlinx.coroutines.q2 f110431g;

    public yc(ViewGroup root, to controller) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(controller, "controller");
        this.f110425a = root;
        this.f110426b = controller;
        this.f110427c = "LiveProductGiftCardWidget";
        this.f110428d = root.findViewById(R.id.tpf);
        this.f110429e = root.findViewById(R.id.tpe);
        this.f110430f = root.findViewById(R.id.tpg);
    }

    public static final void a(yc ycVar, ko1 ko1Var) {
        la0 la0Var;
        com.tencent.mm.protobuf.g byteString;
        com.tencent.mm.sdk.platformtools.m2.j(ycVar.f110427c, "jumpProductDetail", null);
        cu2 cu2Var = new cu2();
        so1 so1Var = (so1) ko1Var.getCustom(1);
        byte[] bArrG = (so1Var == null || (byteString = so1Var.getByteString(3)) == null) ? null : byteString.g();
        if (bArrG == null) {
            cu2Var = null;
        } else {
            try {
                cu2Var.parseFrom(bArrG);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        if (cu2Var == null || (la0Var = (la0) cu2Var.getCustom(8)) == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(ycVar.f110427c, "jumpProductDetail jumpInfo.appid:" + la0Var.getString(0) + ", jumpInfo.path:" + la0Var.getString(1), null);
        j11.w0 w0Var = new j11.w0();
        String string = la0Var.getString(0);
        if (string == null) {
            string = "";
        }
        w0Var.f275952b = string;
        String string2 = la0Var.getString(1);
        w0Var.f275960f = string2 != null ? string2 : "";
        w0Var.f275967k = 1205;
        float f16 = nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).y;
        if (com.tencent.mm.sdk.platformtools.a3.f181964e.getConfiguration().orientation == 2) {
            f16 = nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).x;
        }
        w0Var.G = new HalfScreenConfig(true, (int) ((nl.f420402a.n() / 100.0f) * f16), null, false, null, false, null, h21.a2.f258102f, true, false, null, null, true, false, null, false, 0, null, 0, 0, 0, false, false, false, null, false, null, 0, false, null, true, 0, false, true, false, false, null, null, null, false, null, null, false, -1073746308, 2045, null);
        ge geVar = new ge();
        geVar.f334406n = false;
        geVar.f334411s = true;
        w0Var.f275965i = geVar;
        qb2.d4 d4Var = qb2.d4.f334257a;
        Context context = ycVar.f110428d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        tb2.e liveRoomData = ycVar.f110426b.getStore().getLiveRoomData();
        kc kcVar = ycVar.f110426b.f208501e;
        d4Var.o(context, liveRoomData, w0Var, kcVar instanceof k0 ? (k0) kcVar : null);
    }

    public final void b(String source) {
        kotlin.jvm.internal.o.g(source, "source");
        this.f110425a.setVisibility(8);
        kotlinx.coroutines.q2 q2Var = this.f110431g;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f110427c, "dismiss for ".concat(source), null);
    }
}
