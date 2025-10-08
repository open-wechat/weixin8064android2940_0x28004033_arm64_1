package c75;

import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes9.dex */
public final class c1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxRecyclerAdapter f20329d;

    public c1(WxRecyclerAdapter wxRecyclerAdapter) {
        this.f20329d = wxRecyclerAdapter;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WxRecyclerAdapter wxRecyclerAdapter = this.f20329d;
        wxRecyclerAdapter.u0(wxRecyclerAdapter.Y());
    }
}
