package tm1;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.s20;

/* loaded from: classes13.dex */
public class r extends i {
    @Override // tm1.i
    public l0 g() {
        return new g(this, this.f365787b);
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x00d8 A[Catch: all -> 0x00e5, Exception -> 0x00e8, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00e5, blocks: (B:144:0x00b6, B:146:0x00bc, B:147:0x00c4, B:159:0x00ea, B:151:0x00d8), top: B:217:0x00b4 }] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x00f9 A[DONT_GENERATE, PHI: r15
  0x00f9: PHI (r15v3 gm1.o) = (r15v1 gm1.o), (r15v5 gm1.o) binds: [B:160:0x00f7, B:153:0x00e2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0110  */
    @Override // tm1.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String h(um1.e r19) {
        /*
            Method dump skipped, instructions count: 642
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tm1.r.h(um1.e):java.lang.String");
    }

    @Override // tm1.i
    public l0 i() {
        return new b0(this, this.f365787b);
    }

    @Override // tm1.i
    public l0 j() {
        return new v(this, this.f365787b);
    }

    @Override // tm1.i
    public boolean k(cm1.j jVar) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        cm1.j jVar2 = this.f365789d;
        if (jVar2 == null) {
            m2.j("MicroMsg.CarDynamicCodeView", "isNeedUpdateViewAgain mCardInfo is null\uff01", null);
            return true;
        }
        if (jVar == null) {
            m2.j("MicroMsg.CarDynamicCodeView", "isNeedUpdateViewAgain false  newCardInfo null\uff01", null);
            return false;
        }
        if (jVar2.q0().E != jVar.q0().E) {
            m2.j("MicroMsg.CarDynamicCodeView", "isNeedUpdateViewAgain is_commom_card is different\uff01", null);
            return true;
        }
        s20 s20Var = this.f365789d.q0().D;
        s20 s20Var2 = jVar.q0().D;
        if ((s20Var == null && s20Var2 != null) || (s20Var != null && s20Var2 == null)) {
            m2.j("MicroMsg.CarDynamicCodeView", "isNeedUpdateViewAgain unavailable_qrcode_field is different\uff01", null);
            return true;
        }
        if (s20Var != null && s20Var2 != null && (str5 = s20Var.f409521d) != null && (str6 = s20Var2.f409521d) != null && str5.equals(str6)) {
            m2.j("MicroMsg.CarDynamicCodeView", "isNeedUpdateViewAgain unavailable_qrcode_field title is different\uff01", null);
            return true;
        }
        s20 s20Var3 = this.f365789d.x0().Z;
        s20 s20Var4 = jVar.x0().Z;
        if ((s20Var3 == null && s20Var4 != null) || (s20Var3 != null && s20Var4 == null)) {
            m2.j("MicroMsg.CarDynamicCodeView", "isNeedUpdateViewAgain pay_and_qrcode_field  is diffrent\uff01", null);
            return true;
        }
        if (s20Var3 != null && s20Var4 != null && (str3 = s20Var3.f409521d) != null && (str4 = s20Var4.f409521d) != null && !str3.equals(str4)) {
            m2.j("MicroMsg.CarDynamicCodeView", "isNeedUpdateViewAgain pay_and_qrcode_field title is diffrent\uff01", null);
            return true;
        }
        if (s20Var3 == null || s20Var4 == null || (str = s20Var3.f409523f) == null || (str2 = s20Var4.f409523f) == null || str.equals(str2)) {
            return false;
        }
        m2.j("MicroMsg.CarDynamicCodeView", "isNeedUpdateViewAgain pay_and_qrcode_field aux_title  is diffrent\uff01", null);
        return true;
    }
}
