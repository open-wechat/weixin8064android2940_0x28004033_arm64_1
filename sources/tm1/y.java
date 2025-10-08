package tm1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.s20;

/* loaded from: classes13.dex */
public class y extends i {

    /* renamed from: l, reason: collision with root package name */
    public String f365851l = "";

    @Override // tm1.i
    public l0 g() {
        return new x(this, this.f365787b);
    }

    @Override // tm1.i
    public String h(um1.e eVar) {
        return !x8.K0(this.f365789d.q0().C) ? this.f365789d.q0().C : (!this.f365789d.K() || x8.K0(this.f365851l)) ? this.f365789d.q0().f416322o : this.f365851l;
    }

    @Override // tm1.i
    public l0 i() {
        return new z(this, this.f365787b);
    }

    @Override // tm1.i
    public l0 j() {
        return new a0(this, this.f365787b);
    }

    @Override // tm1.i
    public boolean k(cm1.j jVar) {
        String str;
        String str2;
        String str3;
        String str4;
        cm1.j jVar2 = this.f365789d;
        if (jVar2 == null) {
            m2.j("MicroMsg.CardCodeView", "isNeedUpdateViewAgain mCardInfo is null\uff01", null);
            return true;
        }
        if (jVar == null) {
            m2.j("MicroMsg.CardCodeView", "isNeedUpdateViewAgain false  newCardInfo null\uff01", null);
            return false;
        }
        String str5 = jVar2.q0().f416322o;
        String str6 = jVar.q0().f416322o;
        if (!x8.K0(str5) && !x8.K0(str6) && !str5.equals(str6)) {
            m2.j("MicroMsg.CardCodeView", "isNeedUpdateViewAgain   code  is diffrent\uff01", null);
            return true;
        }
        s20 s20Var = this.f365789d.x0().Z;
        s20 s20Var2 = jVar.x0().Z;
        if ((s20Var == null && s20Var2 != null) || (s20Var != null && s20Var2 == null)) {
            m2.j("MicroMsg.CardCodeView", "isNeedUpdateViewAgain pay_and_qrcode_field  is diffrent\uff01", null);
            return true;
        }
        if (s20Var != null && s20Var2 != null && (str3 = s20Var.f409521d) != null && (str4 = s20Var2.f409521d) != null && !str3.equals(str4)) {
            m2.j("MicroMsg.CardCodeView", "isNeedUpdateViewAgain pay_and_qrcode_field title is diffrent\uff01", null);
            return true;
        }
        if (s20Var != null && s20Var2 != null && (str = s20Var.f409523f) != null && (str2 = s20Var2.f409523f) != null && !str.equals(str2)) {
            m2.j("MicroMsg.CardCodeView", "isNeedUpdateViewAgain pay_and_qrcode_field aux_title  is diffrent\uff01", null);
            return true;
        }
        if (!this.f365789d.K() || x8.K0(this.f365851l)) {
            return false;
        }
        m2.j("MicroMsg.CardCodeView", "dynamicCode updated\uff01", null);
        return true;
    }
}
