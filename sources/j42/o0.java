package j42;

import android.content.Context;
import android.view.View;
import fk2.x1;
import java.util.Map;

/* loaded from: classes2.dex */
public abstract class o0 {
    public static void a(View view, String viewId, int i16, int i17, Map map, tq1.a aVar, int i18, Object obj) {
        if ((i18 & 2) != 0) {
            i16 = 40;
        }
        int i19 = i16;
        if ((i18 & 4) != 0) {
            i17 = 25496;
        }
        int i26 = i17;
        Map map2 = (i18 & 8) != 0 ? null : map;
        tq1.a aVar2 = (i18 & 16) != 0 ? null : aVar;
        kotlin.jvm.internal.o.g(view, "<this>");
        kotlin.jvm.internal.o.g(viewId, "viewId");
        x1.f230685a.k(view, viewId, i19, i26, map2, aVar2);
    }

    public static void b(View view, String str, String str2, int i16, Map map, tq1.a aVar, int i17, Object obj) {
        if ((i17 & 1) != 0) {
            str = "";
        }
        String str3 = str;
        if ((i17 & 2) != 0) {
            str2 = "view_exp";
        }
        String eventId = str2;
        if ((i17 & 4) != 0) {
            i16 = 25496;
        }
        int i18 = i16;
        Map map2 = (i17 & 8) != 0 ? null : map;
        tq1.a aVar2 = (i17 & 16) != 0 ? null : aVar;
        kotlin.jvm.internal.o.g(view, "<this>");
        kotlin.jvm.internal.o.g(eventId, "eventId");
        x1.f230685a.d(view, str3, eventId, i18, map2, aVar2);
    }

    public static void c(Context context, qq1.c cVar, String str, boolean z16, Map map, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            z16 = false;
        }
        boolean z17 = z16;
        if ((i16 & 8) != 0) {
            map = null;
        }
        kotlin.jvm.internal.o.g(context, "<this>");
        if (cVar == null || str == null) {
            return;
        }
        Map mapA = x1.f230685a.a(context, map);
        bv4.m mVarC = bv4.n0.c(lq1.v.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((kq1.a) ((lq1.v) mVarC)).Zb(cVar.f339014d, str, mapA, 1, z17);
    }

    public static void d(View view, String viewId, String str, boolean z16, Map map, tq1.a aVar, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            str = "view_exp";
        }
        String eventId = str;
        if ((i16 & 4) != 0) {
            z16 = false;
        }
        boolean z17 = z16;
        Map map2 = (i16 & 8) != 0 ? null : map;
        tq1.a aVar2 = (i16 & 16) != 0 ? null : aVar;
        kotlin.jvm.internal.o.g(view, "<this>");
        kotlin.jvm.internal.o.g(viewId, "viewId");
        kotlin.jvm.internal.o.g(eventId, "eventId");
        x1.f230685a.i(view, viewId, eventId, z17, map2, aVar2);
    }

    public static void e(View view, String viewId, int i16, int i17, boolean z16, boolean z17, Map map, tq1.a aVar, int i18, Object obj) {
        if ((i18 & 2) != 0) {
            i16 = 40;
        }
        if ((i18 & 4) != 0) {
            i17 = 25496;
        }
        if ((i18 & 8) != 0) {
            z16 = false;
        }
        if ((i18 & 16) != 0) {
            z17 = false;
        }
        if ((i18 & 32) != 0) {
            map = null;
        }
        if ((i18 & 64) != 0) {
            aVar = null;
        }
        kotlin.jvm.internal.o.g(view, "<this>");
        kotlin.jvm.internal.o.g(viewId, "viewId");
        x1 x1Var = x1.f230685a;
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        Map mapA = x1Var.a(context, map);
        bv4.m mVarC = bv4.n0.c(lq1.v.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        kq1.a aVar2 = (kq1.a) ((lq1.v) mVarC);
        aVar2.pe(view, viewId);
        aVar2.xd(view, i16, 1, z16);
        aVar2.Xd(view, mapA);
        aVar2.da(view, aVar);
        if (z17) {
            aVar2.ae(view, i16, i17);
        }
    }
}
