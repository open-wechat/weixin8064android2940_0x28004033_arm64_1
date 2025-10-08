package com.tencent.mm.plugin.profile.ui.tab;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.hk;
import wq4.lw2;
import wq4.rq5;

/* loaded from: classes8.dex */
public abstract class a {
    public static final String a(int i16, LinkedList linkedList) {
        if (i16 > 0 && linkedList != null) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                rq5 rq5Var = (rq5) it.next();
                if (rq5Var.f409227d == i16) {
                    String Wording = rq5Var.f409228e;
                    kotlin.jvm.internal.o.f(Wording, "Wording");
                    return Wording;
                }
            }
        }
        return "";
    }

    public static final String b(Context context, int i16, hk hkVar) {
        LinkedList linkedList;
        lw2 lw2Var;
        if (hkVar == null || (hkVar.f400836m & i16) == 0 || (linkedList = hkVar.f400837n) == null) {
            lw2Var = null;
        } else {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                lw2Var = (lw2) it.next();
                if (lw2Var.f404475d == i16) {
                    break;
                }
            }
            lw2Var = null;
        }
        String str = lw2Var != null ? lw2Var.f404477f : null;
        if (!x8.K0(str)) {
            oq4.l.j(context, "webview", ".ui.tools.WebViewUI", new Intent().putExtra("rawUrl", str), null);
            if (context != null) {
                if (!(context instanceof Activity)) {
                    context = null;
                }
                if (context != null) {
                    Activity activity = (Activity) context;
                    activity.finish();
                    activity.overridePendingTransition(0, 0);
                }
            }
        }
        if (lw2Var != null) {
            return lw2Var.f404476e;
        }
        return null;
    }
}
