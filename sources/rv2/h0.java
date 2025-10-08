package rv2;

/* loaded from: classes6.dex */
public class h0 extends androidx.recyclerview.widget.t0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n0 f349829b;

    public h0(n0 n0Var) {
        this.f349829b = n0Var;
    }

    @Override // androidx.recyclerview.widget.t0
    public int c(int i16) {
        int itemViewType = this.f349829b.X1.getItemViewType(i16);
        return (itemViewType == Integer.MAX_VALUE || itemViewType == 2147483646 || itemViewType == 1 || itemViewType == 2) ? 2 : 1;
    }
}
