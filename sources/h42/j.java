package h42;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class j implements RecyclerView.a {

    /* renamed from: d */
    public boolean f258930d = true;

    /* renamed from: e */
    public final /* synthetic */ RecyclerView f258931e;

    /* renamed from: f */
    public final /* synthetic */ n f258932f;

    public j(RecyclerView recyclerView, n nVar) {
        this.f258931e = recyclerView;
        this.f258932f = nVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public void V1(View view) {
        kotlin.jvm.internal.o.g(view, "view");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public void h2(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        if (this.f258930d) {
            this.f258930d = false;
            n nVar = this.f258932f;
            RecyclerView recyclerView = this.f258931e;
            recyclerView.post(new i(nVar, recyclerView));
        }
    }
}
