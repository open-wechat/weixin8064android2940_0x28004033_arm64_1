package com.tencent.mm.plugin.appbrand.widget.input.autofill;

import android.database.DataSetObserver;
import android.widget.EditText;
import android.widget.ListAdapter;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.widget.input.d4;
import com.tencent.mm.plugin.appbrand.widget.input.s4;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public abstract class r {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(p5 p5Var, EditText editText, ge1.a aVar) {
        s4 s4Var = (s4) editText;
        if (s4Var.f()) {
            p pVar = new p(new WeakReference(editText), new WeakReference(p5Var));
            k autoFillController = ((d4) s4Var).getAutoFillController();
            ArrayList arrayList = aVar.f237689b;
            autoFillController.getClass();
            c cVar = new c(autoFillController.f86073a.getContext(), arrayList);
            autoFillController.f86079g = cVar;
            cVar.f86059f = autoFillController.f86077e;
            s sVar = autoFillController.f86074b;
            DataSetObserver dataSetObserver = sVar.f86036l;
            if (dataSetObserver == null) {
                sVar.f86036l = new x(sVar, null);
            } else {
                ListAdapter listAdapter = sVar.f86027c;
                if (listAdapter != null) {
                    listAdapter.unregisterDataSetObserver(dataSetObserver);
                }
            }
            sVar.f86027c = cVar;
            cVar.registerDataSetObserver(sVar.f86036l);
            v vVar = sVar.f86028d;
            if (vVar != null) {
                vVar.setAdapter(sVar.f86027c);
            }
            autoFillController.f86077e.f86072a = pVar;
            autoFillController.f86078f = "screen".equalsIgnoreCase(aVar.f237688a) ? b0.SCREEN : b0.VIEW;
            autoFillController.c();
        }
    }
}
