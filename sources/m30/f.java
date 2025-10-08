package m30;

import com.tencent.mm.modelimage.m0;
import com.tencent.mm.modelimage.n0;
import java.util.HashMap;
import java.util.Iterator;
import rg0.e2;

/* loaded from: classes7.dex */
public class f implements e2 {

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f302115d = new HashMap();

    public f() {
        Iterator it = n0.f66995a.iterator();
        while (it.hasNext()) {
            m0 m0Var = (m0) it.next();
            this.f302115d.put(Integer.valueOf(m0Var.f66984a.hashCode()), new e(this, m0Var));
        }
    }

    @Override // rg0.e2
    public HashMap p5() {
        return this.f302115d;
    }
}
