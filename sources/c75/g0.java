package c75;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class g0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ j0 f20360d;

    /* renamed from: e */
    public final /* synthetic */ int f20361e;

    /* renamed from: f */
    public final /* synthetic */ n0 f20362f;

    /* renamed from: g */
    public final /* synthetic */ int f20363g;

    public g0(j0 j0Var, int i16, n0 n0Var, int i17) {
        this.f20360d = j0Var;
        this.f20361e = i16;
        this.f20362f = n0Var;
        this.f20363g = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j0 j0Var = this.f20360d;
        int i16 = this.f20361e;
        boolean zH = j0Var.h(i16);
        n0 n0Var = this.f20362f;
        if (zH) {
            n0Var.notifyItemRangeInserted(this.f20363g, i16);
            return;
        }
        m2.e("RecyclerViewAdapterEx", "[onItemRangeInserted] preItemCount=" + i16 + " but now itemCount is " + n0Var.getItemCount(), null);
    }
}
