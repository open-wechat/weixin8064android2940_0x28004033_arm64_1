package bw0;

import aw0.y2;
import aw0.z2;
import java.util.HashMap;
import java.util.Iterator;
import rg0.e2;

/* loaded from: classes7.dex */
public class k implements e2 {

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f18568d = new HashMap();

    public k() {
        Iterator it = z2.f10046a.iterator();
        while (it.hasNext()) {
            y2 y2Var = (y2) it.next();
            this.f18568d.put(Integer.valueOf(y2Var.f10039a.hashCode()), new i(this, y2Var));
        }
        this.f18568d.put(-1315830156, new j(this));
    }

    @Override // rg0.e2
    public HashMap p5() {
        return this.f18568d;
    }
}
