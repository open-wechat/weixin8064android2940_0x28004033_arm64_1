package ol4;

import java.util.HashMap;
import tl4.n0;
import vz1.d2;
import wq4.tl0;

/* loaded from: classes13.dex */
public class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tl0 f320576d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f320577e;

    public n(o oVar, tl0 tl0Var) {
        this.f320577e = oVar;
        this.f320576d = tl0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        o oVar = this.f320577e;
        tl0 tl0Var = this.f320576d;
        if (tl0Var != null) {
            d2 d2Var = new d2();
            d2Var.field_localId = oVar.f320579u;
            d2Var.field_favProto = tl0Var;
            oVar.f320565o = tl0Var;
            oVar.f320558e = d2Var;
            oVar.f320583y = d2Var;
        }
        HashMap map = o.N;
        if (map.containsKey(oVar.f320583y)) {
            oVar.f320557d = (pl4.m) map.get(oVar.f320583y);
        } else {
            o.q(oVar);
        }
        oVar.b(oVar.f320557d.f328375a, true, 2);
        if (n0.f365664v != null) {
            n0.e(true);
        }
    }

    public String toString() {
        return super.toString() + "|dealWNoteInfo";
    }
}
