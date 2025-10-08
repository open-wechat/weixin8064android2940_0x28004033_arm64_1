package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import wq4.m52;

/* loaded from: classes7.dex */
public final class v7 {

    /* renamed from: a, reason: collision with root package name */
    public static final v7 f192852a = new v7();

    public final boolean a(String tag, View view, nx4.c ui6, com.tencent.mm.storage.i8 msg) {
        oh5.f0 f0Var;
        pp2.d dVar;
        m52 m52Var;
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        rn0.q qVarU = rn0.q.u(msg.X1());
        if (qVarU == null || (dVar = (pp2.d) qVarU.x(pp2.d.class)) == null || (m52Var = dVar.f329419b) == null) {
            f0Var = null;
        } else {
            String string = m52Var.getString(3);
            if (string == null || string.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.e(tag, "onItemClick: error, themeId is " + string, null);
                return true;
            }
            bc.n nVar = (bc.n) bv4.n0.c(bc.n.class);
            Activity activityG = ui6.g();
            kotlin.jvm.internal.o.f(activityG, "getContext(...)");
            Intent intent = new Intent();
            intent.putExtra("KEY_SHARE_TYPE", com.tencent.mm.storage.d3.E4(msg.V0()) ? 2 : 1);
            ((v00.s) nVar).fa(activityG, intent, string);
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e(tag, "onItemClick: data is null", null);
        }
        return true;
    }
}
