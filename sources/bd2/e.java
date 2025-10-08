package bd2;

import androidx.recyclerview.widget.RecyclerView;
import c75.w0;
import c75.y0;

/* loaded from: classes3.dex */
public final class e implements y0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f14467a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f14468b;

    public e(j jVar, q qVar) {
        this.f14467a = jVar;
        this.f14468b = qVar;
    }

    @Override // c75.y0
    public void a(RecyclerView recyclerView, w0 data) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(data, "data");
        ah0.v.V(new d(recyclerView, this.f14467a, this.f14468b));
    }
}
