package ol4;

import com.tencent.mm.autogen.events.NotifyWNNoteOperationEvent;
import java.util.HashMap;
import tl4.n0;
import vz1.d2;
import wq4.tl0;

/* loaded from: classes13.dex */
public class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ NotifyWNNoteOperationEvent f320574d;

    /* renamed from: e */
    public final /* synthetic */ o f320575e;

    public m(o oVar, NotifyWNNoteOperationEvent notifyWNNoteOperationEvent) {
        this.f320575e = oVar;
        this.f320574d = notifyWNNoteOperationEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        d2 d2Var = new d2();
        o oVar = this.f320575e;
        d2Var.field_localId = oVar.f320579u;
        tl0 tl0Var = this.f320574d.f51900g.field_favProto;
        d2Var.field_favProto = tl0Var;
        oVar.f320565o = tl0Var;
        oVar.f320558e = d2Var;
        oVar.f320583y = d2Var;
        HashMap map = o.N;
        if (map.containsKey(d2Var)) {
            oVar.f320557d = (pl4.m) map.get(oVar.f320583y);
        } else {
            o.q(oVar);
        }
        oVar.b(oVar.f320557d.f328375a, true, 5);
        if (n0.f365664v != null) {
            n0.e(true);
        }
    }

    public String toString() {
        return super.toString() + "|dealWNoteInfo";
    }
}
