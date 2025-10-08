package com.tencent.mm.pluginsdk.ui.span;

import android.content.Context;
import com.tencent.mm.app.plugin.URISpanHandlerSet;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Matcher;
import xp4.l3;

/* loaded from: classes7.dex */
public abstract class b {
    public static l3 a(Context context, String str, int i16, int i17, int i18, int i19) {
        l3 l3VarC;
        if (context == null) {
            context = a3.f181960a;
        }
        ((ww.j) ((x90.q) bv4.n0.c(x90.q.class))).getClass();
        com.tencent.mm.app.plugin.s sVarL = com.tencent.mm.app.plugin.s.l();
        ArrayList arrayList = sVarL.f51089h;
        arrayList.size();
        ArrayList arrayList2 = sVarL.f51090i;
        arrayList2.size();
        ArrayList arrayList3 = sVarL.f51091m;
        arrayList3.size();
        URISpanHandlerSet uRISpanHandlerSet = sVarL.f51087f;
        l3 l3Var = null;
        if (context == null) {
            m2.e("MicroMsg.URISpanHandler", "matchHrefInfoFromUrl error, context is null!", null);
            uRISpanHandlerSet.f50999a = null;
        } else {
            sVarL.f51088g = context;
            uRISpanHandlerSet.f50999a = context;
            if (x8.K0(str)) {
                sVarL.f51088g = null;
                uRISpanHandlerSet.f50999a = null;
            } else {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        l3VarC = ((URISpanHandlerSet.BaseUriSpanHandler) it.next()).c(str);
                        if (l3VarC != null) {
                            sVarL.f51088g = null;
                            uRISpanHandlerSet.f50999a = null;
                            break;
                        }
                    } else {
                        Iterator it5 = arrayList2.iterator();
                        while (true) {
                            if (it5.hasNext()) {
                                l3VarC = ((URISpanHandlerSet.BaseUriSpanHandler) it5.next()).c(str);
                                if (l3VarC != null) {
                                    sVarL.f51088g = null;
                                    uRISpanHandlerSet.f50999a = null;
                                    break;
                                }
                            } else {
                                Iterator it6 = arrayList3.iterator();
                                while (it6.hasNext()) {
                                    l3VarC = ((URISpanHandlerSet.BaseUriSpanHandler) it6.next()).c(str);
                                    if (l3VarC != null) {
                                        sVarL.f51088g = null;
                                        uRISpanHandlerSet.f50999a = null;
                                    }
                                }
                                sVarL.f51088g = null;
                                uRISpanHandlerSet.f50999a = null;
                            }
                        }
                    }
                }
                l3Var = l3VarC;
            }
        }
        if (l3Var != null) {
            l3Var.f426036a = i16;
            l3Var.f426037b = i17;
            l3Var.f426046k = i18;
            l3Var.f426047l = i19;
        }
        return l3Var;
    }

    public static ArrayList b(Context context, String str) {
        ArrayList arrayList = new ArrayList();
        Matcher matcher = z.f180860k.matcher(str);
        while (matcher.find()) {
            l3 l3VarA = a(context, matcher.group(), matcher.start(), matcher.end(), 0, 0);
            if (l3VarA != null) {
                arrayList.add(l3VarA);
            }
        }
        return arrayList;
    }
}
