package com.tencent.mm.ui.tools;

import android.view.MenuItem;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes10.dex */
public class g5 implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ h5 f197136d;

    public g5(h5 h5Var) {
        this.f197136d = h5Var;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        g4Var.clear();
        Iterator it = ((ArrayList) this.f197136d.f197150e.f197259m.f367632d).iterator();
        while (it.hasNext()) {
            g4Var.v((MenuItem) it.next());
        }
    }
}
