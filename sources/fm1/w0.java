package fm1;

import com.tencent.mm.autogen.events.GiftCardEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.storage.i8;
import dl.zg;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public class w0 extends com.tencent.mm.sdk.event.n implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public long f231756d;

    /* renamed from: e, reason: collision with root package name */
    public String f231757e;

    public w0() {
        super(0);
        this.f231756d = 0L;
        this.f231757e = "";
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        GiftCardEvent giftCardEvent = (GiftCardEvent) iEvent;
        if (!(giftCardEvent instanceof GiftCardEvent)) {
            return false;
        }
        zg zgVar = giftCardEvent.f51770g;
        String str = zgVar.f214739a;
        this.f231756d = zgVar.f214740b;
        this.f231757e = zgVar.f214741c;
        gm1.f fVarD = um1.u.d(str);
        i8 i8VarCh = sn0.g0.ch(this.f231757e, this.f231756d);
        i8VarCh.C1(1);
        ((u1) ((i3) j1.s(i3.class))).Ka().vb(this.f231756d, i8VarCh, true);
        if (fVarD == null) {
            fVarD = um1.u.d(i8VarCh.j());
        }
        if (fVarD == null) {
            return true;
        }
        j1.n().f345592b.a(1045, this);
        j1.n().f345592b.g(new gm1.m0(fVarD.f254403b, this.f231757e, 17));
        return true;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var instanceof gm1.m0) {
            String str2 = ((gm1.m0) n1Var).f254469f;
            i8 i8VarCh = sn0.g0.ch(this.f231757e, this.f231756d);
            if (i16 == 0 && i17 == 0) {
                i8VarCh.C1(2);
            } else {
                i8VarCh.C1(5);
            }
            rn0.q qVarU = rn0.q.u(i8VarCh.j());
            gm1.f fVarD = um1.u.d(i8VarCh.j());
            fVarD.f254409h = str2;
            qVarU.S0 = um1.u.c(fVarD);
            qVarU.R0 = rn0.q.t(qVarU, null, null);
            i8VarCh.g1(rn0.q.t(qVarU, null, null));
            ((u1) ((i3) j1.s(i3.class))).Ka().vb(this.f231756d, i8VarCh, true);
            j1.n().f345592b.s(1045, this);
        }
    }
}
