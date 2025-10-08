package ri5;

import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kk5.d3;
import kk5.z0;
import ph5.d0;
import ph5.n0;
import ph5.p0;
import ph5.u0;
import ph5.v0;
import ti5.e2;
import ti5.f0;
import ti5.r1;
import ti5.t0;
import ti5.x1;
import wi5.s1;

/* loaded from: classes14.dex */
public final class g {
    public g(kotlin.jvm.internal.i iVar) {
    }

    public final h a(c functionClass, boolean z16) {
        String lowerCase;
        kotlin.jvm.internal.o.g(functionClass, "functionClass");
        h hVar = new h(functionClass, null, ti5.c.DECLARATION, z16);
        r1 r1VarO = functionClass.O();
        p0 p0Var = p0.f327427d;
        ArrayList arrayList = new ArrayList();
        List list = functionClass.f346424q;
        for (Object obj : list) {
            if (!(((e2) obj).r() == d3.f291135g)) {
                break;
            }
            arrayList.add(obj);
        }
        Iterable iterableW0 = n0.W0(arrayList);
        ArrayList arrayList2 = new ArrayList(d0.q(iterableW0, 10));
        Iterator it = ((v0) iterableW0).iterator();
        while (it.hasNext()) {
            u0 u0Var = (u0) it.next();
            int i16 = u0Var.f327446a;
            e2 e2Var = (e2) u0Var.f327447b;
            String strH = e2Var.getName().h();
            kotlin.jvm.internal.o.f(strH, "asString(...)");
            if (kotlin.jvm.internal.o.b(strH, ExifInterface.GPS_DIRECTION_TRUE)) {
                lowerCase = "instance";
            } else if (kotlin.jvm.internal.o.b(strH, ExifInterface.LONGITUDE_EAST)) {
                lowerCase = "receiver";
            } else {
                lowerCase = strH.toLowerCase(Locale.ROOT);
                kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
            }
            int i17 = ui5.k.Z0;
            ui5.k kVar = ui5.i.f373303a;
            sj5.g gVarK = sj5.g.k(lowerCase);
            z0 z0VarK = e2Var.k();
            kotlin.jvm.internal.o.f(z0VarK, "getDefaultType(...)");
            ArrayList arrayList3 = arrayList2;
            arrayList3.add(new s1(hVar, null, i16, kVar, gVarK, z0VarK, false, false, false, null, x1.f364928a));
            arrayList2 = arrayList3;
        }
        hVar.x0(null, r1VarO, p0Var, p0Var, arrayList2, ((e2) n0.g0(list)).k(), t0.f364912h, f0.f364869e);
        hVar.D = true;
        return hVar;
    }
}
