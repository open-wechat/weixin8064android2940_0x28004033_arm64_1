package c35;

import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;

/* loaded from: classes.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ e1 f19450d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(e1 e1Var) {
        super(1);
        this.f19450d = e1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        e1 e1Var = this.f19450d;
        if (dVar != null && (dVar instanceof x25.f0)) {
            e1Var.L3();
            BaseMvvmActivity baseMvvmActivityC3 = e1Var.C3();
            if (baseMvvmActivityC3 != null) {
                baseMvvmActivityC3.addIconOptionMenu(0, R.raw.actionbar_icon_dark_more, new u0(e1Var));
            }
        }
        ft4.d dVar2 = state.f233567d;
        if (dVar2 != null && (dVar2 instanceof x25.e)) {
            if (state.e()) {
                BaseMvvmActivity baseMvvmActivityC32 = e1Var.C3();
                if (baseMvvmActivityC32 != null) {
                    baseMvvmActivityC32.removeAllOptionMenu();
                    baseMvvmActivityC32.setBackBtn(new a1(e1Var), R.raw.actionbar_icon_dark_close);
                }
            } else {
                e1Var.L3();
            }
        }
        ft4.d dVar3 = state.f233567d;
        if (dVar3 != null && (dVar3 instanceof x25.b)) {
            if (state.e()) {
                BaseMvvmActivity baseMvvmActivityC33 = e1Var.C3();
                if (baseMvvmActivityC33 != null) {
                    baseMvvmActivityC33.removeAllOptionMenu();
                    baseMvvmActivityC33.setBackBtn(new a1(e1Var), R.raw.actionbar_icon_dark_close);
                }
            } else {
                e1Var.L3();
            }
        }
        return oh5.f0.f319900a;
    }
}
