package o35;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes12.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f316399d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(o oVar) {
        super(0);
        this.f316399d = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        RecyclerView recyclerView = this.f316399d.f316410h;
        if (recyclerView != null) {
            return x.a(recyclerView);
        }
        kotlin.jvm.internal.o.o("recyclerView");
        throw null;
    }
}
