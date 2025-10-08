package m22;

import com.tencent.mm.plugin.finder.profile.FlowLayoutManager;

/* loaded from: classes2.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f302051d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FlowLayoutManager f302052e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f302053f;

    public f(h hVar, FlowLayoutManager flowLayoutManager, boolean z16) {
        this.f302051d = hVar;
        this.f302052e = flowLayoutManager;
        this.f302053f = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = this.f302052e.f116380m;
        h hVar = this.f302051d;
        hVar.setFoldHeight(i16);
        if (this.f302053f) {
            hVar.c(0, hVar.f302062n, 0.0f, 1.0f);
        } else {
            hVar.c(hVar.f302062n, 0, 1.0f, 0.0f);
        }
    }
}
