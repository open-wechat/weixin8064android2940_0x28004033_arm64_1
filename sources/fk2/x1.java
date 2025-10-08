package fk2;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.Map;
import pp2.k9;
import wq4.al2;

/* loaded from: classes2.dex */
public final class x1 {

    /* renamed from: a */
    public static final x1 f230685a = new x1();

    public static void e(x1 x1Var, Context context, String viewId, String eventId, int i16, Map map, int i17, Object obj) {
        if ((i17 & 4) != 0) {
            eventId = "view_exp";
        }
        if ((i17 & 8) != 0) {
            i16 = 25496;
        }
        if ((i17 & 16) != 0) {
            map = null;
        }
        x1Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(viewId, "viewId");
        kotlin.jvm.internal.o.g(eventId, "eventId");
        Map mapA = x1Var.a(context, map);
        bv4.m mVarC = bv4.n0.c(lq1.v.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((kq1.a) ((lq1.v) mVarC)).yc(viewId, eventId, mapA, i16);
    }

    public static /* synthetic */ void f(x1 x1Var, View view, String str, String str2, int i16, Map map, tq1.a aVar, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            str = "";
        }
        String str3 = str;
        if ((i17 & 4) != 0) {
            str2 = "view_exp";
        }
        String str4 = str2;
        if ((i17 & 8) != 0) {
            i16 = 25496;
        }
        x1Var.d(view, str3, str4, i16, (i17 & 16) != 0 ? null : map, (i17 & 32) != 0 ? null : aVar);
    }

    public static void g(x1 x1Var, Context context, String eventId, boolean z16, Map map, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            z16 = false;
        }
        boolean z17 = z16;
        if ((i16 & 8) != 0) {
            map = null;
        }
        x1Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(eventId, "eventId");
        Map mapA = x1Var.a(context, map);
        bv4.m mVarC = bv4.n0.c(lq1.v.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((kq1.a) ((lq1.v) mVarC)).Qb(eventId, null, mapA, 1, z17);
    }

    public static void h(x1 x1Var, Context context, String viewId, String str, boolean z16, Map map, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            str = "view_exp";
        }
        String eventId = str;
        if ((i16 & 8) != 0) {
            z16 = false;
        }
        boolean z17 = z16;
        if ((i16 & 16) != 0) {
            map = null;
        }
        x1Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(viewId, "viewId");
        kotlin.jvm.internal.o.g(eventId, "eventId");
        Map mapA = x1Var.a(context, map);
        bv4.m mVarC = bv4.n0.c(lq1.v.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((kq1.a) ((lq1.v) mVarC)).gc(viewId, eventId, mapA, 1, z17);
    }

    public static /* synthetic */ void j(x1 x1Var, View view, String str, String str2, boolean z16, Map map, tq1.a aVar, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            str2 = "view_exp";
        }
        String str3 = str2;
        if ((i16 & 8) != 0) {
            z16 = false;
        }
        x1Var.i(view, str, str3, z16, (i16 & 16) != 0 ? null : map, (i16 & 32) != 0 ? null : aVar);
    }

    public static /* synthetic */ void l(x1 x1Var, View view, String str, int i16, int i17, Map map, tq1.a aVar, int i18, Object obj) {
        if ((i18 & 4) != 0) {
            i16 = 40;
        }
        int i19 = i16;
        if ((i18 & 8) != 0) {
            i17 = 25496;
        }
        x1Var.k(view, str, i19, i17, (i18 & 16) != 0 ? null : map, (i18 & 32) != 0 ? null : aVar);
    }

    public final Map a(Context context, Map map) {
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (context instanceof AppCompatActivity) {
            return b(((jz) ((k9) zVar.a((AppCompatActivity) context).c(k9.class))).J3(), map);
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    public final Map b(al2 al2Var, Map map) {
        if (al2Var == null) {
            return map;
        }
        Map mapK = ph5.c1.k(new oh5.l("comment_scene", Integer.valueOf(al2Var.getInteger(5))), new oh5.l("behaviour_session_id", al2Var.getString(0)), new oh5.l("finder_context_id", al2Var.getString(1)), new oh5.l("finder_tab_context_id", al2Var.getString(2)), new oh5.l("extra_info", al2Var.getString(11)), new oh5.l("enter_source_info", al2Var.getString(12)));
        if (map != null) {
            mapK.putAll(map);
        }
        return mapK;
    }

    public final Map c(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        al2 al2VarJ3 = ((jz) ((k9) zVar.a((AppCompatActivity) context).c(k9.class))).J3();
        return ph5.c1.k(new oh5.l("finder_context_id", al2VarJ3.getString(1)), new oh5.l("finder_tab_context_id", al2VarJ3.getString(2)), new oh5.l("comment_scene", Integer.valueOf(al2VarJ3.getInteger(5))));
    }

    public final void d(View view, String str, String eventId, int i16, Map map, tq1.a aVar) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(eventId, "eventId");
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        Map mapA = a(context, map);
        bv4.m mVarC = bv4.n0.c(lq1.v.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        kq1.a aVar2 = (kq1.a) ((lq1.v) mVarC);
        aVar2.pe(view, str);
        aVar2.da(view, aVar);
        aVar2.hc(eventId, view, mapA, i16);
    }

    public final void i(View view, String viewId, String eventId, boolean z16, Map map, tq1.a aVar) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(viewId, "viewId");
        kotlin.jvm.internal.o.g(eventId, "eventId");
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        Map mapA = a(context, map);
        bv4.m mVarC = bv4.n0.c(lq1.v.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        kq1.a aVar2 = (kq1.a) ((lq1.v) mVarC);
        aVar2.pe(view, viewId);
        aVar2.da(view, aVar);
        aVar2.Qb(eventId, view, mapA, 1, z16);
    }

    public final void k(View view, String viewId, int i16, int i17, Map map, tq1.a aVar) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(viewId, "viewId");
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        Map mapA = a(context, map);
        bv4.m mVarC = bv4.n0.c(lq1.v.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        kq1.a aVar2 = (kq1.a) ((lq1.v) mVarC);
        aVar2.pe(view, viewId);
        kq1.a aVar3 = (kq1.a) aVar2.ae(view, i16, i17);
        aVar3.Xd(view, mapA);
        aVar3.da(view, aVar);
    }
}
