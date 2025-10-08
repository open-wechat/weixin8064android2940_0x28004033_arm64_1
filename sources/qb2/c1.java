package qb2;

import java.util.ArrayList;
import wq4.m21;
import wq4.th1;

/* loaded from: classes3.dex */
public final class c1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.r f334215a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e4 f334216b;

    public c1(di5.r rVar, e4 e4Var) {
        this.f334215a = rVar;
        this.f334216b = e4Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        m21 m21Var;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.f66520a == 0 && fVar.f66521b == 0 && (m21Var = (m21) fVar.f66523d) != null) {
            e4 e4Var = this.f334216b;
            zd2.b5 b5Var = (zd2.b5) e4Var.l(zd2.b5.class);
            ArrayList arrayList = b5Var.f443607f;
            arrayList.clear();
            arrayList.addAll(m21Var.getList(1));
            ArrayList arrayList2 = b5Var.f443609h;
            arrayList2.clear();
            arrayList2.addAll(m21Var.getList(3));
            b5Var.f443610i = m21Var.getInteger(5);
            b5Var.f443611m = m21Var.getInteger(6);
            b5Var.f443608g = (th1) m21Var.getCustom(7);
            String string = m21Var.getString(13);
            if (string == null) {
                string = "";
            }
            b5Var.f443612n = string;
            b5Var.f443613o = m21Var.getInteger(19);
            ((zd2.x0) e4Var.l(zd2.x0.class)).f444317q.set(1, Integer.valueOf(m21Var.getInteger(5)));
            ((zd2.v0) e4Var.l(zd2.v0.class)).f444178l4 = m21Var.getInteger(9);
            ((zd2.v0) e4Var.l(zd2.v0.class)).f444183m4 = m21Var.getInteger(10);
            ((zd2.v0) e4Var.l(zd2.v0.class)).f444121a5.clear();
            ((zd2.v0) e4Var.l(zd2.v0.class)).f444121a5.addAll(m21Var.getList(11));
            if (!md2.k4.f304092a.A1()) {
                zd2.b5 b5Var2 = (zd2.b5) e4Var.l(zd2.b5.class);
                StringBuilder sb6 = new StringBuilder("online member enableComment:");
                th1 th1Var = ((zd2.b5) b5Var2.business(zd2.b5.class)).f443608g;
                sb6.append(th1Var != null ? Integer.valueOf(th1Var.getInteger(1)) : null);
                com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveOnlineMemberSlice", sb6.toString(), null);
                th1 th1Var2 = ((zd2.b5) b5Var2.business(zd2.b5.class)).f443608g;
                if (th1Var2 != null) {
                    if (th1Var2.getInteger(1) == 1) {
                        ((zd2.v0) b5Var2.business(zd2.v0.class)).f444226u = true;
                    } else if (th1Var2.getInteger(1) == 0) {
                        ((zd2.v0) b5Var2.business(zd2.v0.class)).f444226u = false;
                    }
                }
            }
        }
        di5.r rVar = this.f334215a;
        if (rVar == null) {
            return null;
        }
        rVar.E(Integer.valueOf(fVar.f66521b), Integer.valueOf(fVar.f66520a), fVar.f66522c, fVar.f66523d);
        return oh5.f0.f319900a;
    }
}
