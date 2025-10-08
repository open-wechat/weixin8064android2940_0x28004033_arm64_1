package qi5;

import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import jk5.c0;
import kk5.d3;
import ti5.f0;
import ti5.g0;
import ti5.n0;
import ti5.t0;
import ti5.x1;
import wi5.p1;
import wi5.y0;

/* loaded from: classes14.dex */
public abstract class y {

    /* renamed from: a, reason: collision with root package name */
    public static final y0 f337572a;

    static {
        mk5.m mVar = mk5.m.f305744a;
        wi5.y yVar = new wi5.y(mk5.m.f305745b, x.f337561f);
        ti5.h hVar = ti5.h.f364885e;
        sj5.g gVarF = x.f337562g.f();
        x1 x1Var = x1.f364928a;
        c0 c0Var = jk5.u.f280825e;
        y0 y0Var = new y0(yVar, hVar, false, false, gVarF, x1Var, c0Var);
        y0Var.f392454p = t0.f364912h;
        g0 g0Var = f0.f364869e;
        if (g0Var == null) {
            y0.i0(9);
            throw null;
        }
        y0Var.f392455q = g0Var;
        List listC = ph5.b0.c(p1.x0(y0Var, ui5.i.f373303a, false, d3.f291135g, sj5.g.k(ExifInterface.GPS_DIRECTION_TRUE), 0, c0Var));
        if (y0Var.f392457s != null) {
            throw new IllegalStateException("Type parameters are already set for " + y0Var.getName());
        }
        ArrayList arrayList = new ArrayList(listC);
        y0Var.f392457s = arrayList;
        y0Var.f392456r = new kk5.q(y0Var, arrayList, y0Var.f392458t, y0Var.f392459u);
        Set setEmptySet = Collections.emptySet();
        if (setEmptySet == null) {
            y0.i0(13);
            throw null;
        }
        Iterator it = setEmptySet.iterator();
        while (it.hasNext()) {
            ((wi5.r) ((n0) it.next())).C0(y0Var.k());
        }
        f337572a = y0Var;
    }
}
