package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class l2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n2 f126971d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(n2 n2Var) {
        super(0);
        this.f126971d = n2Var;
    }

    @Override // di5.a
    public Object invoke() {
        n2 n2Var = this.f126971d;
        AppCompatActivity activity = n2Var.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        yq yqVar = (yq) d05.z.f207384a.a(activity).e(yq.class);
        boolean z16 = true;
        if (yqVar != null) {
            n2Var.D3(yqVar.f128411d.f(), true);
        } else {
            RecyclerView recyclerViewE3 = n2Var.E3();
            if (recyclerViewE3 != null) {
                RecyclerView.LayoutManager layoutManager = recyclerViewE3.getLayoutManager();
                LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                if (linearLayoutManager != null) {
                    androidx.recyclerview.widget.h3 h3VarO0 = recyclerViewE3.o0(linearLayoutManager.w());
                    c75.s0 s0Var = h3VarO0 instanceof c75.s0 ? (c75.s0) h3VarO0 : null;
                    if (s0Var != null) {
                        Object obj = s0Var.f20435i;
                        sf2.j5 j5Var = obj instanceof sf2.j5 ? (sf2.j5) obj : null;
                        if (j5Var != null && j5Var.h() == 9) {
                            tw4.u7.makeText(recyclerViewE3.getContext(), n2Var.F3() ? R.string.nfr : R.string.cvu, 0).show();
                        } else {
                            Object obj2 = s0Var.f20435i;
                            sf2.j5 j5Var2 = obj2 instanceof sf2.j5 ? (sf2.j5) obj2 : null;
                            if (j5Var2 != null && j5Var2.h() == 15) {
                                tw4.u7.makeText(recyclerViewE3.getContext(), n2Var.F3() ? R.string.f47295ng4 : R.string.cwj, 0).show();
                            } else {
                                n2Var.D3(s0Var, true);
                            }
                        }
                        z16 = false;
                    }
                }
            }
        }
        return Boolean.valueOf(z16);
    }
}
