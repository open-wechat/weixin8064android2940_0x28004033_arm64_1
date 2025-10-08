package com.tencent.mm.plugin.recordvideo.ui.editor.music.component;

import android.view.View;
import android.widget.EditText;
import java.util.ArrayList;
import java.util.Collections;
import pp2.b5;
import wq4.cr0;
import wq4.dr0;

/* loaded from: classes12.dex */
public final class t0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ a1 f146977d;

    public t0(a1 a1Var) {
        this.f146977d = a1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicSearchInputComponent$initSearchInputViews$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a1 a1Var = this.f146977d;
        qj3.c.a(a1Var.f337608d, y.f147012f, null, 2, null);
        View view2 = a1Var.f146902n;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicSearchInputComponent$initSearchInputViews$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicSearchInputComponent$initSearchInputViews$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        EditText editText = a1Var.f146904p;
        if (editText != null) {
            editText.requestFocus();
        }
        if (a1Var.r()) {
            if (a1Var.I.isEmpty()) {
                a1Var.x();
                cr0 cr0Var = new cr0();
                com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
                lVar.f66577d = 11830;
                lVar.f66576c = "/cgi-bin/mmfinderwefaastransfer/finderbgmgetmusiccategory";
                lVar.f66574a = cr0Var;
                lVar.f66575b = new dr0();
                com.tencent.mm.modelbase.o oVarA = lVar.a();
                com.tencent.mm.modelbase.i iVarAa = ((q42.e) ((b5) bv4.n0.c(b5.class))).aa();
                iVarAa.k(oVarA);
                iVarAa.j().m(a1Var.G).s(new y0(a1Var));
            } else {
                a1Var.t();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicSearchInputComponent$initSearchInputViews$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
