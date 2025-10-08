package r51;

import com.tencent.tencentmap.mapsdk.map.TencentMap;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes11.dex */
public class z0 implements TencentMap.OnMapLoadedListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n1 f342368a;

    public z0(n1 n1Var) {
        this.f342368a = n1Var;
    }

    @Override // com.tencent.tencentmap.mapsdk.map.TencentMap.OnMapLoadedListener
    public void onMapLoaded() {
        n1 n1Var = this.f342368a;
        n1Var.getClass();
        n1.f(n1Var);
        n1Var.f342234v = true;
        if (n1Var.N.size() > 0) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(n1Var.N);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                n1Var.m((String) it.next());
            }
            n1Var.N.clear();
        }
    }
}
