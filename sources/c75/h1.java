package c75;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes9.dex */
public final class h1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxRecyclerAdapter f20373d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f20374e;

    public h1(WxRecyclerAdapter wxRecyclerAdapter, RecyclerView recyclerView) {
        this.f20373d = wxRecyclerAdapter;
        this.f20374e = recyclerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b1 b1Var = this.f20373d.F;
        if (b1Var != null) {
            b1Var.onScrollStateChanged(this.f20374e, 8);
        }
    }
}
