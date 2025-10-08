package pa1;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.appstorage.f2;
import com.tencent.mm.plugin.appbrand.appstorage.h2;
import com.tencent.mm.plugin.appbrand.appstorage.m1;
import com.tencent.mm.plugin.appbrand.appstorage.t1;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class e extends na1.e {

    /* renamed from: a, reason: collision with root package name */
    public m1 f326127a = null;

    @Override // na1.a
    public int a() {
        return 7;
    }

    @Override // na1.e
    public String b(lf0.g gVar, na1.d dVar) {
        t8 t8Var = dVar.f309527b;
        if (this.f326127a == null) {
            AppBrandRuntime runtime = t8Var.getRuntime();
            if (!(t8Var.getRuntime().Z() instanceof f2)) {
                throw new IllegalStateException("getFlattenFileSystem not LuggageFileSystemRegistry");
            }
            LinkedList linkedList = ((f2) runtime.Z()).f71782d;
            int i16 = 0;
            while (true) {
                if (i16 >= linkedList.size()) {
                    break;
                }
                t1 t1Var = (t1) linkedList.get(i16);
                if (t1Var instanceof m1) {
                    this.f326127a = (m1) t1Var;
                    break;
                }
                i16++;
            }
        }
        m1 m1Var = this.f326127a;
        String str = null;
        if (m1Var != null) {
            h2 h2VarE = m1Var.f71867g.e(gVar.optString(ConstantsKinda.INTENT_LITEAPP_PATH));
            if (h2VarE != null) {
                str = h2VarE.f71793e;
            }
        } else {
            m2.e("MicroMsg.GetFullPathOfFlatFSSync", "getFlattenFileSystem null", null);
        }
        gVar.optString(ConstantsKinda.INTENT_LITEAPP_PATH);
        HashMap map = new HashMap();
        map.put("fullPath", str);
        return dVar.c(map);
    }
}
