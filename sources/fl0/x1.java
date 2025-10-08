package fl0;

import java.util.Comparator;

/* loaded from: classes11.dex */
public final class x1 implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f231238d;

    public x1(long j16) {
        this.f231238d = j16;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        v1 v1Var = (v1) ((oh5.l) obj).f319908e;
        long j16 = this.f231238d;
        return rh5.a.b(Float.valueOf(v1Var.a(j16)), Float.valueOf(((v1) ((oh5.l) obj2).f319908e).a(j16)));
    }
}
