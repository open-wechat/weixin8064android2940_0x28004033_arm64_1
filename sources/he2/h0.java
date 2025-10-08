package he2;

import java.util.Comparator;
import qb2.fd;

/* loaded from: classes3.dex */
public final class h0 implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f260817d;

    public h0(o0 o0Var) {
        this.f260817d = o0Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        o0 o0Var = this.f260817d;
        return rh5.a.b(Integer.valueOf(o0.a(o0Var, (fd) obj)), Integer.valueOf(o0.a(o0Var, (fd) obj2)));
    }
}
