package uk2;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import java.util.List;
import qb2.nc;
import sf2.j5;
import tw4.u7;
import wq4.j15;
import wq4.kd;
import wq4.mp1;
import wq4.oh5;
import wq4.zk2;
import zd2.c6;
import zd2.d5;
import zd2.y6;

/* loaded from: classes3.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.s {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qp2.f f373596d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f373597e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f373598f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ qd2.k0 f373599g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(qp2.f fVar, h1 h1Var, boolean z16, qd2.k0 k0Var) {
        super(5);
        this.f373596d = fVar;
        this.f373597e = h1Var;
        this.f373598f = z16;
        this.f373599g = k0Var;
    }

    @Override // di5.s
    public Object v(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) throws Resources.NotFoundException {
        d5 d5Var;
        y6 y6Var;
        zk2 zk2Var;
        zk2 zk2Var2;
        kd kdVar;
        oh5 oh5Var;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Number) obj2).intValue();
        int iIntValue = ((Number) obj3).intValue();
        mp1 mp1Var = (mp1) obj5;
        this.f373596d.b();
        String string = null;
        if (zBooleanValue || iIntValue == -200187) {
            if (this.f373598f) {
                tb2.e eVar = tb2.e.f363001m;
                if ((eVar == null || (zk2Var2 = ((c6) eVar.a(c6.class)).D) == null || zk2Var2.getInteger(0) != 1) ? false : true) {
                    nc ncVar = nc.f334681a;
                    c6 c6Var = (c6) ncVar.i(c6.class);
                    if (((c6Var == null || (zk2Var = c6Var.D) == null || zk2Var.getInteger(1) != 0) ? false : true) && (d5Var = (d5) ncVar.i(d5.class)) != null && (y6Var = d5Var.f443725g) != null) {
                        h1 h1Var = this.f373597e;
                        d5 d5Var2 = (d5) ncVar.i(d5.class);
                        if (d5Var2 != null) {
                            d5Var2.A3(null);
                        }
                        j15 j15Var = y6Var.f444357e;
                        if (j15Var != null) {
                            j15Var.set(5, 0);
                        }
                        h1Var.M.notifyDataSetChanged();
                    }
                }
            }
            this.f373599g.G = this.f373598f;
            this.f373597e.F();
            bh0.a aVar = ((c6) this.f373597e.f373698f.a(c6.class)).f443652o;
            boolean z16 = this.f373598f;
            h1 h1Var2 = this.f373597e;
            if (z16) {
                aVar.getClass();
                List<j5> list = aVar.f15864a;
                kotlin.jvm.internal.o.f(list, "list");
                synchronized (list) {
                    for (j5 it : list) {
                        kotlin.jvm.internal.o.g(it, "it");
                        if (it instanceof qd2.m0) {
                            ((qd2.m0) it).G = 0;
                        } else if (it instanceof qd2.h0) {
                            ((qd2.h0) it).D = 0;
                        }
                    }
                }
            }
            h1Var2.M.Z(aVar);
            if (this.f373598f) {
                this.f373597e.z();
            }
            this.f373597e.getClass();
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveShoppingListPlugin", "issue coupon failed", null);
            Context context = this.f373597e.f373696d.getContext();
            if (mp1Var != null && (kdVar = (kd) mp1Var.getCustom(0)) != null && (oh5Var = kdVar.f403045e) != null) {
                string = oh5Var.f406577d;
            }
            if (string == null) {
                string = this.f373597e.f373696d.getContext().getResources().getString(R.string.edx, Integer.valueOf(iIntValue));
                kotlin.jvm.internal.o.f(string, "getString(...)");
            }
            u7.g(context, string);
        }
        return oh5.f0.f319900a;
    }
}
