package j23;

import com.tencent.mm.plugin.appbrand.appstorage.t1;
import java.util.List;

/* loaded from: classes8.dex */
public interface f0 extends t1 {
    static /* synthetic */ void O6(f0 f0Var, String str, String str2, String str3, t1 t1Var, List list, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addPkgFS");
        }
        f0Var.z(str, str2, (i16 & 4) != 0 ? null : str3, t1Var, (i16 & 16) != 0 ? null : list);
    }

    void Q3(String str);

    String e2(String str);

    void x8(String str, String str2, String str3);

    void z(String str, String str2, String str3, t1 t1Var, List list);
}
