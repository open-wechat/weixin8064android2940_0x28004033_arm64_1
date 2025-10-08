package androidx.preference;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.j3;

/* loaded from: classes12.dex */
public class e0 extends j3 {

    /* renamed from: g */
    public final RecyclerView f7484g;

    /* renamed from: h */
    public final g4.c f7485h;

    /* renamed from: i */
    public final g4.c f7486i;

    public e0(RecyclerView recyclerView) {
        super(recyclerView);
        this.f7485h = this.f7798f;
        this.f7486i = new d0(this);
        this.f7484g = recyclerView;
    }

    @Override // androidx.recyclerview.widget.j3
    public g4.c b() {
        return this.f7486i;
    }
}
