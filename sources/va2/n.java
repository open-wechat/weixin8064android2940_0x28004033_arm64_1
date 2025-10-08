package va2;

import androidx.recyclerview.widget.o1;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class n implements o1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f380591a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f380592b;

    public n(p pVar, ArrayList arrayList) {
        this.f380591a = pVar;
        this.f380592b = arrayList;
    }

    @Override // androidx.recyclerview.widget.o1
    public void a(int i16, int i17, Object obj) {
        p pVar = this.f380591a;
        pVar.f380602h.clear();
        pVar.f380602h.addAll(this.f380592b);
        pVar.f380603i.notifyItemRangeChanged(i16, i17);
    }

    @Override // androidx.recyclerview.widget.o1
    public void b(int i16, int i17) {
        p pVar = this.f380591a;
        pVar.f380602h.clear();
        pVar.f380602h.addAll(this.f380592b);
        pVar.f380603i.notifyItemRangeInserted(i16, i17);
    }

    @Override // androidx.recyclerview.widget.o1
    public void c(int i16, int i17) {
        p pVar = this.f380591a;
        pVar.f380602h.clear();
        pVar.f380602h.addAll(this.f380592b);
        pVar.f380603i.notifyItemRangeRemoved(i16, i17);
    }

    @Override // androidx.recyclerview.widget.o1
    public void d(int i16, int i17) {
    }
}
