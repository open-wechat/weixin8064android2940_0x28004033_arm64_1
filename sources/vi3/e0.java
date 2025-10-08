package vi3;

import android.os.Bundle;

/* loaded from: classes3.dex */
public final class e0 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f382509d;

    public e0(i0 i0Var) {
        this.f382509d = i0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        li3.b bVar = (li3.b) obj;
        int i16 = bVar.f298291a;
        i0 i0Var = this.f382509d;
        if (i16 == 1) {
            i0Var.f382559d.F3(9, new a0(i0Var));
            b0 b0Var = new b0(i0Var);
            li3.a aVar = i0Var.f382559d;
            aVar.F3(5, b0Var);
            aVar.F3(6, new c0(i0Var));
            aVar.F3(7, new d0(i0Var));
            return;
        }
        if (i16 != 2) {
            return;
        }
        oh5.f0 f0Var = null;
        Bundle bundle = bVar.f298292b;
        Integer numValueOf = bundle != null ? Integer.valueOf(bundle.getInt("PARAM_1_INT")) : null;
        if (numValueOf != null) {
            numValueOf.intValue();
            androidx.recyclerview.widget.c2 adapter = i0Var.a().getAdapter();
            if (!(adapter instanceof androidx.recyclerview.widget.c2)) {
                adapter = null;
            }
            if (adapter != null) {
                adapter.notifyItemChanged(numValueOf.intValue());
                f0Var = oh5.f0.f319900a;
            }
            if (f0Var != null) {
                return;
            }
        }
        androidx.recyclerview.widget.c2 adapter2 = i0Var.a().getAdapter();
        if (adapter2 != null) {
            adapter2.notifyDataSetChanged();
        }
    }
}
