package com.tencent.mm.plugin.luckymoney.model;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import wq4.cd3;
import wq4.fm3;
import wq4.ka5;
import wq4.la5;

/* loaded from: classes10.dex */
public class h3 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f136681a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f136682b;

    public h3(com.tencent.mm.ui.widget.dialog.r3 r3Var, Context context) {
        this.f136681a = r3Var;
        this.f136682b = context;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopePreview", "do confirm errType: %s, errCode: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        if (fVar.f66520a != 0 || fVar.f66521b != 0) {
            com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f136681a;
            if (r3Var != null) {
                r3Var.dismiss();
            }
            String string = fVar.f66522c;
            if (x8.K0(string)) {
                string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.l0g);
            }
            tw4.e1.x(this.f136682b, string, "", com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.gk9), new g3(this));
            return null;
        }
        Iterator it = ((cd3) fVar.f66523d).f396336d.iterator();
        while (it.hasNext()) {
            ka5 ka5Var = (ka5) it.next();
            rn0.q qVarU = rn0.q.u(ka5Var.f403004d);
            rn0.c cVar = (rn0.c) qVarU.x(rn0.c.class);
            fm3 fm3Var = new fm3();
            fm3Var.f399168e = cVar.f347219e;
            fm3Var.f399171h = cVar.f347220f;
            fm3Var.f399169f = cVar.f347223i;
            fm3Var.f399172i = cVar.f347224j;
            fm3Var.f399170g = cVar.f347225k;
            fm3Var.f399173m = cVar.f347226l;
            fm3Var.f399183w = cVar.f347237w;
            fm3Var.A = cVar.f347238x;
            fm3Var.f399184x = cVar.f347240z;
            fm3Var.B = cVar.A;
            fm3Var.D = cVar.B;
            fm3Var.f399185y = cVar.C;
            fm3Var.C = cVar.D;
            fm3Var.E = cVar.E;
            fm3Var.F = cVar.F;
            fm3Var.G = cVar.G;
            fm3Var.f399177q = cVar.f347231q;
            fm3Var.f399178r = cVar.f347232r;
            fm3Var.f399175o = cVar.f347229o;
            fm3Var.f399176p = cVar.f347230p;
            la5 la5Var = ka5Var.f403007g;
            if (la5Var != null) {
                la5Var.G = cVar.f347227m;
            }
            f3 f3Var = new f3(this, ka5Var, qVarU);
            AtomicInteger atomicInteger = new AtomicInteger(0);
            i13.f fVar2 = (i13.f) bv4.n0.c(i13.f.class);
            String str = fm3Var.f399168e;
            String str2 = fm3Var.f399171h;
            i3 i3Var = new i3(atomicInteger, f3Var);
            r2 r2Var = (r2) fVar2;
            r2Var.getClass();
            r2Var.Pa(str, str2, "", new c2(r2Var, i3Var));
            i13.f fVar3 = (i13.f) bv4.n0.c(i13.f.class);
            String str3 = fm3Var.f399169f;
            String str4 = fm3Var.f399172i;
            j3 j3Var = new j3(atomicInteger, f3Var);
            r2 r2Var2 = (r2) fVar3;
            r2Var2.getClass();
            r2Var2.Pa(str3, str4, "", new c2(r2Var2, j3Var));
            i13.f fVar4 = (i13.f) bv4.n0.c(i13.f.class);
            String str5 = fm3Var.f399170g;
            String str6 = fm3Var.f399173m;
            k3 k3Var = new k3(atomicInteger, f3Var);
            r2 r2Var3 = (r2) fVar4;
            r2Var3.getClass();
            r2Var3.Pa(str5, str6, "", new c2(r2Var3, k3Var));
            i13.f fVar5 = (i13.f) bv4.n0.c(i13.f.class);
            String str7 = fm3Var.f399177q;
            String str8 = fm3Var.f399178r;
            l3 l3Var = new l3(atomicInteger, f3Var);
            r2 r2Var4 = (r2) fVar5;
            r2Var4.getClass();
            r2Var4.Pa(str7, str8, "", new c2(r2Var4, l3Var));
            i13.f fVar6 = (i13.f) bv4.n0.c(i13.f.class);
            String str9 = fm3Var.f399175o;
            String str10 = fm3Var.f399176p;
            m3 m3Var = new m3(atomicInteger, f3Var);
            r2 r2Var5 = (r2) fVar6;
            r2Var5.getClass();
            r2Var5.Pa(str9, str10, "", new c2(r2Var5, m3Var));
            ((r2) ((i13.f) bv4.n0.c(i13.f.class))).hb(la5Var, true);
        }
        return null;
    }
}
