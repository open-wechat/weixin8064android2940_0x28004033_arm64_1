package ih4;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.appcache.w8;
import com.tencent.mm.plugin.appbrand.service.i5;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashSet;

/* loaded from: classes6.dex */
public final class i {

    /* renamed from: a */
    public static final i f270105a = new i();

    /* renamed from: b */
    public static final oh5.g f270106b = oh5.h.a(e.f270101d);

    /* renamed from: c */
    public static final oh5.g f270107c = oh5.h.a(d.f270100d);

    /* renamed from: d */
    public static final oh5.g f270108d = oh5.h.a(f.f270102d);

    /* renamed from: e */
    public static final boolean f270109e = true;

    /* renamed from: f */
    public static final HashSet f270110f;

    static {
        oh5.h.a(h.f270104d);
        oh5.h.a(g.f270103d);
        f270110f = new HashSet();
    }

    public final w8 a(String appId, int i16) {
        kotlin.jvm.internal.o.g(appId, "appId");
        try {
            w8 w8VarL5 = ((i5) n0.c(i5.class)).L5(appId, i16, 0);
            StringBuilder sb6 = new StringBuilder("getPkgInfo appId=");
            sb6.append(appId);
            sb6.append(", pkgType=");
            sb6.append(i16);
            sb6.append(", md5=");
            sb6.append(w8VarL5 != null ? w8VarL5.field_versionMd5 : null);
            sb6.append(" download version= ");
            sb6.append(w8VarL5 != null ? Integer.valueOf(w8VarL5.field_version) : null);
            sb6.append(" path=");
            sb6.append(w8VarL5 != null ? w8VarL5.field_pkgPath : null);
            m2.j("MicroMsg.WebCanvasPackageDownManager", sb6.toString(), null);
            return w8VarL5;
        } catch (Exception e16) {
            m2.s("MicroMsg.WebCanvasPackageDownManager", "getPkgInfo ex " + e16.getMessage(), null);
            return null;
        }
    }

    public final void b(String appId, int i16) {
        kotlin.jvm.internal.o.g(appId, "appId");
        String str = appId + '-' + i16;
        HashSet hashSet = f270110f;
        if (hashSet.contains(str)) {
            return;
        }
        m2.j("MicroMsg.WebCanvasPackageDownManager", "setPkgIsOccupied start", null);
        i5 i5Var = (i5) n0.c(i5.class);
        if (i5Var != null) {
            i5Var.ve(appId, i16);
            hashSet.add(str);
            m2.j("MicroMsg.WebCanvasPackageDownManager", "setPkgIsOccupied appId = " + appId + " version=" + i16, null);
        }
    }
}
