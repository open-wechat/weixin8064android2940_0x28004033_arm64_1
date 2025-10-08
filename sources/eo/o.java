package eo;

import android.content.Context;
import android.content.res.AssetManager;
import com.tencent.cso.CsoLoader;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class o implements p {
    @Override // eo.p
    public boolean a(String str) {
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        return true;
    }

    @Override // eo.p
    public boolean b(String str) {
        m2.j("MicroMsg.exp.ExpansionsProxy", " System.loadLibrary(), name = " + str, null);
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/compatible/util/ExpansionsProxy$1", "tryLoadLibrary", "(Ljava/lang/String;)Z", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        CsoLoader.e((String) arrayList.get(0));
        ie0.a.f(obj, "com/tencent/mm/compatible/util/ExpansionsProxy$1", "tryLoadLibrary", "(Ljava/lang/String;)Z", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        return true;
    }

    @Override // eo.p
    public boolean c() {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return false;
    }

    @Override // eo.p
    public boolean d(String str) {
        return false;
    }

    @Override // eo.p
    public void e(Context context) {
    }

    @Override // eo.p
    public AssetManager getAssets() {
        return a3.f181960a.getAssets();
    }
}
