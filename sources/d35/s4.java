package d35;

import android.content.Intent;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class s4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v4 f207966d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s4(v4 v4Var) {
        super(1);
        this.f207966d = v4Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ft4.e eVar;
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        v4 v4Var = this.f207966d;
        if (dVar != null && (dVar instanceof x25.f0)) {
            AppCompatActivity activity = v4Var.getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            ((MMActivity) activity).setActionbarColor(v4Var.getResources().getColor(R.color.f35332c));
            hl.i1 i1VarI3 = v4Var.I3();
            if (i1VarI3.f262692w == null) {
                i1VarI3.f262692w = (LinearLayout) i1VarI3.f262670a.findViewById(R.id.r4h);
            }
            i1VarI3.f262692w.setVisibility(((Boolean) ((oh5.n) v4Var.f207989e).getValue()).booleanValue() ? 0 : 8);
            v4Var.I3().i().setChecked(((Boolean) ((oh5.n) v4Var.f207990f).getValue()).booleanValue());
            hl.i1 i1VarI32 = v4Var.I3();
            if (i1VarI32.f262692w == null) {
                i1VarI32.f262692w = (LinearLayout) i1VarI32.f262670a.findViewById(R.id.r4h);
            }
            i1VarI32.f262692w.setOnClickListener(new r4(v4Var));
        }
        if (state.e()) {
            ft4.d dVar2 = state.f233567d;
            if (dVar2 != null && (dVar2 instanceof x25.r0) && (eVar = ((x25.r0) dVar2).f233568a) != null && (eVar instanceof x25.u0)) {
                if (((x25.u0) eVar).f419649b == x25.s0.f419636d) {
                    v4Var.J3(state);
                }
            }
            ft4.d dVar3 = state.f233567d;
            if (dVar3 != null && (dVar3 instanceof x25.v0)) {
                v4Var.J3(state);
            }
        }
        ft4.d dVar4 = state.f233567d;
        LinkedList list = state.f419610o;
        if (dVar4 != null && (dVar4 instanceof x25.b)) {
            com.tencent.mm.sdk.platformtools.m2.j("SelectCustomContactUIC", "ClickCancelMenuAction: " + list, null);
            new Intent().putExtra("Select_Conv_User", x8.c1(list, ","));
        }
        ft4.d dVar5 = state.f233567d;
        if (dVar5 != null && (dVar5 instanceof x25.p)) {
            v4Var.getClass();
            kotlin.jvm.internal.o.g(list, "list");
            LinkedList linkedList = v4Var.f207992h;
            linkedList.clear();
            linkedList.addAll(list);
        }
        return oh5.f0.f319900a;
    }
}
