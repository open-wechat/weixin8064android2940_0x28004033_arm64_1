package sz2;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.storage.d3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class o0 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f359942d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f359942d = oh5.h.a(new n0(this));
    }

    public static final void I3(o0 o0Var, List list) {
        oh5.f0 f0Var;
        ft4.f stateCenter;
        o0Var.getClass();
        List listE = zu4.e.f447591a.e(list);
        ArrayList arrayList = new ArrayList(ph5.d0.q(listE, 10));
        Iterator it = ((ArrayList) listE).iterator();
        while (it.hasNext()) {
            d3 d3Var = (d3) it.next();
            s25.h hVar = s25.j.G;
            int i16 = s25.j.V;
            String strH1 = d3Var.h1();
            kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
            String strA = hVar.a(strH1, i16, 0);
            u25.d dVar = new u25.d(null, null, 0, 0, 0, 0, null, false, 255, null);
            BaseMvvmActivity baseMvvmActivityC3 = o0Var.C3();
            if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
                f0Var = null;
            } else {
                stateCenter.v(new x25.r0(u25.d.f369206i.a(o0Var.getActivity(), strA, d3Var, i16, dVar), -1, 1));
                f0Var = oh5.f0.f319900a;
            }
            arrayList.add(f0Var);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return;
        }
        stateCenter.r(getActivity(), new k0(this));
    }
}
