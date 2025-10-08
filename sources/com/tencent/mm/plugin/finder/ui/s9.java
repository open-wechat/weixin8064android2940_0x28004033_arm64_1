package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import android.widget.EditText;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class s9 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderModifyNameUI f122065d;

    public s9(FinderModifyNameUI finderModifyNameUI) {
        this.f122065d = finderModifyNameUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderModifyNameUI$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (xp2.d.f425846a.a("personalInfo")) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderModifyNameUI$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderModifyNameUI", "doClick create contact btn", null);
        FinderModifyNameUI finderModifyNameUI = this.f122065d;
        EditText editText = finderModifyNameUI.f120967r;
        if (editText == null) {
            kotlin.jvm.internal.o.o("edit");
            throw null;
        }
        String string = wk5.n0.q0(editText.getText().toString()).toString();
        b32.s1 s1Var = finderModifyNameUI.D;
        if (kotlin.jvm.internal.o.b(string, s1Var != null ? s1Var.G0() : null)) {
            finderModifyNameUI.finish();
        } else {
            int i16 = finderModifyNameUI.E;
            if (i16 == 1) {
                String strR = wk5.i0.r(finderModifyNameUI.B, finderModifyNameUI.C, string, true);
                com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(finderModifyNameUI);
                r1Var.g(strR);
                r1Var.a(true);
                r1Var.n(finderModifyNameUI.getString(R.string.cq4));
                r1Var.j(finderModifyNameUI.getString(R.string.cq5));
                r1Var.l(new r9(finderModifyNameUI, string));
                r1Var.o();
            } else if (i16 == 2) {
                FinderModifyNameUI.T6(finderModifyNameUI, string);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderModifyNameUI$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
