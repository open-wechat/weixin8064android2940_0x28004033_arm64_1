package dg3;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.LinkedList;
import tw4.u7;
import wq4.jr3;
import wq4.t05;

/* loaded from: classes3.dex */
public final class x implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z f211198a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t05 f211199b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f211200c;

    public x(z zVar, t05 t05Var, int i16) {
        this.f211198a = zVar;
        this.f211199b = t05Var;
        this.f211200c = i16;
    }

    @Override // a65.a
    public Object call(Object obj) {
        c2 adapter;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        z zVar = this.f211198a;
        if (zVar.getActivity().isFinishing()) {
            m2.j("NewBizInfoAuthScopeUIC", "activity.isFinishing", null);
        } else {
            r3 r3Var = zVar.f211205g;
            if (r3Var != null) {
                r3Var.dismiss();
                zVar.f211205g = null;
            }
            m2.j("NewBizInfoAuthScopeUIC", "mode: cgi result: " + fVar.f66520a + ", " + fVar.f66521b, null);
            if (fVar.f66520a == 0 && fVar.f66521b == 0) {
                u7.h(zVar.getActivity(), zVar.getActivity().getResources().getString(R.string.f46917bc0));
                jr3 jr3Var = cg3.o.f23687m;
                if (jr3Var != null) {
                    LinkedList<t05> privacy_scope_item_list = jr3Var.f402648f;
                    kotlin.jvm.internal.o.f(privacy_scope_item_list, "privacy_scope_item_list");
                    for (t05 t05Var : privacy_scope_item_list) {
                        if (kotlin.jvm.internal.o.b(t05Var.f410361d, this.f211199b.f410361d)) {
                            t05Var.f410363f = this.f211200c;
                        }
                    }
                    RecyclerView recyclerViewB3 = zVar.B3();
                    if (recyclerViewB3 != null && (adapter = recyclerViewB3.getAdapter()) != null) {
                        adapter.notifyDataSetChanged();
                    }
                }
            } else {
                u7.g(zVar.getContext(), zVar.getContext().getResources().getString(R.string.bc_));
            }
        }
        return oh5.f0.f319900a;
    }
}
