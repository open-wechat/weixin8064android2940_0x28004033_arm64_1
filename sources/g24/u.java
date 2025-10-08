package g24;

import androidx.recyclerview.widget.o1;
import java.util.List;

/* loaded from: classes4.dex */
public final class u implements o1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f235287a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f235288b;

    public u(w wVar, List list) {
        this.f235287a = wVar;
        this.f235288b = list;
    }

    @Override // androidx.recyclerview.widget.o1
    public void a(int i16, int i17, Object obj) {
        w wVar = this.f235287a;
        String str = wVar.f235292e;
        wVar.f235291d.clear();
        wVar.f235291d.addAll(this.f235288b);
        wVar.notifyItemRangeChanged(i16, i17);
    }

    @Override // androidx.recyclerview.widget.o1
    public void b(int i16, int i17) {
        w wVar = this.f235287a;
        String str = wVar.f235292e;
        wVar.f235291d.clear();
        wVar.f235291d.addAll(this.f235288b);
        wVar.notifyItemRangeInserted(i16, i17);
    }

    @Override // androidx.recyclerview.widget.o1
    public void c(int i16, int i17) {
        w wVar = this.f235287a;
        String str = wVar.f235292e;
        wVar.f235291d.clear();
        wVar.f235291d.addAll(this.f235288b);
        wVar.notifyItemRangeRemoved(i16, i17);
    }

    @Override // androidx.recyclerview.widget.o1
    public void d(int i16, int i17) {
        String str = this.f235287a.f235292e;
    }
}
