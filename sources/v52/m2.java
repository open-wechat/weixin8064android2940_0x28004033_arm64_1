package v52;

import java.util.Vector;
import wq4.jp1;

@cv4.b
/* loaded from: classes2.dex */
public final class m2 extends bv4.w implements zb5.f0 {

    /* renamed from: d, reason: collision with root package name */
    public final String f378564d = "Finder.FinderLivePreloadFeatureService";

    /* renamed from: e, reason: collision with root package name */
    public final Vector f378565e = new Vector();

    /* renamed from: f, reason: collision with root package name */
    public final Vector f378566f = new Vector();

    public final String aa(jp1 jp1Var) {
        vi0.g0 g0Var = vi0.g0.f381988a;
        String string = jp1Var.getString(3);
        if (string == null) {
            string = "";
        }
        String strD = g0Var.d(string);
        String strT = ah0.v.t(jp1Var.getLong(0));
        if ((strD == null || strD.length() == 0) || kotlin.jvm.internal.o.b(strT, "0")) {
            return null;
        }
        return strT + '_' + strD;
    }
}
