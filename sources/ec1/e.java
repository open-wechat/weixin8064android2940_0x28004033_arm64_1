package ec1;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import h21.f5;
import kotlin.jvm.internal.o;
import lf0.g;
import nc0.d0;
import oc0.u;

/* loaded from: classes8.dex */
public abstract class e {
    public static final void a(String uuid, d type, g args) {
        o.g(uuid, "uuid");
        o.g(type, "type");
        o.g(args, "args");
        if (a.f220397a[type.ordinal()] == 1) {
            m2.j("MicroMsg.StandaloneFunctionalDirectApiHandler", "openFeedback: uuid(" + uuid + ") started feedback", null);
            ((d0) ((u) n0.c(u.class))).da();
            String strOptString = args.optString("appId");
            if (strOptString == null) {
                return;
            }
            String strOptString2 = args.optString("pageId");
            int iOptInt = args.optInt("appVersion", 0);
            int iOptInt2 = args.optInt("versionType", 0);
            f5 f5Var = new f5();
            f5Var.f258179a = strOptString;
            f5Var.f258189k = strOptString2;
            f5Var.f258185g = iOptInt;
            f5Var.f258186h = iOptInt2;
            f5Var.f258188j = 16;
            com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.jsapi.d.a(null, new c(uuid, f5Var.a()));
        }
    }
}
