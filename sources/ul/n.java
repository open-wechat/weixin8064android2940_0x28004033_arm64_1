package ul;

import android.graphics.Bitmap;
import com.tencent.mm.modelimage.z0;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public abstract class n {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f373965a = new HashMap();

    public static Object a(o oVar, String str, Object obj) {
        if (oVar == null) {
            m2.e("MicroMsg.ICacheService.Factory", "null service", null);
            return obj;
        }
        try {
            return ((mn0.h) ((z0) oVar).f67106d).get(str);
        } catch (Exception e16) {
            m2.e("MicroMsg.ICacheService.Factory", "cast failed, different type ?", null);
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.ICacheService.Factory", "exception:%s", c4.c(e16));
            return obj;
        }
    }

    public static o b(String str) {
        o oVar = (o) ((HashMap) f373965a).get(str);
        if (oVar != null) {
            return oVar;
        }
        zq.q qVarG = zq.g.g(p.class, str);
        if (qVarG != null) {
            return (o) qVarG.get();
        }
        return null;
    }

    public static void c(String str, String str2, Object obj) {
        o oVarB = b(str);
        if (oVarB == null) {
            m2.e("MicroMsg.ICacheService.Factory", "null service", null);
        } else {
            ((mn0.h) ((z0) oVarB).f67106d).j(str2, (Bitmap) obj);
        }
    }

    public static Object d(o oVar, String str) {
        if (oVar == null) {
            m2.e("MicroMsg.ICacheService.Factory", "null service", null);
            return null;
        }
        try {
            ((mn0.h) ((z0) oVar).f67106d).remove(str);
            return null;
        } catch (Exception e16) {
            m2.e("MicroMsg.ICacheService.Factory", "cast failed, different type ?", null);
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.ICacheService.Factory", "exception:%s", c4.c(e16));
            return null;
        }
    }
}
