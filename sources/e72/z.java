package e72;

import java.util.Comparator;

/* loaded from: classes3.dex */
public final class z implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f219558d;

    public z(d0 d0Var) {
        this.f219558d = d0Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        d0 d0Var = this.f219558d;
        Integer numValueOf = Integer.valueOf(d0Var.f219522n.indexOf(Integer.valueOf(((o) obj).type())));
        if (!(numValueOf.intValue() >= 0)) {
            numValueOf = null;
        }
        Integer numValueOf2 = Integer.valueOf(numValueOf != null ? numValueOf.intValue() : Integer.MAX_VALUE);
        Integer numValueOf3 = Integer.valueOf(d0Var.f219522n.indexOf(Integer.valueOf(((o) obj2).type())));
        Integer num = numValueOf3.intValue() >= 0 ? numValueOf3 : null;
        return rh5.a.b(numValueOf2, Integer.valueOf(num != null ? num.intValue() : Integer.MAX_VALUE));
    }
}
