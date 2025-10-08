package c75;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e2;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes9.dex */
public final class i1 extends e2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f20379a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WxRecyclerAdapter f20380b;

    public i1(RecyclerView recyclerView, WxRecyclerAdapter wxRecyclerAdapter) {
        this.f20379a = recyclerView;
        this.f20380b = wxRecyclerAdapter;
    }

    @Override // androidx.recyclerview.widget.e2
    public void b() {
        h();
    }

    @Override // androidx.recyclerview.widget.e2
    public void d(int i16, int i17, Object obj) {
        h();
    }

    @Override // androidx.recyclerview.widget.e2
    public void e(int i16, int i17) {
        h();
    }

    @Override // androidx.recyclerview.widget.e2
    public void f(int i16, int i17, int i18) {
        h();
    }

    @Override // androidx.recyclerview.widget.e2
    public void g(int i16, int i17) {
        h();
    }

    public final void h() {
        WxRecyclerAdapter wxRecyclerAdapter = this.f20380b;
        RecyclerView recyclerView = this.f20379a;
        recyclerView.post(new h1(wxRecyclerAdapter, recyclerView));
    }
}
