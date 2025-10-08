package com.tencent.mm.plugin.finder.live.plugin;

import wq4.cu2;
import wq4.em1;
import wq4.tm6;

/* loaded from: classes3.dex */
public final class t70 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ sf2.j5 f108386a;

    /* renamed from: b */
    public final /* synthetic */ y70 f108387b;

    /* renamed from: c */
    public final /* synthetic */ boolean f108388c;

    /* renamed from: d */
    public final /* synthetic */ boolean f108389d;

    public t70(sf2.j5 j5Var, y70 y70Var, boolean z16, boolean z17) {
        this.f108386a = j5Var;
        this.f108387b = y70Var;
        this.f108388c = z16;
        this.f108389d = z17;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.protobuf.g byteString;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        sf2.j5 j5Var = this.f108386a;
        cu2 cu2Var = ((qd2.m0) j5Var).f335606v;
        kotlin.jvm.internal.o.e(j5Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.view.convert.ShopWindowShelfProductItem");
        qd2.m0 m0Var = (qd2.m0) j5Var;
        y70 y70Var = this.f108387b;
        String str = y70Var.f109107t;
        String string = m0Var.f335606v.getString(17);
        if (string == null) {
            string = "";
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "fxxkshopreport requestId bubbleClick, ".concat(string), null);
        zd2.v0 v0Var = (zd2.v0) y70Var.P0(zd2.v0.class);
        String string2 = m0Var.f335606v.getString(17);
        if (string2 == null) {
            string2 = "";
        }
        v0Var.z6(string2);
        if (fVar.f66520a == 0 && fVar.f66521b == 0 && (byteString = ((em1) fVar.f66523d).getByteString(1)) != null) {
            cu2 cu2Var2 = new cu2();
            try {
                cu2Var2.parseFrom(byteString.g());
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
            String string3 = cu2Var2.getString(17);
            if (string3 != null) {
                if (!(string3.length() > 0)) {
                    string3 = null;
                }
                if (string3 != null) {
                    com.tencent.mm.sdk.platformtools.m2.j(y70Var.f109107t, "fxxkshopreport requestId bubbleClick cgiback, ".concat(string3), null);
                    ((zd2.v0) y70Var.P0(zd2.v0.class)).z6(string3);
                }
            }
            m0Var.f335606v = cu2Var2;
            m0Var.f335607w = cu2Var2.getLong(0);
            m0Var.f335608x = m0Var.f335606v.getString(1);
            m0Var.f335609y = m0Var.f335606v.getList(2);
            m0Var.f335610z = m0Var.f335606v.getInteger(3);
            m0Var.A = m0Var.f335606v.getInteger(4);
            m0Var.B = m0Var.f335606v.getInteger(5);
            m0Var.C = m0Var.f335606v.getInteger(6);
            m0Var.D = m0Var.f335606v.getString(7);
            m0Var.E = (wq4.la0) m0Var.f335606v.getCustom(8);
            m0Var.F = (wq4.la0) m0Var.f335606v.getCustom(9);
            m0Var.G = m0Var.f335606v.getInteger(10);
            m0Var.H = m0Var.f335606v.getInteger(11);
            m0Var.I = m0Var.f335606v.getInteger(12);
            m0Var.f335605J = m0Var.f335606v.getString(13);
            m0Var.K = m0Var.f335606v.getString(15);
            m0Var.L = -1;
            m0Var.M = (wq4.rh0) m0Var.f335606v.getCustom(20);
            m0Var.f335606v.getString(23);
            m0Var.f335606v.getString(14);
            m0Var.f335606v.getInteger(18);
            m0Var.N = (tm6) m0Var.f335606v.getCustom(33);
            m0Var.P = m0Var.f335606v.getList(35);
            if (((zd2.c6) y70Var.P0(zd2.c6.class)).f443668w instanceof qd2.m0) {
                sf2.j5 j5Var2 = ((zd2.c6) y70Var.P0(zd2.c6.class)).f443668w;
                kotlin.jvm.internal.o.e(j5Var2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.view.convert.ShopWindowShelfProductItem");
                if (((qd2.m0) j5Var2).f335607w == cu2Var2.getLong(0)) {
                    ((zd2.c6) y70Var.P0(zd2.c6.class)).Q3(m0Var);
                }
            }
        }
        y70Var.y1(m0Var, this.f108388c, this.f108389d);
        return oh5.f0.f319900a;
    }
}
