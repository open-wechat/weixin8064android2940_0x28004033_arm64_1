package c35;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import hl.i1;

/* loaded from: classes.dex */
public final class g0 extends rb3.b {

    /* renamed from: d */
    public final oh5.g f19395d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f19395d = oh5.h.a(new f0(this));
    }

    public static final void J3(g0 g0Var, int i16) {
        ft4.f stateCenter;
        BaseMvvmActivity baseMvvmActivityC3 = g0Var.C3();
        if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return;
        }
        stateCenter.v(new x25.r(i16));
    }

    public final i1 K3() {
        return (i1) ((oh5.n) this.f19395d).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return;
        }
        stateCenter.r(getActivity(), new e0(this));
    }
}
