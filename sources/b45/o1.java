package b45;

import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;

/* loaded from: classes7.dex */
public class o1 implements com.tencent.mm.modelimage.d0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p1 f12230a;

    public o1(p1 p1Var) {
        this.f12230a = p1Var;
    }

    @Override // com.tencent.mm.modelimage.d0
    public void a(int i16, int i17) {
        i8 i8VarCh;
        hb0.v0 v0Var = (hb0.v0) bv4.n0.c(hb0.v0.class);
        String str = this.f12230a.f12245f;
        ((gb0.i1) v0Var).getClass();
        aw0.t2 t2VarG = aw0.b3.g(str);
        t2VarG.p(111);
        t2VarG.U = 256;
        ((gb0.g1) ((hb0.o0) bv4.n0.c(hb0.o0.class))).getClass();
        aw0.m2.ya().A(t2VarG);
        if (i16 == 0 && i17 == 0 && (i8VarCh = sn0.g0.ch(t2VarG.h(), t2VarG.f9977n)) != null) {
            MsgRetransmitUI.V6(i8VarCh);
        }
    }
}
