package c75;

import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes9.dex */
public final class k1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxRecyclerAdapter f20393d;

    public k1(WxRecyclerAdapter wxRecyclerAdapter) {
        this.f20393d = wxRecyclerAdapter;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WxRecyclerAdapter wxRecyclerAdapter = this.f20393d;
        b1 b1Var = wxRecyclerAdapter.F;
        if (b1Var != null) {
            b1Var.onScrollStateChanged(wxRecyclerAdapter.Y(), 7);
        }
    }
}
