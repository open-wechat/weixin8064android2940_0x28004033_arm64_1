package ux1;

import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes9.dex */
public final class g0 {

    /* renamed from: a */
    public final Map f376728a;

    /* renamed from: b */
    public final ie0.d f376729b;

    public g0() {
        HashMap map = new HashMap();
        this.f376728a = map;
        this.f376729b = new f0(this);
        ArrayList arrayList = new ArrayList();
        arrayList.add(Pair.create("onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V"));
        HashMap map2 = new HashMap();
        map2.put("com/tencent/mm/ui/base/MMMenuListener$OnMMMenuItemSelectedListener", arrayList);
        map.put("com/tencent/mm/plugin/sns/ui/SnsTimeLineUI$", map2);
    }
}
