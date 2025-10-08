package i34;

import bv4.n0;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.plugin.magicbrush.j4;
import com.tencent.mm.plugin.magicbrush.t6;
import com.tencent.mm.sdk.platformtools.m2;
import j23.t;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import lf0.g;
import o34.m;
import o34.p;
import w33.e;
import wk5.i0;

/* loaded from: classes8.dex */
public final class a {
    public a(i iVar) {
    }

    public final String a(String appId) {
        o.g(appId, "appId");
        String strConcat = ((t6) ((j4) n0.c(j4.class))).ga().concat("mbpkgs/");
        switch (appId.hashCode()) {
            case -1811583232:
                if (!appId.equals("wx2f3fb5db9f226462")) {
                    return "";
                }
                return strConcat + appId + ".wspkg";
            case -702916869:
                if (!appId.equals("wx9e221f7828fa7482")) {
                    return "";
                }
                return strConcat + appId + ".wspkg";
            case 190545547:
                if (!appId.equals("wxe208ce76dfa39515")) {
                    return "";
                }
                return strConcat + appId + ".wspkg";
            case 1502683169:
                if (!appId.equals("wx4edd479d258d7f25")) {
                    return "";
                }
                return strConcat + "basic.wspkg";
            default:
                return "";
        }
    }

    public final String b() {
        g gVar;
        m mVar = m.f316349a;
        p pVar = m.f316350b;
        t tVarH0 = pVar != null ? pVar.h0() : null;
        if (tVarH0 == null) {
            m2.j("MagicLiveCardFileUtil", "biz runtime fileSystem null", null);
            return ((e) ((x33.i) n0.c(x33.i.class))).Ia("MagicLiveCard");
        }
        String strE = tVarH0.e();
        if (strE.length() > 0) {
            gVar = new g(strE);
        } else {
            m2.j("MagicLiveCardFileUtil", "jsonObject null", null);
            gVar = null;
        }
        String strOptString = gVar != null ? gVar.optString(ProviderConstants.API_COLNAME_FEATURE_VERSION, "") : null;
        return strOptString == null ? "" : strOptString;
    }

    public final String c(t tVar) {
        if (tVar != null) {
            String strD = tVar.d();
            if (strD.length() > 0) {
                return i0.x(strD, "MD5_", false, 2, null) ? wk5.n0.i0(strD, "MD5_", strD) : strD;
            }
        }
        return "";
    }
}
