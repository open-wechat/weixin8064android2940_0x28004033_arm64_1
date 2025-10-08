package pz4;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.feature.emoji.api.x5;
import java.util.regex.Pattern;
import vr.u1;

@cv4.b
/* loaded from: classes7.dex */
public final class q extends bv4.w implements u1 {
    public ju0.p aa(Context context, qn4.c recordMsg) {
        String string;
        String strReplaceAll;
        String string2;
        String strK;
        String strO;
        bn4.b bVarM;
        String string3;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(recordMsg, "recordMsg");
        xn4.w wVar = new xn4.w();
        bn4.b bVarM2 = recordMsg.m();
        String str = "";
        if (bVarM2 == null || (string = bVarM2.getString(bVarM2.f17155e + 43)) == null) {
            string = "";
        }
        wVar.fromXml(string);
        int i16 = wVar.f329098d;
        String string4 = wk5.n0.q0(wVar.getString(i16 + 0)).toString();
        if (wk5.n0.K(string4) && ((bVarM = recordMsg.m()) == null || (string3 = bVarM.getString(bVarM.f437858d + 2)) == null || (string4 = wk5.n0.q0(string3).toString()) == null)) {
            string4 = "";
        }
        if (wk5.n0.K(string4)) {
            String sourceName = "";
            String sourceName2 = sourceName;
            boolean z16 = false;
            for (xn4.h hVar : wVar.k()) {
                xn4.i iVarS = hVar.s();
                if (iVarS != null && (strO = iVarS.o()) != null) {
                    if (!(!wk5.n0.K(strO))) {
                        strO = null;
                    }
                    if (strO != null) {
                        string4 = context.getString(R.string.n6z);
                        kotlin.jvm.internal.o.f(string4, "getString(...)");
                        z16 = true;
                    }
                }
                xn4.i iVarS2 = hVar.s();
                if (iVarS2 != null && (strK = iVarS2.k()) != null) {
                    if (!(!wk5.n0.K(strK))) {
                        strK = null;
                    }
                    if (strK != null) {
                        if (wk5.n0.K(sourceName)) {
                            sourceName = hVar.getSourceName();
                        } else if (!kotlin.jvm.internal.o.b(sourceName, hVar.getSourceName())) {
                            sourceName2 = hVar.getSourceName();
                        }
                    }
                }
            }
            if ((!wk5.n0.K(sourceName)) && (!wk5.n0.K(sourceName2)) && !z16) {
                string4 = context.getString(R.string.n70, sourceName);
                kotlin.jvm.internal.o.f(string4, "getString(...)");
            } else if ((!wk5.n0.K(sourceName)) && (!wk5.n0.K(sourceName2)) && !kotlin.jvm.internal.o.b(sourceName, sourceName2) && !z16) {
                string4 = context.getString(R.string.n6y, sourceName, sourceName2);
                kotlin.jvm.internal.o.f(string4, "getString(...)");
            }
        }
        String string5 = wk5.n0.q0(wVar.getString(i16 + 1)).toString();
        String str2 = wk5.n0.K(string5) ^ true ? string5 : null;
        if (str2 != null) {
            Pattern patternCompile = Pattern.compile("&lt;");
            kotlin.jvm.internal.o.f(patternCompile, "compile(...)");
            String strReplaceAll2 = patternCompile.matcher(str2).replaceAll("<");
            kotlin.jvm.internal.o.f(strReplaceAll2, "replaceAll(...)");
            Pattern patternCompile2 = Pattern.compile("&gt;");
            kotlin.jvm.internal.o.f(patternCompile2, "compile(...)");
            strReplaceAll = patternCompile2.matcher(strReplaceAll2).replaceAll(">");
            kotlin.jvm.internal.o.f(strReplaceAll, "replaceAll(...)");
            if (strReplaceAll.length() > 100) {
                ((com.tencent.mm.feature.emoji.o0) ((x5) bv4.n0.c(x5.class))).getClass();
                boolean z17 = com.tencent.mm.smiley.p0.f182848d;
                strReplaceAll = strReplaceAll.substring(0, com.tencent.mm.smiley.k0.f182819a.h(strReplaceAll, 0, 100));
                kotlin.jvm.internal.o.f(strReplaceAll, "substring(...)");
            }
        } else {
            bn4.b bVarM3 = recordMsg.m();
            if (bVarM3 != null && (string2 = bVarM3.getString(bVarM3.f437858d + 3)) != null) {
                str = string2;
            }
            strReplaceAll = str;
        }
        ju0.p pVar = new ju0.p();
        pVar.f284247d = string4;
        pVar.f284248e = strReplaceAll;
        return pVar;
    }
}
