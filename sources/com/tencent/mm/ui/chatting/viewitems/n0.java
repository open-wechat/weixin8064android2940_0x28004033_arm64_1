package com.tencent.mm.ui.chatting.viewitems;

import android.view.MenuItem;
import android.view.View;
import java.util.Map;

/* loaded from: classes7.dex */
public class n0 implements tw4.r4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f191841a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q0 f191842b;

    public n0(q0 q0Var, com.tencent.mm.storage.i8 i8Var) {
        this.f191842b = q0Var;
        this.f191841a = i8Var;
    }

    @Override // tw4.r4
    public void a(View menuView, int i16, MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == 140 || itemId == 139) {
            nx4.c cVar = this.f191842b.f192125d;
            kotlin.jvm.internal.o.g(menuView, "menuView");
            com.tencent.mm.storage.i8 i8Var = this.f191841a;
            if (i8Var == null || cVar == null) {
                return;
            }
            Map mapI0 = ((kx4.l) ((kx4.m) cVar.f315255c.a(kx4.m.class))).i0(i8Var);
            String str = itemId != 139 ? itemId != 140 ? "" : "group_msg_set_top_bubble_remove" : "group_msg_set_top_bubble_set";
            if (wk5.n0.K(str) || mapI0 == null) {
                return;
            }
            kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
            aVar.pe(menuView, str);
            aVar.ae(menuView, 40, 26356);
            aVar.Xd(menuView, mapI0);
        }
    }
}
