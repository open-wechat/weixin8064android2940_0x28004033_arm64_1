package c75;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class f0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ j0 f20350d;

    /* renamed from: e */
    public final /* synthetic */ int f20351e;

    /* renamed from: f */
    public final /* synthetic */ n0 f20352f;

    /* renamed from: g */
    public final /* synthetic */ int f20353g;

    /* renamed from: h */
    public final /* synthetic */ Object f20354h;

    public f0(j0 j0Var, int i16, n0 n0Var, int i17, Object obj) {
        this.f20350d = j0Var;
        this.f20351e = i16;
        this.f20352f = n0Var;
        this.f20353g = i17;
        this.f20354h = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j0 j0Var = this.f20350d;
        int i16 = this.f20351e;
        boolean zH = j0Var.h(i16);
        n0 n0Var = this.f20352f;
        if (zH) {
            n0Var.notifyItemRangeChanged(this.f20353g, i16, this.f20354h);
            return;
        }
        m2.e("RecyclerViewAdapterEx", "[onItemRangeChanged] preItemCount=" + i16 + " but now itemCount is " + n0Var.getItemCount(), null);
    }
}
