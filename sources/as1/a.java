package as1;

import com.tencent.mm.sdk.platformtools.m2;
import mq1.b;
import qq1.c;

/* loaded from: classes14.dex */
public abstract class a {
    public static void a(Object obj) {
        b bVar;
        if (obj == null || !zr1.a.m(obj)) {
            return;
        }
        try {
            Class<?> cls = obj.getClass();
            if (!cls.isAnnotationPresent(b.class) || (bVar = (b) cls.getAnnotation(b.class)) == null) {
                return;
            }
            kq1.a aVarYa = kq1.a.ya();
            c cVarPageId = bVar.pageId();
            int iPolicy = bVar.policy();
            int iRouteRule = bVar.routeRule();
            aVarYa.Ld(obj, cVarPageId);
            aVarYa.Xd(obj, null);
            aVarYa.ae(obj, iPolicy, iRouteRule);
            kq1.a.ya().sd(obj, bVar.bizGroupId());
        } catch (Exception e16) {
            m2.e("Amoeba.AnnotationUtils", "[checkPage] throw Exception : " + e16.getMessage(), null);
        }
    }
}
