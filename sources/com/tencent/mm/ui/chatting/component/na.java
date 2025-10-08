package com.tencent.mm.ui.chatting.component;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class na implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ja f187838d;

    /* renamed from: e */
    public final /* synthetic */ pa f187839e;

    public na(pa paVar, ja jaVar) {
        this.f187839e = paVar;
        this.f187838d = jaVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        rn0.q qVarU;
        boolean zJ;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/component/GroupTodoComponent$ToDoAdapter$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ha haVar = this.f187839e.f187925f;
        if (haVar != null) {
            int adapterPosition = this.f187838d.getAdapterPosition();
            fa faVar = (fa) haVar;
            faVar.getClass();
            Object tag = view.getTag();
            if (tag instanceof rm.c) {
                rm.c cVar = (rm.c) tag;
                boolean zE0 = cVar.E0();
                u9 u9Var = faVar.f187376a;
                if (zE0) {
                    km.j0.d(u9Var.f186947d.g(), cVar.field_roomname, false);
                } else {
                    j11.w0 w0Var = new j11.w0();
                    w0Var.f275950a = cVar.field_username;
                    w0Var.f275960f = cVar.field_path;
                    w0Var.f275967k = com.tencent.mm.plugin.appbrand.jsapi.d5.CTRL_INDEX;
                    String str = cVar.field_roomname;
                    w0Var.f275976t = str;
                    w0Var.f275977u = str;
                    ((nm.j) bv4.n0.c(nm.j.class)).aa(w0Var, cVar);
                    com.tencent.mm.storage.i8 i8VarH2 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().H2(cVar.field_roomname, cVar.D0());
                    String strJ = i8VarH2.j();
                    w0Var.Q = (strJ == null || (qVarU = rn0.q.u(nt0.g9.l(true, strJ, i8VarH2.J0()))) == null) ? 0 : qVarU.f347474r2;
                    ((com.tencent.mm.plugin.appbrand.launching.oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ia(u9Var.f186947d.g(), w0Var);
                }
                rm.c cVarG0 = ((nm.j) bv4.n0.c(nm.j.class)).fa().G0(cVar.field_roomname, cVar.field_todoid);
                boolean zE = km.j0.e(cVarG0);
                if (cVarG0 != null) {
                    zJ = km.j0.j(cVarG0);
                    if (zJ) {
                        com.tencent.mm.sdk.platformtools.x3.i(new aa(faVar, cVarG0, adapterPosition), 300L);
                    }
                } else {
                    zJ = false;
                }
                km.k0.a(u9Var.f186947d.v(), cVar.E0() ? 1 : 0, 1, cVar.field_todoid, cVar.field_username);
                Object[] objArr = new Object[3];
                objArr[0] = cVarG0 != null ? cVarG0.field_todoid : "null";
                objArr[1] = Boolean.valueOf(zJ);
                objArr[2] = Boolean.valueOf(zE);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.roomTodo.GroupTodoComponent", "click update to finish(%s %s %s)", objArr);
            } else {
                Object[] objArr2 = new Object[1];
                objArr2[0] = tag != null ? tag.getClass().getSimpleName() : "null";
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.roomTodo.GroupTodoComponent", "onClick %s", objArr2);
            }
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/component/GroupTodoComponent$ToDoAdapter$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
