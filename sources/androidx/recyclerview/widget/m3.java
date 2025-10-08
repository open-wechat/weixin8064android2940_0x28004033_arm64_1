package androidx.recyclerview.widget;

/* loaded from: classes13.dex */
public class m3 extends t2 {

    /* renamed from: d, reason: collision with root package name */
    public boolean f7833d = false;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o3 f7834e;

    public m3(o3 o3Var) {
        this.f7834e = o3Var;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        if (i16 == 0 && this.f7833d) {
            this.f7833d = false;
            this.f7834e.h();
        }
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        if (i16 == 0 && i17 == 0) {
            return;
        }
        this.f7833d = true;
    }
}
