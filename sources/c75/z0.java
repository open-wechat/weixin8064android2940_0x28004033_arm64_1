package c75;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes2.dex */
public final class z0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxRecyclerAdapter f20475d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f20476e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f20477f;

    public z0(WxRecyclerAdapter wxRecyclerAdapter, RecyclerView recyclerView, kotlin.jvm.internal.h0 h0Var) {
        this.f20475d = wxRecyclerAdapter;
        this.f20476e = recyclerView;
        this.f20477f = h0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y0 y0Var = this.f20475d.E;
        if (y0Var != null) {
            y0Var.a(this.f20476e, (w0) this.f20477f.f292782d);
        }
    }
}
