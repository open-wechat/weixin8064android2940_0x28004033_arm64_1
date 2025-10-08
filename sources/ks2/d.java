package ks2;

import bv4.n0;
import com.tencent.mm.plugin.fts.d0;
import com.tencent.mm.plugin.fts.o;
import com.tencent.tav.coremedia.TimeUtil;
import gl.e3;
import java.util.LinkedList;
import java.util.List;
import lt4.f;
import lt4.h0;
import lt4.i;
import lt4.i0;
import lt4.v;
import nt0.kc;
import qp4.m1;
import wq4.a24;
import wq4.ab0;
import wq4.hi4;

/* loaded from: classes9.dex */
public final class d extends fs2.c {

    /* renamed from: n, reason: collision with root package name */
    public long f293956n;

    /* renamed from: o, reason: collision with root package name */
    public long f293957o;

    /* renamed from: p, reason: collision with root package name */
    public String f293958p = "";

    /* renamed from: q, reason: collision with root package name */
    public long f293959q;

    /* renamed from: r, reason: collision with root package name */
    public long f293960r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ e f293961s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ a24 f293962t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ hi4 f293963u;

    public d(e eVar, a24 a24Var, hi4 hi4Var) {
        this.f293961s = eVar;
        this.f293962t = a24Var;
        this.f293963u = hi4Var;
    }

    @Override // fs2.c
    public boolean i() {
        o oVar = ((d0) n0.c(d0.class)).f129185f;
        a24 a24Var = this.f293962t;
        if (a24Var != null) {
            int i16 = a24Var.f394380f;
            if (i16 <= 0) {
                i16 = 31536000;
            }
            i0 i0Var = e3.f249100g;
            i0Var.getClass();
            i iVarD = e3.f249103m.x(Long.valueOf(kc.c() - (i16 * 1000))).d(e3.f249104n.i(0L));
            if (i0Var instanceof v) {
                throw new IllegalArgumentException("Not support multi table delete");
            }
            this.f293956n = new f(i0Var.c(), iVarD.c(), iVarD.e()).f(oVar.l());
            LinkedList items = a24Var.f394378d;
            kotlin.jvm.internal.o.f(items, "items");
            for (List<ab0> list : zs4.b.c(items, 50)) {
                oVar.a();
                for (ab0 ab0Var : list) {
                    String str = ab0Var.f394592d;
                    if (str != null && (wk5.n0.K(str) ^ true)) {
                        e3 e3Var = new e3();
                        e3Var.G0(ab0Var.f394592d);
                        e3Var.F0(0L);
                        e3Var.I0(ab0Var.f394593e * 1000);
                        e3Var.replaceToDB(oVar.l(), false);
                    }
                }
                oVar.d();
            }
            this.f293958p = a24Var.f394379e + ' ' + m1.d(TimeUtil.YYYY2MM2DD_HH1MM1SS, a24Var.f394379e);
            this.f293959q = (long) a24Var.f394378d.size();
        }
        hi4 hi4Var = this.f293963u;
        if (hi4Var != null) {
            i0 i0Var2 = e3.f249100g;
            i0Var2.getClass();
            h0 h0VarI = e3.f249104n.i(1L);
            if (i0Var2 instanceof v) {
                throw new IllegalArgumentException("Not support multi table delete");
            }
            this.f293957o = new f(i0Var2.c(), h0VarI.c(), h0VarI.e()).f(oVar.l());
            LinkedList items2 = hi4Var.f400815d;
            kotlin.jvm.internal.o.f(items2, "items");
            for (List<ab0> list2 : zs4.b.c(items2, 50)) {
                oVar.a();
                for (ab0 ab0Var2 : list2) {
                    String str2 = ab0Var2.f394592d;
                    if (str2 != null && (wk5.n0.K(str2) ^ true)) {
                        e3 e3Var2 = new e3();
                        e3Var2.G0("net@" + ab0Var2.f394592d);
                        e3Var2.F0(1L);
                        e3Var2.I0(kc.c());
                        e3Var2.replaceToDB(oVar.l(), false);
                    }
                }
                oVar.d();
            }
            this.f293960r = hi4Var.f400815d.size();
        }
        this.f293961s.f293964f = e3.f249100g.h(e3.f249101h.h()).a().n(oVar.l());
        return true;
    }

    @Override // fs2.c
    public String j() {
        return "deleteLocalResult:" + this.f293956n + " deleteNetWorkResult:" + this.f293957o + " localUpdateTime:" + this.f293958p + " localDictCount:" + this.f293959q + " netWorkCount:" + this.f293960r + " currentDictCount:" + this.f293961s.f293964f;
    }
}
