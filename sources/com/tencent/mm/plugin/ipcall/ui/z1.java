package com.tencent.mm.plugin.ipcall.ui;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.n8;
import wq4.js6;

/* loaded from: classes10.dex */
public class z1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f2 f134618d;

    public z1(f2 f2Var) {
        this.f134618d = f2Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ipcall/ui/IPCallFeedbackDialog$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        f2 f2Var = this.f134618d;
        int i16 = f2Var.f134345v;
        LinkedList linkedList = new LinkedList();
        if (i16 != 3) {
            String strTrim = f2Var.A.getText().toString().trim();
            if (!x8.K0(strTrim)) {
                js6 js6Var = new js6();
                js6Var.f402678d = 0;
                js6Var.f402679e = strTrim;
                linkedList.add(js6Var);
            }
            ArrayList arrayList2 = f2Var.F;
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    e2 e2Var = (e2) it.next();
                    if (e2Var.f134317c) {
                        js6 js6Var2 = new js6();
                        try {
                            js6Var2.f402678d = x8.O(e2Var.f134315a, 0);
                            linkedList.add(js6Var2);
                        } catch (NumberFormatException unused) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.IPCallFeedbackDialog", "getFeedbackList error, id = " + e2Var.f134315a, null);
                        }
                    }
                }
            }
        }
        n8.e().g(new yy2.m(f2Var.f134331e, i16, linkedList));
        if (f2Var.f134345v == 3) {
            f2Var.g(2);
        } else {
            f2Var.hide();
            f2Var.G.postDelayed(new d2(f2Var), 2000L);
            com.tencent.mm.ui.widget.snackbar.j.b(f2Var.f134334h.getString(R.string.g5_), null, f2Var.f134333g, null, null);
            int i17 = f2Var.f134345v;
            zy2.c.a(1, -1, i17, f2Var.e(i17), 0, -1, -1, f2Var.f134331e, f2Var.f134332f);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/ipcall/ui/IPCallFeedbackDialog$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
