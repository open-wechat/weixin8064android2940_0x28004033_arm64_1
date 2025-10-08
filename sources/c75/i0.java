package c75;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f20375d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f20376e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n0 f20377f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f20378g;

    public i0(j0 j0Var, int i16, n0 n0Var, int i17) {
        this.f20375d = j0Var;
        this.f20376e = i16;
        this.f20377f = n0Var;
        this.f20378g = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j0 j0Var = this.f20375d;
        int i16 = this.f20376e;
        boolean zH = j0Var.h(i16);
        n0 n0Var = this.f20377f;
        if (zH) {
            n0Var.notifyItemRangeRemoved(this.f20378g, i16);
            return;
        }
        m2.e("RecyclerViewAdapterEx", "[notifyItemRangeRemoved] preItemCount=" + i16 + " but now itemCount is " + n0Var.getItemCount(), null);
    }
}
