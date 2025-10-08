package ti1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import nt0.w6;
import nt0.x7;
import wq4.rc4;
import wq4.rd4;
import wq4.uc4;
import wq4.xc4;

/* loaded from: classes7.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f364690d;

    public f(e eVar, com.tencent.mm.modelbase.n1 n1Var) {
        this.f364690d = n1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        List list = ((lv0.j) this.f364690d).f300839f;
        HashSet hashSet = new HashSet();
        try {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                s53.i0 i0Var = (s53.i0) it.next();
                if (i0Var.b() == 2) {
                    hashSet.add(yy0.j1.g(((uc4) new uc4().parseFrom(i0Var.a())).f411507d));
                } else if (i0Var.b() == 54) {
                    hashSet.add(((xc4) new xc4().parseFrom(i0Var.a())).f414205d);
                } else if (i0Var.b() == 60) {
                    hashSet.add(((rd4) new rd4().parseFrom(i0Var.a())).f408975d);
                } else if (i0Var.b() == 74) {
                    hashSet.add(((rc4) new rc4().parseFrom(i0Var.a())).f408955d.f406577d);
                }
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.BigBallContactAssemblerImpl", e16, "BaseProtoBuf parseFrom error!", new Object[0]);
        }
        Iterator it5 = hashSet.iterator();
        while (it5.hasNext()) {
            String str = (String) it5.next();
            if (!x8.K0(str)) {
                ((w6) x7.a()).a(str, null, null);
            }
        }
    }
}
