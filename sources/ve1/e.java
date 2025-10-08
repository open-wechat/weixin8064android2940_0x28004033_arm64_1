package ve1;

import com.tencent.mm.plugin.appbrand.o9;
import com.tencent.mm.plugin.appbrand.utils.e3;
import com.tencent.mm.sdk.platformtools.x8;
import fk.k3;
import fk.q0;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class e implements o0.a {

    /* renamed from: a, reason: collision with root package name */
    public final long f381245a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f381246b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q0 f381247c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k3 f381248d;

    public e(c cVar, ArrayList arrayList, q0 q0Var, k3 k3Var) {
        this.f381246b = arrayList;
        this.f381247c = q0Var;
        this.f381248d = k3Var;
        boolean z16 = x8.f182599a;
        this.f381245a = System.currentTimeMillis();
    }

    @Override // o0.a
    public Object apply(Object obj) {
        k3 k3Var;
        Boolean bool = (Boolean) obj;
        ArrayList arrayList = this.f381246b;
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList.clear();
            this.f381247c.b(arrayList2, e3.a(), new d(this, bool));
            return null;
        }
        if (!bool.booleanValue() || (k3Var = this.f381248d) == null) {
            return null;
        }
        boolean z16 = x8.f182599a;
        ((o9) k3Var).a(System.currentTimeMillis() - this.f381245a);
        return null;
    }
}
