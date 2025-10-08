package com.tencent.mm.chatroom.ui;

import android.view.MenuItem;
import android.view.View;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes7.dex */
public final class a5 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d5 f61088d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f61089e;

    public a5(d5 d5Var, View view) {
        this.f61088d = d5Var;
        this.f61089e = view;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        List list = this.f61088d.f61193e;
        View view = this.f61089e;
        Object tag = view.getTag();
        kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type kotlin.Int");
        gl.o9 o9Var = (gl.o9) list.get(((Integer) tag).intValue());
        xu4.a0 a0Var = rg0.j1.u().f345459f;
        o9Var.getClass();
        kt4.c cVar = new kt4.c(kt4.b.f294022e, String.valueOf(o9Var.field_primaryKey), "MicroMsg.SDK.BaseRoomVerifyApplicationStg");
        cVar.f294028d = o9Var;
        new it4.b(o9Var, cVar, gl.o9.G, "MicroMsg.SDK.BaseRoomVerifyApplicationStg").a(a0Var);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("base_chatroom_invite_manage_delete", view, new HashMap(), 25772);
    }
}
