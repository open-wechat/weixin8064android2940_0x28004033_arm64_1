package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.ViewGroup;
import org.json.JSONException;
import wq4.em1;
import wq4.w12;

/* loaded from: classes3.dex */
public final class m implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ qd2.h0 f107375a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f107376b;

    public m(qd2.h0 h0Var, o oVar) {
        this.f107375a = h0Var;
        this.f107376b = oVar;
    }

    @Override // a65.a
    public Object call(Object obj) throws JSONException {
        String string;
        com.tencent.mm.protobuf.g byteString;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        qd2.h0 h0Var = this.f107375a;
        w12 w12Var = h0Var.f335586v;
        int i16 = fVar.f66520a;
        o oVar = this.f107376b;
        if (i16 == 0 && fVar.f66521b == 0 && (byteString = ((em1) fVar.f66523d).getByteString(1)) != null) {
            w12Var = new w12();
            w12Var.parseFrom(byteString.g());
            com.tencent.mm.sdk.platformtools.m2.j(oVar.f107664i, "getJumpInfo uxinfo = " + w12Var.getString(8), null);
            h0Var.f335586v = w12Var;
            h0Var.f335587w = w12Var.getLong(0);
            h0Var.f335588x = (wq4.h3) w12Var.getCustom(1);
            h0Var.f335589y = w12Var.getString(2);
            h0Var.f335590z = w12Var.getString(3);
            h0Var.A = w12Var.getString(4);
            h0Var.B = w12Var.getString(5);
            h0Var.C = w12Var.getString(6);
            h0Var.D = w12Var.getInteger(7);
            String string2 = w12Var.getString(8);
            if (string2 == null) {
                string2 = "";
            }
            h0Var.E = string2;
            h0Var.F = w12Var.getInteger(10);
            h0Var.G = w12Var.getLong(11);
            tb2.e eVar = oVar.f107660e;
            if (((zd2.c6) eVar.a(zd2.c6.class)).f443668w instanceof qd2.h0) {
                sf2.j5 j5Var = ((zd2.c6) eVar.a(zd2.c6.class)).f443668w;
                kotlin.jvm.internal.o.e(j5Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.view.convert.ShopWindowAdItem");
                if (((qd2.h0) j5Var).f335587w == h0Var.f335587w) {
                    ((zd2.c6) eVar.a(zd2.c6.class)).Q3(h0Var);
                }
            }
        }
        j jVar = o.f107658n;
        ViewGroup viewGroup = oVar.f107665m;
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        Context context = viewGroup.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jVar.a(context, oVar.f107660e, oVar.f107664i, h0Var);
        if (oVar.f107661f.getLiveRole() == 0) {
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.p0 p0Var = (yc2.p0) mVarC;
            yc2.u3 u3Var = yc2.u3.f434608f;
            String strValueOf = String.valueOf(w12Var.getLong(0));
            wq4.h3 h3Var = (wq4.h3) w12Var.getCustom(1);
            String str = (h3Var == null || (string = h3Var.getString(3)) == null) ? "" : string;
            String strValueOf2 = String.valueOf(w12Var.getLong(0));
            String string3 = w12Var.getString(8);
            yc2.p0.Zb(p0Var, u3Var, null, strValueOf, str, strValueOf2, string3 == null ? "" : string3, w12Var.getInteger(10), w12Var.getLong(11), null, null, null, null, false, null, 16128, null);
        }
        return oh5.f0.f319900a;
    }
}
