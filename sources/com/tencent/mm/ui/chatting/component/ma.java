package com.tencent.mm.ui.chatting.component;

import android.view.View;
import java.util.ArrayList;
import wq4.gh5;

/* loaded from: classes7.dex */
public class ma implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ja f187779d;

    /* renamed from: e */
    public final /* synthetic */ pa f187780e;

    public ma(pa paVar, ja jaVar) {
        this.f187780e = paVar;
        this.f187779d = jaVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/component/GroupTodoComponent$ToDoAdapter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ha haVar = this.f187780e.f187925f;
        if (haVar != null) {
            int adapterPosition = this.f187779d.getAdapterPosition();
            fa faVar = (fa) haVar;
            faVar.getClass();
            Object tag = view.getTag();
            if (tag instanceof rm.c) {
                rm.c cVar = (rm.c) tag;
                boolean zI = km.j0.i(cVar);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.roomTodo.GroupTodoComponent", "onFinish finish(%s %s)", cVar.field_todoid, Boolean.valueOf(zI));
                u9 u9Var = faVar.f187376a;
                if (zI) {
                    jm.k kVarSa = ((nm.j) bv4.n0.c(nm.j.class)).sa();
                    String strV = u9Var.f186947d.v();
                    String str = cVar.field_creator;
                    String str2 = cVar.field_todoid;
                    gh5 gh5VarB = km.j0.b(cVar);
                    kVarSa.getClass();
                    rg0.j1.d().g(new km.b0(strV, str, str2, gh5VarB));
                    u9Var.j0(cVar);
                    u9Var.f188182m.notifyItemRemoved(adapterPosition);
                    u9Var.l0();
                }
                km.k0.b(u9Var.f186947d.v(), cVar.E0() ? 1 : 0, 1, 2, cVar.field_todoid, cVar.field_username);
            } else {
                Object[] objArr = new Object[1];
                objArr[0] = tag == null ? "null" : tag.getClass().getSimpleName();
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.roomTodo.GroupTodoComponent", "onFinish %s", objArr);
            }
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/component/GroupTodoComponent$ToDoAdapter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
