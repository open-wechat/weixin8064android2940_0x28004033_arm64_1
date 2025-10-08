package q25;

import java.util.Comparator;
import java.util.HashMap;
import kotlin.jvm.internal.h0;
import wk5.n0;
import wk5.p0;

/* loaded from: classes.dex */
public final class c implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f332739d;

    public c(h0 h0Var) {
        this.f332739d = h0Var;
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        String str = (String) obj;
        String str2 = (String) obj2;
        h0 h0Var = this.f332739d;
        String str3 = (String) ((HashMap) h0Var.f292782d).get(str);
        String str4 = (String) ((HashMap) h0Var.f292782d).get(str2);
        if (!(str3 == null || n0.K(str3))) {
            str = str3;
        }
        kotlin.jvm.internal.o.d(str);
        char cU0 = p0.u0(str);
        if (!(str4 == null || n0.K(str4))) {
            str2 = str4;
        }
        kotlin.jvm.internal.o.d(str2);
        return kotlin.jvm.internal.o.i(cU0, p0.u0(str2));
    }
}
