package g24;

import androidx.recyclerview.widget.o1;
import java.util.List;

/* loaded from: classes4.dex */
public final class d0 implements o1 {

    /* renamed from: a */
    public final /* synthetic */ f0 f235248a;

    /* renamed from: b */
    public final /* synthetic */ List f235249b;

    public d0(f0 f0Var, List list) {
        this.f235248a = f0Var;
        this.f235249b = list;
    }

    @Override // androidx.recyclerview.widget.o1
    public void a(int i16, int i17, Object obj) {
        f0 f0Var = this.f235248a;
        String str = f0Var.f235257e;
        f0Var.f235256d.clear();
        f0Var.f235256d.addAll(this.f235249b);
        f0Var.notifyItemRangeChanged(i16, i17);
    }

    @Override // androidx.recyclerview.widget.o1
    public void b(int i16, int i17) {
        f0 f0Var = this.f235248a;
        String str = f0Var.f235257e;
        f0Var.f235256d.clear();
        f0Var.f235256d.addAll(this.f235249b);
        f0Var.notifyItemRangeInserted(i16, i17);
    }

    @Override // androidx.recyclerview.widget.o1
    public void c(int i16, int i17) {
        f0 f0Var = this.f235248a;
        String str = f0Var.f235257e;
        f0Var.f235256d.clear();
        f0Var.f235256d.addAll(this.f235249b);
        f0Var.notifyItemRangeRemoved(i16, i17);
    }

    @Override // androidx.recyclerview.widget.o1
    public void d(int i16, int i17) {
        String str = this.f235248a.f235257e;
    }
}
