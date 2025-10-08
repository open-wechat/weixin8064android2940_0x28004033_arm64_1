package i35;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.xa;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.n;
import x25.f0;
import x25.h0;
import x25.i0;
import x25.l0;
import x25.p;
import x25.r0;
import x25.s0;
import x25.u0;
import x25.v0;

/* loaded from: classes.dex */
public final class b extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ e f266612d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(e eVar) {
        super(1);
        this.f266612d = eVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ft4.e eVar;
        l0 state = (l0) obj;
        o.g(state, "state");
        ft4.d dVar = state.f233567d;
        e eVar2 = this.f266612d;
        if (dVar != null && (dVar instanceof f0)) {
            AppCompatActivity activity = eVar2.getActivity();
            o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            MMActivity mMActivity = (MMActivity) activity;
            if (state.e()) {
                mMActivity.addTextOptionMenu(1, (String) ((n) eVar2.f266616e).getValue(), new a(eVar2, state), null, xa.GREEN);
                eVar2.I3(state);
            }
        }
        if (state.e()) {
            ft4.d dVar2 = state.f233567d;
            if (dVar2 != null && (dVar2 instanceof r0) && (eVar = ((r0) dVar2).f233568a) != null && (eVar instanceof u0)) {
                if (((u0) eVar).f419649b == s0.f419636d) {
                    eVar2.I3(state);
                }
            }
            ft4.d dVar3 = state.f233567d;
            if (dVar3 != null && (dVar3 instanceof v0)) {
                eVar2.I3(state);
            }
            ft4.d dVar4 = state.f233567d;
            if (dVar4 != null && (dVar4 instanceof i0)) {
                eVar2.I3(state);
            }
            ft4.d dVar5 = state.f233567d;
            if (dVar5 != null && (dVar5 instanceof h0)) {
                eVar2.I3(state);
            }
            ft4.d dVar6 = state.f233567d;
            if (dVar6 != null && (dVar6 instanceof p)) {
                eVar2.I3(state);
            }
        }
        return oh5.f0.f319900a;
    }
}
