package com.tencent.mm.ui.widget.picker;

import android.view.View;
import java.util.ArrayList;
import tw4.h4;
import tw4.t4;

/* loaded from: classes10.dex */
public class k0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ int f198880d;

    /* renamed from: e */
    public final /* synthetic */ h4 f198881e;

    /* renamed from: f */
    public final /* synthetic */ m0 f198882f;

    public k0(m0 m0Var, int i16, h4 h4Var) {
        this.f198882f = m0Var;
        this.f198880d = i16;
        this.f198881e = h4Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/picker/MultiPicker$ListViewAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m0 m0Var = this.f198882f;
        o0 o0Var = m0Var.f198892g;
        t4 t4Var = o0Var.f198912k;
        int i16 = this.f198880d;
        if (t4Var != null) {
            t4Var.onMMMenuItemSelected(o0Var.f198913l.getItem(i16), i16);
        }
        if (this.f198881e.f367662r) {
            ie0.a.h(this, "com/tencent/mm/ui/widget/picker/MultiPicker$ListViewAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (((Boolean) m0Var.f198890e.get(Integer.valueOf(i16))).booleanValue()) {
            m0Var.f198890e.put(Integer.valueOf(i16), Boolean.FALSE);
        } else {
            m0Var.f198890e.put(Integer.valueOf(i16), Boolean.TRUE);
        }
        m0Var.f198890e = m0Var.f198890e;
        m0Var.notifyDataSetChanged();
        ie0.a.h(this, "com/tencent/mm/ui/widget/picker/MultiPicker$ListViewAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
