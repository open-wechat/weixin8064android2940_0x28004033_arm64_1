package ol4;

import java.util.HashMap;
import tl4.n0;
import vz1.d2;
import wq4.s95;
import wq4.tl0;

/* loaded from: classes13.dex */
public class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f320601d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d2 f320602e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v f320603f;

    public u(v vVar, t tVar, d2 d2Var) {
        this.f320603f = vVar;
        this.f320601d = tVar;
        this.f320602e = d2Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        int i16 = this.f320601d.f320589a;
        v vVar = this.f320603f;
        if (i16 == 10) {
            d2 d2Var = this.f320602e;
            tl0 tl0Var = d2Var == null ? new tl0() : d2Var.field_favProto;
            d2 d2Var2 = new d2();
            d2Var2.field_localId = vVar.f320608x;
            d2Var2.field_favProto = tl0Var;
            vVar.f320565o = tl0Var;
            vVar.f320558e = d2Var2;
        }
        HashMap map = v.M;
        if (map.containsKey(vVar.f320605u)) {
            pl4.m mVar = (pl4.m) map.get(vVar.f320605u);
            vVar.f320557d = mVar;
            mVar.f328378d = vVar.f320607w.longValue();
        } else {
            pl4.m mVar2 = new pl4.m();
            vVar.f320557d = mVar2;
            mVar2.f328378d = vVar.f320607w.longValue();
            vVar.f320557d.getClass();
            s95 s95Var = vVar.C;
            if (s95Var != null && s95Var.f409735f != null) {
                if (s95Var.f409737h != null) {
                    vVar.f320557d.getClass();
                    pl4.m mVar3 = vVar.f320557d;
                    String str = vVar.C.f409737h.f404199d;
                    mVar3.getClass();
                    vVar.f320557d.f328379e = vVar.C.f409738i;
                }
                pl4.m mVar4 = vVar.f320557d;
                mVar4.f328375a = vVar.C.f409735f;
                map.put(vVar.f320605u, mVar4);
            }
        }
        vVar.b(vVar.f320557d.f328375a, true, 4);
        if (n0.f365664v != null) {
            n0.e(true);
        }
    }

    public String toString() {
        return super.toString() + "|dealWNoteInfo";
    }
}
