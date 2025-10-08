package com.tencent.mm.ui.chatting;

import android.content.Context;
import android.view.LayoutInflater;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public abstract class ac {
    public static List a(List list) {
        LinkedList linkedList = new LinkedList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!bu0.z.j(str)) {
                linkedList.add(str);
            }
        }
        linkedList.size();
        return linkedList;
    }

    public static void b(com.tencent.mm.storage.i8 i8Var, String str, Context context, int i16) {
        List listA = null;
        if (context == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LongClickBrandServiceHelper", "showAcceptMusicConnector: context is null", null);
            return;
        }
        if (i8Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LongClickBrandServiceHelper", "showAcceptMusicConnector: msg is null", null);
            return;
        }
        if (i16 == 128) {
            listA = a(bu0.x2.Ka().M1(128));
        } else if (i16 == 256) {
            listA = a(bu0.x2.Ka().M1(256));
        } else if (i16 == 512) {
            listA = a(bu0.x2.Ka().M1(512));
        }
        i(listA, context, new zb(i8Var, str, i16, context));
    }

    public static void c(com.tencent.mm.storage.i8 i8Var, Context context) {
        if (context == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LongClickBrandServiceHelper", "showAcceptEmojiConnector: context is null", null);
            return;
        }
        if (i8Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LongClickBrandServiceHelper", "showAcceptEmojiConnector: msg is null", null);
        } else if (nt0.n8.b().F()) {
            i(a(bu0.x2.Ka().M1(64)), context, new yb(i8Var, context));
        } else {
            tw4.u7.l(context);
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LongClickBrandServiceHelper", "showAcceptEmojiConnector: sd card is not available", null);
        }
    }

    public static void d(com.tencent.mm.storage.i8 i8Var, Context context, String str, boolean z16) {
        if (context == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LongClickBrandServiceHelper", "showAcceptImgConnector: context is null", null);
            return;
        }
        if (i8Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LongClickBrandServiceHelper", "showAcceptImgConnector: msg is null", null);
        } else if (nt0.n8.b().F()) {
            i(a(bu0.x2.Ka().M1(4)), context, new tb(i8Var, context, z16, str));
        } else {
            tw4.u7.l(context);
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LongClickBrandServiceHelper", "showAcceptImgConnector: sd card is not available", null);
        }
    }

    public static void e(String str, Context context) {
        if (context == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LongClickBrandServiceHelper", "showAcceptLocationConnector: context is null", null);
        } else if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LongClickBrandServiceHelper", "showAcceptLocationConnector: locationXML is null", null);
        } else {
            i(a(bu0.x2.Ka().M1(16)), context, new wb(str, context));
        }
    }

    public static void f(String str, Context context) {
        if (context == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LongClickBrandServiceHelper", "showAcceptPersonalCardConnector: context is null", null);
        } else if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LongClickBrandServiceHelper", "showAcceptPersonalCardConnector: locationXML is null", null);
        } else {
            i(a(bu0.x2.Ka().M1(32)), context, new xb(str, context));
        }
    }

    public static void g(String str, Context context) {
        if (context == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LongClickBrandServiceHelper", "showAcceptTextConnector: context is null", null);
        } else if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LongClickBrandServiceHelper", "showAcceptTextConnector: content is null", null);
        } else {
            i(a(bu0.x2.Ka().M1(1)), context, new rb(str, context));
        }
    }

    public static void h(com.tencent.mm.storage.i8 i8Var, Context context) {
        if (context == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LongClickBrandServiceHelper", "showAcceptVideoConnector: context is null", null);
            return;
        }
        if (i8Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LongClickBrandServiceHelper", "showAcceptVideoConnector: msg is null", null);
        } else if (nt0.n8.b().F()) {
            i(a(bu0.x2.Ka().M1(8)), context, new vb(i8Var, context));
        } else {
            tw4.u7.l(context);
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LongClickBrandServiceHelper", "showAcceptVideoConnector: sd card is not available", null);
        }
    }

    public static void i(List list, Context context, tw4.t4 t4Var) {
        if (list == null || list.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LongClickBrandServiceHelper", "tryShowConnectorDialog: careList is null or empty", null);
            return;
        }
        LayoutInflater.from(context);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, 1, false);
        tw4.g4 g4Var = new tw4.g4(context);
        new tw4.g4(context);
        pb pbVar = new pb(context);
        qb qbVar = new qb(list);
        g4Var.clear();
        tw4.g4 g4Var2 = new tw4.g4(context);
        qbVar.onCreateMMMenu(g4Var2);
        if (g4Var2.z()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMSubMenuHelper", "show, menu empty", null);
            return;
        }
        i1Var.f198461i = qbVar;
        i1Var.f198469q = t4Var;
        i1Var.f198453d = null;
        i1Var.E = pbVar;
        i1Var.u();
    }
}
