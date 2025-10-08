package com.tencent.mm.plugin.component.editor;

import android.app.ProgressDialog;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.sdk.platformtools.x8;
import vz1.d2;

/* loaded from: classes13.dex */
public class f1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f91135d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f91136e;

    public f1(h1 h1Var, c cVar) {
        this.f91136e = h1Var;
        this.f91135d = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        c cVar = this.f91135d;
        boolean z16 = cVar.f91121j;
        h1 h1Var = this.f91136e;
        if (!z16) {
            if (cVar.f91123l >= 0) {
                c2 adapter = h1Var.f91145a.f91076e.getAdapter();
                int i16 = cVar.f91123l;
                ((np1.b) h1Var.f91145a.f91076e.getAdapter()).getClass();
                adapter.notifyItemChanged(i16 + 0);
                return;
            }
            return;
        }
        h1Var.f91145a.I.remove(cVar.f91113b);
        EditorUI editorUI = h1Var.f91145a;
        if (editorUI.I.isEmpty()) {
            editorUI.G.field_edittime = x8.i1();
            editorUI.G.field_updateTime = System.currentTimeMillis();
            d2 d2Var = editorUI.G;
            d2Var.field_favProto.f(d2Var.field_edittime);
            String strO0 = d2.O0(editorUI.G);
            String strConcat = "";
            boolean z17 = true;
            for (int i17 = 0; i17 < vp1.d.q().B(); i17++) {
                if (i17 != 0 && !strConcat.endsWith("\n")) {
                    strConcat = strConcat.concat("\n");
                }
                qp1.a aVarL = vp1.d.q().l(i17);
                strConcat = strConcat + t1.k(t1.b(editorUI, aVarL));
                if (aVarL.b() != 1) {
                    z17 = false;
                }
            }
            editorUI.T6(strConcat, strO0, z17);
            ProgressDialog progressDialog = editorUI.f91094z;
            if (progressDialog != null) {
                progressDialog.dismiss();
                editorUI.f91094z = null;
            }
        }
    }
}
