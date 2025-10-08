package eo1;

import aw0.b3;
import aw0.t2;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import gb0.g1;
import gb0.i1;
import hb0.o0;
import hb0.p0;
import hb0.s0;
import hb0.v0;
import p53.t0;
import v55.w;

/* loaded from: classes3.dex */
public class m implements s0 {

    /* renamed from: d */
    public final /* synthetic */ n f222476d;

    public m(n nVar) {
        this.f222476d = nVar;
    }

    @Override // hb0.s0
    public void l(p0 p0Var) {
        String str = p0Var.f260401a;
        n nVar = this.f222476d;
        if (str.equals(nVar.f222478n.d())) {
            ((i1) ((v0) n0.c(v0.class))).getClass();
            String str2 = p0Var.f260401a;
            t2 t2VarG = b3.g(str2);
            if (t2VarG != null) {
                nVar.b(t2VarG.f9968e, t2VarG.f9969f);
                if (t2VarG.i()) {
                    t0 t0Var = (t0) n0.c(t0.class);
                    i8 i8Var = nVar.f222477m;
                    String strCb = ((y40.b) t0Var).cb(i8Var, w.f378991s, i8Var.I0(), false);
                    if (w6.k(strCb)) {
                        m2.j("MicroMsg.MsgFileWorker_Video", "notifyChanged notifyInfo:%s", str2);
                        nVar.j(t2VarG, strCb);
                        ((g1) ((o0) n0.c(o0.class))).getClass();
                        aw0.m2.ya().y(this);
                        return;
                    }
                    m2.e("MicroMsg.MsgFileWorker_Video", "video fullPath:%s isn't exist, return", strCb);
                    nVar.a();
                    ((g1) ((o0) n0.c(o0.class))).getClass();
                    aw0.m2.ya().y(this);
                }
            }
        }
    }
}
