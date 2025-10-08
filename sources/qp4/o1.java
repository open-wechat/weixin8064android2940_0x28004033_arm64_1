package qp4;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes9.dex */
public abstract class o1 {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f338843a = new ConcurrentHashMap();

    public static String a(Context context) {
        yj.b bVarB;
        yj.c cVar;
        String strB = b(context);
        String strQ = null;
        if (strB == null) {
            return null;
        }
        z7 z7VarA = z7.a(strB);
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!z7VarA.f199965f.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        if (!(z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false)) {
            return null;
        }
        Map map = f338843a;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) map;
        if (concurrentHashMap.containsKey(strB)) {
            return (String) concurrentHashMap.get(strB);
        }
        synchronized (map) {
            if (((ConcurrentHashMap) map).containsKey(strB)) {
                return (String) ((ConcurrentHashMap) map).get(strB);
            }
            if (com.tencent.mm.sdk.platformtools.a3.f181960a.getApplicationInfo().targetSdkVersion <= 29 && (bVarB = yj.b.b(strB)) != null && (cVar = bVarB.f437125b) != null) {
                strQ = cVar.f437126d;
            }
            if (TextUtils.isEmpty(strQ)) {
                strQ = w6.q(strB);
            }
            if (!TextUtils.isEmpty(strQ)) {
                ((ConcurrentHashMap) map).put(strB, strQ);
            }
            return strQ;
        }
    }

    public static String b(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.sourceDir;
        } catch (Exception e16) {
            m2.n("MicroMsg.UpdateUtil", e16, "", new Object[0]);
            return null;
        }
    }
}
