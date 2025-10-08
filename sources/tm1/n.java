package tm1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class n extends i {
    @Override // tm1.i
    public l0 g() {
        return new g(this, this.f365787b);
    }

    @Override // tm1.i
    public String h(um1.e eVar) {
        return this.f365789d.q0().f416322o;
    }

    @Override // tm1.i
    public l0 i() {
        return new b0(this, this.f365787b);
    }

    @Override // tm1.i
    public l0 j() {
        return new d0(this, this.f365787b);
    }

    @Override // tm1.i
    public boolean k(cm1.j jVar) {
        cm1.j jVar2 = this.f365789d;
        if (jVar2 == null) {
            m2.j("MicroMsg.CardCodeView", "isNeedUpdateViewAgain mCardInfo is null\uff01", null);
            return true;
        }
        if (jVar == null) {
            m2.j("MicroMsg.CardCodeView", "isNeedUpdateViewAgain false  newCardInfo null\uff01", null);
            return false;
        }
        String str = jVar2.q0().f416322o;
        String str2 = jVar.q0().f416322o;
        if (x8.K0(str) || x8.K0(str2) || str.equals(str2)) {
            return false;
        }
        m2.j("MicroMsg.CardCodeView", "isNeedUpdateViewAgain   code  is diffrent\uff01", null);
        return true;
    }
}
