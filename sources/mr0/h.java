package mr0;

import com.tencent.maas.moviecomposing.segments.GeographicInfo;
import com.tencent.mm.modelgeo.Addr;
import wq4.a72;

/* loaded from: classes.dex */
public abstract class h {
    public static final a72 a(Addr addr) {
        kotlin.jvm.internal.o.g(addr, "<this>");
        a72 a72Var = new a72();
        a72Var.set(7, addr.f66775f);
        a72Var.set(9, addr.f66774e);
        a72Var.set(2, addr.f66776g);
        a72Var.set(8, addr.f66778i);
        a72Var.set(3, addr.c());
        a72Var.set(4, addr.f66773d);
        return a72Var;
    }

    public static final GeographicInfo b(a72 a72Var) {
        return a72Var == null ? new GeographicInfo("", "", "", "", "\u7f16\u8f91\u5730\u70b9", "") : new GeographicInfo(a72Var.getString(7), a72Var.getString(9), a72Var.getString(2), a72Var.getString(8), a72Var.getString(3), a72Var.getString(4));
    }
}
