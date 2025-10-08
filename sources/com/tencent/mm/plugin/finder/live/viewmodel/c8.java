package com.tencent.mm.plugin.finder.live.viewmodel;

import java.util.LinkedList;
import org.json.JSONException;
import wq4.ay2;
import wq4.t04;
import wq4.zx2;

/* loaded from: classes3.dex */
public final class c8 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e8 f110539a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f110540b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a8 f110541c;

    public c8(e8 e8Var, boolean z16, a8 a8Var) {
        this.f110539a = e8Var;
        this.f110540b = z16;
        this.f110541c = a8Var;
    }

    @Override // a65.a
    public Object call(Object obj) throws JSONException {
        LinkedList<zx2> list;
        LinkedList<zx2> list2;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        e8 e8Var = this.f110539a;
        ah0.v.V(new b8(e8Var));
        int i16 = fVar.f66520a;
        boolean z16 = this.f110540b;
        a8 a8Var = this.f110541c;
        if (i16 == 0 && fVar.f66521b == 0) {
            ay2 ay2Var = e8Var.f110630f;
            if (ay2Var != null && (list = ay2Var.getList(0)) != null) {
                for (zx2 zx2Var : list) {
                    if (kotlin.jvm.internal.o.b(zx2Var.getString(0), a8Var.f110493d.getString(0))) {
                        zx2Var.set(2, Integer.valueOf(a8Var.f110493d.getInteger(2)));
                        ay2 ay2Var2 = e8Var.f110630f;
                        if (ay2Var2 != null && (list2 = ay2Var2.getList(0)) != null) {
                            for (zx2 zx2Var2 : list2) {
                                if (zx2Var2 != null) {
                                    com.tencent.mm.sdk.platformtools.m2.j("SimpleUIComponent_set", "GameRankSwitch appid:" + zx2Var2.getString(0) + ", name:" + zx2Var2.getString(1) + ", enable:" + zx2Var2.getInteger(2), null);
                                }
                            }
                        }
                        k12.b bVar = k12.b.f285577e;
                        q12.f fVar2 = new q12.f();
                        t04 t04VarE = fVar2.e();
                        ay2 ay2Var3 = new ay2();
                        ay2 ay2Var4 = e8Var.f110630f;
                        ay2Var3.parseFrom(ay2Var4 != null ? ay2Var4.toByteArray() : null);
                        t04VarE.set(11, ay2Var3);
                        bVar.B0(fVar2, q12.j.f332237s);
                    }
                }
            }
            if (e8Var.f110634m) {
                if (z16) {
                    bv4.m mVarC = bv4.n0.c(yc2.p0.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    yc2.p0 p0Var = (yc2.p0) mVarC;
                    String string = a8Var.f110493d.getString(0);
                    yc2.p0.jd(p0Var, 5, string == null ? "" : string, 0, 4, null);
                } else {
                    bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
                    kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                    yc2.p0 p0Var2 = (yc2.p0) mVarC2;
                    String string2 = a8Var.f110493d.getString(0);
                    yc2.p0.jd(p0Var2, 7, string2 == null ? "" : string2, 0, 4, null);
                }
            }
        } else {
            a8Var.f110493d.set(2, Integer.valueOf(!z16 ? 1 : 0));
            StringBuilder sb6 = new StringBuilder("CgiFinderLiveModBasicInfo failed, reset ");
            zx2 zx2Var3 = a8Var.f110493d;
            String string3 = zx2Var3.getString(0);
            if (string3 == null) {
                string3 = "";
            }
            sb6.append(string3);
            sb6.append(", ");
            sb6.append(zx2Var3.getInteger(2));
            com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, sb6.toString(), null);
            if (e8Var.f110634m && z16) {
                yc2.p0 p0Var3 = (yc2.p0) bv4.n0.c(yc2.p0.class);
                String string4 = zx2Var3.getString(0);
                p0Var3.dd(6, string4 != null ? string4 : "", fVar.f66521b);
            }
        }
        return oh5.f0.f319900a;
    }
}
