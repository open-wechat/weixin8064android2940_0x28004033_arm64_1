package pa0;

import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import pp2.x8;
import vj.f9;
import wq4.kr2;
import wq4.lk2;

/* loaded from: classes9.dex */
public final class x3 implements x8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a4 f326106a;

    public x3(a4 a4Var) {
        this.f326106a = a4Var;
    }

    @Override // pp2.x8
    public boolean a(lk2 ctrInfo) {
        kotlin.jvm.internal.o.g(ctrInfo, "ctrInfo");
        int i16 = ctrInfo.f404135e;
        if (i16 < 600000 || i16 >= 699999) {
            return false;
        }
        LinkedList<kr2> show_infos = ctrInfo.f404137g;
        kotlin.jvm.internal.o.f(show_infos, "show_infos");
        for (kr2 kr2Var : show_infos) {
            f9 f9Var = (f9) bv4.n0.c(f9.class);
            String str = kr2Var.f403377i;
            ((a4) f9Var).getClass();
            Map map = w84.c.f389854b;
            if (str == null) {
                str = "";
            }
            ((ConcurrentHashMap) map).remove(str);
            this.f326106a.getClass();
            if (w84.c.f389853a.c(kr2Var.f403377i)) {
                w84.c.d("red_dot_received", w84.c.b(ctrInfo, kr2Var, null, 4, null));
            }
        }
        return false;
    }
}
