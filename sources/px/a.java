package px;

import com.tencent.mm.sdk.platformtools.d8;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.w5;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class a implements d {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedList f331611a;

    public a(LinkedList featureList) {
        o.g(featureList, "featureList");
        this.f331611a = featureList;
    }

    @Override // px.d
    public Object a(Object obj) {
        boolean z16;
        Map input = (Map) obj;
        o.g(input, "input");
        if (input.isEmpty()) {
            z16 = false;
        } else {
            Iterator it = this.f331611a.iterator();
            while (it.hasNext()) {
                w5 w5Var = (w5) it.next();
                int i16 = w5Var.f245728d;
                String strValueOf = String.valueOf(w5Var.f245729e);
                m2.j("CheckFeatureVersionTask", "feature list -> " + w5Var, null);
                if (input.containsKey(Integer.valueOf(i16))) {
                    Object obj2 = input.get(Integer.valueOf(i16));
                    o.d(obj2);
                    String str = (String) obj2;
                    m2.j("CheckFeatureVersionTask", "hy: got record version " + str + ", minVersion " + strValueOf, null);
                    if (d8.a(str) < d8.a(strValueOf)) {
                        m2.j("CheckFeatureVersionTask", "The minimum running version of the mini program is smaller than the required minimum version, force pull", null);
                    }
                } else {
                    m2.j("CheckFeatureVersionTask", "The local feature does not contain the features required by the server, force pull", null);
                }
                z16 = true;
            }
            m2.j("CheckFeatureVersionTask", "server feature list is null, don't force pull", null);
            z16 = false;
        }
        return Boolean.valueOf(z16);
    }
}
