package com.tencent.mm.ui.chatting.component;

import android.app.Activity;
import android.view.MenuItem;

/* loaded from: classes7.dex */
public class da implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rm.c f187258d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f187259e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ fa f187260f;

    public da(fa faVar, rm.c cVar, int i16) {
        this.f187260f = faVar;
        this.f187258d = cVar;
        this.f187259e = i16;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        rm.c cVar = this.f187258d;
        fa faVar = this.f187260f;
        if (itemId == 1) {
            Activity activityG = faVar.f187376a.f186947d.g();
            String strV = faVar.f187376a.f186947d.v();
            String str = cVar.field_todoid;
            String str2 = cVar.field_username;
            boolean zE0 = cVar.E0();
            km.j0.h(activityG, strV, str, str2, false, 1, zE0 ? 1 : 0, 0, new ca(this));
            return;
        }
        if (itemId != 2) {
            return;
        }
        boolean zI = km.j0.i(cVar);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.roomTodo.GroupTodoComponent", "handleTodoLongClickImp delete(%s) result:%s", cVar.field_todoid, Boolean.valueOf(zI));
        if (zI) {
            faVar.f187376a.j0(cVar);
            faVar.f187376a.f188182m.notifyItemRemoved(this.f187259e);
            faVar.f187376a.l0();
        }
        String strV2 = faVar.f187376a.f186947d.v();
        boolean zE02 = cVar.E0();
        km.k0.b(strV2, zE02 ? 1 : 0, 2, 2, cVar.field_todoid, cVar.field_username);
    }
}
