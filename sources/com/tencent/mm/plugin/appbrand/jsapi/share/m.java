package com.tencent.mm.plugin.appbrand.jsapi.share;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.ui.v9;
import nt0.qc;

/* loaded from: classes7.dex */
public class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ q f78272d;

    /* renamed from: e */
    public final /* synthetic */ v9 f78273e;

    /* renamed from: f */
    public final /* synthetic */ boolean f78274f;

    /* renamed from: g */
    public final /* synthetic */ k6 f78275g;

    /* renamed from: h */
    public final /* synthetic */ boolean f78276h;

    /* renamed from: i */
    public final /* synthetic */ Intent f78277i;

    /* renamed from: m */
    public final /* synthetic */ y f78278m;

    public m(y yVar, q qVar, v9 v9Var, boolean z16, k6 k6Var, boolean z17, Intent intent) {
        this.f78278m = yVar;
        this.f78272d = qVar;
        this.f78273e = v9Var;
        this.f78274f = z16;
        this.f78275g = k6Var;
        this.f78276h = z17;
        this.f78277i = intent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public void run() {
        String str;
        String str2;
        dx4.b bVar;
        AppBrandInitConfigWC appBrandInitConfigWCA0;
        q qVar = this.f78272d;
        ue.h.a(qVar.f78319a).f(new k(this));
        boolean z16 = this.f78274f;
        y yVar = this.f78278m;
        Intent intent = this.f78277i;
        boolean z17 = this.f78276h;
        if (!z16) {
            oq4.l.v(qVar.f78319a, z17 ? ".ui.transmit.SelectConversationDirectSelectUI" : ".ui.transmit.SelectConversationUI", intent, yVar.f78432g);
            if (z17) {
                return;
            }
            qVar.f78319a.overridePendingTransition(R.anim.e0, R.anim.p);
            return;
        }
        boolean z18 = qVar instanceof a0;
        String strB = j2.b(qc.c(qVar.C, ""));
        String strC = qc.c(qVar.f78327i, "");
        k6 k6Var = this.f78275g;
        if (k6Var == null || (appBrandInitConfigWCA0 = k6Var.a0()) == null) {
            str = null;
            str2 = null;
        } else {
            str = appBrandInitConfigWCA0.f72850f;
            str2 = appBrandInitConfigWCA0.f72849e;
        }
        zm4.d dVar = new zm4.d();
        dVar.M(qc.b(Integer.valueOf(qVar.f78323e), 0));
        dVar.O(qc.c(qVar.f78341w, ""));
        dVar.R(strC);
        dVar.G(qc.c(qVar.f78326h, ""));
        dVar.Q(qc.c(str, ""));
        bn4.b bVar2 = new bn4.b();
        int i16 = bVar2.f437858d;
        bVar2.set(i16 + 6, 33);
        bVar2.set(i16 + 2, qc.c(qVar.f78324f, ""));
        bVar2.set(i16 + 3, qc.c(qVar.f78325g, ""));
        String strC2 = qc.c(qVar.f78341w, "");
        int i17 = bVar2.f17155e;
        bVar2.set(i17 + 11, strC2);
        bVar2.set(i17 + 12, qc.c(str2, ""));
        bVar2.set(i17 + 38, dVar);
        if (z18) {
            dx4.a aVar = new dx4.a();
            aVar.p(strB);
            aVar.o(bVar2);
            a0 a0Var = (a0) qVar;
            zm4.a aVar2 = new zm4.a();
            aVar2.r(a0Var.P);
            aVar2.m(qc.c(a0Var.Q, ""));
            aVar2.o(qc.c(a0Var.S, ""));
            aVar2.p(qc.c(a0Var.R, ""));
            dVar.E(aVar2);
            bVar = aVar;
        } else {
            dx4.b bVar3 = new dx4.b();
            bVar3.p(strB);
            bVar3.o(bVar2);
            bVar = bVar3;
        }
        if (z17) {
            String stringExtra = intent.getStringExtra("Select_Conv_User");
            l lVar = new l(this);
            ds2.t tVar = new ds2.t();
            tVar.f215826b = lVar;
            ds2.a0.bc();
            tVar.f215827c = ds2.y.f215832a;
            ((b45.b0) ((ds2.a0) bv4.n0.c(ds2.a0.class))).aa(qVar.f78319a, bVar, stringExtra, tVar);
            return;
        }
        ds2.r rVar = new ds2.r();
        rVar.f215817b = yVar.f78432g;
        rVar.f215820e = false;
        if (qVar.f78329k || qVar.f78322d) {
            rVar.f215821f = false;
        }
        ((b45.d0) ((ds2.b0) bv4.n0.c(ds2.b0.class))).da(qVar.f78319a, bVar, rVar);
    }
}
