package pl3;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import wq4.ad5;

/* loaded from: classes10.dex */
public final class v0 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public static final Set f328319d = ph5.z.y0(new String[]{"Int", "Long", "Float", "String"});

    /* renamed from: e, reason: collision with root package name */
    public static final HashMap f328320e = new HashMap();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public final String I3(ad5 ad5Var) {
        int i16 = ad5Var.f394671f;
        String strI3 = "";
        if (i16 == 3) {
            String string = ad5Var.f394669d.toString();
            List listB0 = wk5.n0.b0(string, new String[]{"_"}, false, 0, 6, null);
            if (listB0.size() >= 3 && kotlin.jvm.internal.o.b(listB0.get(0), "RepairerConfig")) {
                return !f328319d.contains(listB0.get(listB0.size() - 1)) ? string : "";
            }
            return string;
        }
        if (i16 == 2) {
            String string2 = ad5Var.f394669d.toString();
            return !wk5.i0.x(string2, "RepairerActivity_", false, 2, null) ? string2 : "";
        }
        if (i16 == 1) {
            String string3 = ad5Var.f394669d.toString();
            if (!wk5.i0.x(string3, "RepairerGroup_", false, 2, null)) {
                return string3;
            }
            LinkedList<ad5> subItemList = ad5Var.f394674i;
            kotlin.jvm.internal.o.f(subItemList, "subItemList");
            for (ad5 ad5Var2 : subItemList) {
                kotlin.jvm.internal.o.d(ad5Var2);
                strI3 = I3(ad5Var2);
                if (!wk5.n0.K(strI3)) {
                    break;
                }
            }
        }
        return strI3;
    }

    public final boolean J3(ad5 ad5Var) {
        Iterator it = ad5Var.f394674i.iterator();
        kotlin.jvm.internal.o.f(it, "iterator(...)");
        boolean z16 = true;
        while (it.hasNext()) {
            ad5 ad5Var2 = (ad5) it.next();
            if (ad5Var2.f394671f == 1) {
                if (J3(ad5Var2)) {
                    it.remove();
                } else {
                    z16 = false;
                }
            } else if (ad5Var2.f394676n == 1) {
                z16 = false;
            } else {
                it.remove();
            }
        }
        return z16;
    }

    public final void K3(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ad5 ad5Var = (ad5) it.next();
            LinkedList subItemList = ad5Var.f394674i;
            kotlin.jvm.internal.o.f(subItemList, "subItemList");
            if (!subItemList.isEmpty()) {
                LinkedList subItemList2 = ad5Var.f394674i;
                kotlin.jvm.internal.o.f(subItemList2, "subItemList");
                K3(subItemList2);
            }
        }
        Collections.sort(list, new u0());
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        LifecycleScope lifecycleScopeB3 = B3();
        if (lifecycleScopeB3 != null) {
            us4.i.d(lifecycleScopeB3, null, new s0(this, null), 1, null);
        }
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return;
        }
        stateCenter.l3(getActivity(), t0.f328310d);
    }
}
