package bv;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import java.util.Map;
import wq4.b4;
import wq4.v86;

/* loaded from: classes8.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.modelbase.p0 f18162d;

    /* renamed from: e */
    public final /* synthetic */ Map f18163e;

    public a(b bVar, com.tencent.mm.modelbase.p0 p0Var, Map map) {
        this.f18162d = p0Var;
        this.f18163e = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        b4 b4Var;
        v86 v86VarA;
        com.tencent.mm.modelbase.p0 p0Var = this.f18162d;
        if (p0Var == null || (b4Var = p0Var.f66635a) == null || b4Var.f395287h == null || x8.O((String) this.f18163e.get(".sysmsg.bizlivenotify.op_flag"), 1) != 1 || (v86VarA = nk1.a.a()) == null) {
            return;
        }
        LinkedList linkedList = v86VarA.f412341d;
        if (x8.L0(linkedList)) {
            return;
        }
        com.tencent.mm.pluginsdk.model.z.f179182a.q(linkedList);
    }
}
