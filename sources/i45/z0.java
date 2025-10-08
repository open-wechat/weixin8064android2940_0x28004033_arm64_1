package i45;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import nt0.x1;

/* loaded from: classes.dex */
public final class z0 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public boolean f266962d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public final List I3(List list) {
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
            arrayList.add(x1.c(str));
        }
        return arrayList;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        ft4.f stateCenter2;
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 != null && (stateCenter2 = baseMvvmActivityC3.getStateCenter()) != null) {
            stateCenter2.l3(getActivity(), x0.f266957d);
        }
        BaseMvvmActivity baseMvvmActivityC32 = C3();
        if (baseMvvmActivityC32 == null || (stateCenter = baseMvvmActivityC32.getStateCenter()) == null) {
            return;
        }
        stateCenter.r(getActivity(), new y0(this));
    }
}
