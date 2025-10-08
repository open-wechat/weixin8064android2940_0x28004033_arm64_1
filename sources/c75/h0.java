package c75;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class h0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ j0 f20368d;

    /* renamed from: e */
    public final /* synthetic */ int f20369e;

    /* renamed from: f */
    public final /* synthetic */ n0 f20370f;

    /* renamed from: g */
    public final /* synthetic */ int f20371g;

    /* renamed from: h */
    public final /* synthetic */ int f20372h;

    public h0(j0 j0Var, int i16, n0 n0Var, int i17, int i18) {
        this.f20368d = j0Var;
        this.f20369e = i16;
        this.f20370f = n0Var;
        this.f20371g = i17;
        this.f20372h = i18;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j0 j0Var = this.f20368d;
        int i16 = this.f20369e;
        boolean zH = j0Var.h(i16);
        n0 n0Var = this.f20370f;
        if (zH) {
            n0Var.notifyItemMoved(this.f20371g, this.f20372h);
            return;
        }
        m2.e("RecyclerViewAdapterEx", "[onItemRangeMoved] preItemCount=" + i16 + " but now itemCount is " + n0Var.getItemCount(), null);
    }
}
