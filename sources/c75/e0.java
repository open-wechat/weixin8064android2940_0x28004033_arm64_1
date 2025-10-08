package c75;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class e0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ j0 f20339d;

    /* renamed from: e */
    public final /* synthetic */ int f20340e;

    /* renamed from: f */
    public final /* synthetic */ n0 f20341f;

    /* renamed from: g */
    public final /* synthetic */ int f20342g;

    public e0(j0 j0Var, int i16, n0 n0Var, int i17) {
        this.f20339d = j0Var;
        this.f20340e = i16;
        this.f20341f = n0Var;
        this.f20342g = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j0 j0Var = this.f20339d;
        int i16 = this.f20340e;
        boolean zH = j0Var.h(i16);
        n0 n0Var = this.f20341f;
        if (zH) {
            n0Var.notifyItemChanged(this.f20342g, Integer.valueOf(i16));
            return;
        }
        m2.e("RecyclerViewAdapterEx", "[onItemRangeChanged] preItemCount=" + i16 + " but now itemCount is " + n0Var.getItemCount(), null);
    }
}
