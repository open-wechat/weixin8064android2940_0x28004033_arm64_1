package ga0;

import android.content.res.Resources;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import l44.a0;
import nt0.b2;
import nt0.g9;
import nt0.kc;
import nt0.w1;
import r53.i3;
import rg0.j1;
import rn0.q;
import wq4.eq5;
import wq4.fq5;

/* loaded from: classes7.dex */
public class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f236937d;

    /* renamed from: e */
    public final /* synthetic */ String f236938e;

    /* renamed from: f */
    public final /* synthetic */ int f236939f;

    /* renamed from: g */
    public final /* synthetic */ long f236940g;

    public i(j jVar, String str, String str2, int i16, long j16) {
        this.f236937d = str;
        this.f236938e = str2;
        this.f236939f = i16;
        this.f236940g = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        i8 i8VarH2;
        q qVarU;
        ((a0) n0.c(a0.class)).o7();
        if (w1.s().equalsIgnoreCase(this.f236937d)) {
            i8 i8Var = new i8();
            i8Var.p1(0);
            i8Var.C1(3);
            i8Var.G1(this.f236938e);
            i8Var.h1(g9.m(this.f236938e, kc.a() / 1000));
            d3 d3VarJ = b2.j(this.f236938e);
            Resources resources = a3.f181964e;
            int i16 = this.f236939f == 7 ? R.string.jqh : R.string.jqg;
            Object[] objArr = new Object[4];
            objArr[0] = d3VarJ != null ? d3VarJ.l2() : "";
            objArr[1] = ((a0) n0.c(a0.class)).Ud(this.f236939f).b(a3.f181960a);
            objArr[2] = "<_wc_custom_link_ href='weixin://teenagerModeAgreenAuthorization/" + this.f236940g + "'>";
            objArr[3] = "</_wc_custom_link_>";
            i8Var.g1(resources.getString(i16, objArr));
            i8Var.setType(10000);
            i8Var.i1(i8Var.F0() | 8);
            g9.x(i8Var);
            if (this.f236939f == 7) {
                eq5 eq5Var = new eq5();
                eq5Var.f398405g = 4;
                eq5Var.f398408m = this.f236938e;
                com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
                lVar.f66577d = 4277;
                lVar.f66576c = "/cgi-bin/micromsg-bin/setteenagermodepwd";
                lVar.f66574a = eq5Var;
                lVar.f66575b = new fq5();
                com.tencent.mm.modelbase.o oVarA = lVar.a();
                com.tencent.mm.modelbase.i iVar = new com.tencent.mm.modelbase.i();
                iVar.k(oVarA);
                iVar.j();
            }
            i8VarH2 = ((u1) ((i3) j1.s(i3.class))).Ka().H2(this.f236938e, this.f236940g);
        } else {
            i8VarH2 = ((u1) ((i3) j1.s(i3.class))).Ka().H2(this.f236937d, this.f236940g);
        }
        if (x8.K0(i8VarH2.j()) || (qVarU = q.u(i8VarH2.j())) == null) {
            return;
        }
        qVarU.f347423f = a3.j(R.string.jqa) + qVarU.f347423f;
        i8VarH2.g1(q.t(qVarU, null, null));
        g9.C(i8VarH2);
    }
}
