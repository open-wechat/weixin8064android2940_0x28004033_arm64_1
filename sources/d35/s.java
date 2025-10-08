package d35;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.ui.lk;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes.dex */
public class s extends rb3.b {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f207959d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f207960e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f207959d = oh5.h.a(new r(this));
        this.f207960e = oh5.h.a(new q(activity));
    }

    public static final void J3(s sVar, x25.l0 l0Var) {
        sVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiSelectContactMvvmListUIC", "handleSelectionFromOtherPage selectUserSet:" + l0Var.f419610o, null);
        boolean zL3 = sVar.L3();
        LinkedList linkedList = l0Var.f419610o;
        if (zL3) {
            sVar.M3().c().f();
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                sVar.M3().c().d((String) it.next());
            }
            return;
        }
        sVar.M3().b().f();
        Iterator it5 = linkedList.iterator();
        while (it5.hasNext()) {
            sVar.M3().b().d((String) it5.next());
        }
    }

    public static final void K3(s sVar, x25.l0 l0Var) {
        sVar.getClass();
        if (l0Var.f419610o.size() <= 0 || sVar.L3()) {
            return;
        }
        sVar.N3(lk.e(sVar.getActivity(), R.dimen.f36546dr));
    }

    public final boolean L3() {
        return ((Boolean) ((oh5.n) this.f207960e).getValue()).booleanValue();
    }

    public final hl.i1 M3() {
        return (hl.i1) ((oh5.n) this.f207959d).getValue();
    }

    public final void N3(int i16) {
        BaseMvvmActivity baseMvvmActivityC3;
        ft4.f stateCenter;
        if (L3() || (baseMvvmActivityC3 = C3()) == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return;
        }
        stateCenter.v(new x25.r(i16));
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return;
        }
        stateCenter.r(getActivity(), new p(this));
    }
}
