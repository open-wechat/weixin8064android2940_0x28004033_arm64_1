package gs;

import com.tencent.mm.plugin.record.ui.RecordMsgDetailUI;
import com.tencent.mm.plugin.record.ui.RecordMsgDetailUI$$b;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import ph5.n0;
import wq4.s95;
import wq4.zk0;

/* loaded from: classes7.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ is.h f255567d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(is.h hVar, is.i iVar) {
        super(0);
        this.f255567d = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        RecordMsgDetailUI recordMsgDetailUI;
        s95 s95Var;
        LinkedList linkedList;
        oh5.g gVar = s.f255568m;
        Iterator it = n0.Q0((HashSet) ((oh5.n) s.f255568m).getValue()).iterator();
        while (it.hasNext()) {
            is.j jVar = (is.j) ((WeakReference) it.next()).get();
            if (jVar != null && (s95Var = (recordMsgDetailUI = ((RecordMsgDetailUI$$b) jVar).f146063a).f146058w) != null && (linkedList = s95Var.f409735f) != null) {
                Iterator it5 = linkedList.iterator();
                while (it5.hasNext()) {
                    zk0 zk0Var = (zk0) it5.next();
                    xn4.h hVar = this.f255567d.f272262c;
                    if (hVar.getString(hVar.f329097d + 3).equals(zk0Var.T)) {
                        com.tencent.mm.plugin.record.ui.g0 g0Var = recordMsgDetailUI.f146048o;
                        g0Var.f146172g.post(g0Var.f146185w);
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
