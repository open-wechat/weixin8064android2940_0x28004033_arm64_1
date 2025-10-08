package com.tencent.mm.ui.chatting.component;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class oa implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ ja f187891d;

    /* renamed from: e */
    public final /* synthetic */ pa f187892e;

    public oa(pa paVar, ja jaVar) {
        this.f187892e = paVar;
        this.f187891d = jaVar;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/component/GroupTodoComponent$ToDoAdapter$4", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        ha haVar = this.f187892e.f187925f;
        if (haVar == null) {
            ie0.a.i(false, this, "com/tencent/mm/ui/chatting/component/GroupTodoComponent$ToDoAdapter$4", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
            return false;
        }
        int adapterPosition = this.f187891d.getAdapterPosition();
        fa faVar = (fa) haVar;
        faVar.getClass();
        Object tag = view.getTag();
        if (tag instanceof rm.c) {
            rm.c cVar = (rm.c) tag;
            u9 u9Var = faVar.f187376a;
            o55.r rVar = new o55.r(u9Var.f186947d.g(), view);
            rVar.B = true;
            rVar.N = true;
            rVar.P = true;
            rVar.f316747u = new ba(faVar);
            rVar.f316750x = new da(faVar, cVar, adapterPosition);
            int[] iArr = new int[2];
            view.getLocationInWindow(iArr);
            int iL = iArr[0];
            int i16 = iArr[1] - 32;
            if (iL <= 0) {
                iL = 16;
            }
            if (i16 < 0) {
                i16 = 16;
            }
            if (iL > r55.u.l(u9Var.f186947d.g())) {
                iL = r55.u.l(u9Var.f186947d.g()) - 16;
            }
            rVar.L = new ea(faVar, view);
            rVar.f316746t = view;
            rVar.n(iL, i16);
            view.setBackgroundResource(R.drawable.mw);
            km.k0.b(u9Var.f186947d.v(), cVar.E0() ? 1 : 0, 4, 2, cVar.field_todoid, cVar.field_username);
        }
        ie0.a.i(true, this, "com/tencent/mm/ui/chatting/component/GroupTodoComponent$ToDoAdapter$4", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
