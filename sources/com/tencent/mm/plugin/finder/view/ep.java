package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import com.tencent.mm.R;
import java.util.LinkedList;
import wq4.tf1;
import wq4.th1;

/* loaded from: classes3.dex */
public final class ep {

    /* renamed from: a, reason: collision with root package name */
    public static final ep f124156a = new ep();

    public static final void a(ep epVar, tb2.e eVar, tw4.g4 g4Var) {
        epVar.getClass();
        if (ah0.v.y(((zd2.v0) eVar.a(zd2.v0.class)).G1, 32768)) {
            com.tencent.mm.sdk.platformtools.m2.j("LiveCommentPopupWindowCreater", "addTopComment spam, flag:" + ((zd2.v0) eVar.a(zd2.v0.class)).G1, null);
        } else if (g4Var.findItem(152) == null) {
            g4Var.h(152, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.daa), R.raw.finder_live_icons_filled_top, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.a18));
        }
    }

    public final void b(tb2.e buContext, tw4.g4 menu, String username) {
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(username, "username");
        if (kotlin.jvm.internal.o.b(((zd2.v0) buContext.a(zd2.v0.class)).R1.get(username), Boolean.TRUE)) {
            menu.g(158, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.da6), R.raw.icons_filled_comment);
        } else {
            menu.g(158, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f47410da5), R.raw.icons_filled_comment_off);
        }
    }

    public final void c(tw4.g4 menu) {
        kotlin.jvm.internal.o.g(menu, "menu");
        if (menu.findItem(155) == null) {
            menu.i(155, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f47578dx2), com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.a18), R.raw.icons_filled_copy, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.a18));
        }
    }

    public final void d(tw4.g4 menu) {
        kotlin.jvm.internal.o.g(menu, "menu");
        menu.i(171, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f47554nl1), com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.a18), R.raw.dot_3_circle_filled, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.a18));
    }

    public final void e(tw4.g4 menu) {
        kotlin.jvm.internal.o.g(menu, "menu");
        menu.i(170, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f47553nl0), com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.a18), R.raw.icons_filled_addsticker, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.a18));
    }

    public final void f(tw4.g4 menu, qb2.fd msg) {
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(msg, "msg");
        if (menu.findItem(165) == null && (msg instanceof qb2.id)) {
            if (((qb2.id) msg).n()) {
                menu.i(166, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f47183ci5), com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.f35880oc), R.raw.icons_filled_call_good, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.f35880oc));
            } else {
                menu.i(165, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.ci6), com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.a18), R.raw.icons_filled_call_good, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.a18));
            }
        }
    }

    public final void h(tb2.e buContext, tw4.g4 menu, qb2.fd msg) {
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(msg, "msg");
        if (menu.findItem(156) != null || kotlin.jvm.internal.o.b(msg.a(), nt0.w1.s())) {
            return;
        }
        String strA = msg.a();
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (kotlin.jvm.internal.o.b(strA, np2.c.e(context)) || kotlin.jvm.internal.o.b(msg.a(), nt0.w1.l()) || ((zd2.v0) buContext.a(zd2.v0.class)).Q) {
            return;
        }
        menu.i(156, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f47587dy4), com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.a18), R.raw.icons_filled_report_problem, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.a18));
    }

    public final void i(tb2.e buContext, tw4.g4 menu, String username) {
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(username, "username");
        if (kotlin.jvm.internal.o.b(((zd2.v0) buContext.a(zd2.v0.class)).S1.get(username), Boolean.TRUE)) {
            menu.g(x61.r0.CTRL_INDEX, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.da_), R.raw.icons_filled_eyes_on_comment);
        } else {
            menu.g(x61.r0.CTRL_INDEX, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.da9), R.raw.icons_filled_eyes_off_comment);
        }
    }

    public final boolean j(qb2.fd msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        th1 th1VarP = msg.p();
        md2.k4 k4Var = md2.k4.f304092a;
        LinkedList<tf1> list = th1VarP != null ? th1VarP.getList(11) : null;
        if (list == null) {
            return false;
        }
        for (tf1 tf1Var : list) {
            if (tf1Var.getInteger(0) == 5 && !kotlin.jvm.internal.o.b(tf1Var.getString(4), com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dtf))) {
                return true;
            }
        }
        return false;
    }
}
