package j1;

import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* loaded from: classes12.dex */
public final class e2 implements Iterable, ei5.a {

    /* renamed from: d */
    public final /* synthetic */ f2 f275596d;

    /* renamed from: e */
    public final /* synthetic */ int f275597e;

    public e2(f2 f2Var, int i16) {
        this.f275596d = f2Var;
        this.f275597e = i16;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        f2 f2Var = this.f275596d;
        j4 j4Var = f2Var.f275602d;
        if (j4Var.f275685m != f2Var.f275605g) {
            throw new ConcurrentModificationException();
        }
        int i16 = this.f275597e;
        return new f2(j4Var, i16 + 1, i16 + k4.b(j4Var.f275679d, i16));
    }
}
