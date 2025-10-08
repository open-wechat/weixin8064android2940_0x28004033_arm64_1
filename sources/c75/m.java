package c75;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class m extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f20401a;

    public m(RecyclerView recyclerView) {
        this.f20401a = recyclerView;
    }

    @Override // s65.n0
    public long getExposedId(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        return this.f20401a.hashCode();
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
    }
}
