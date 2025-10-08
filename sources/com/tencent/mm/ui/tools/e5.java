package com.tencent.mm.ui.tools;

import android.view.MenuItem;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes10.dex */
public class e5 implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ f5 f197103d;

    public e5(f5 f5Var) {
        this.f197103d = f5Var;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        g4Var.clear();
        Iterator it = ((ArrayList) this.f197103d.f197118e.f197259m.f367632d).iterator();
        while (it.hasNext()) {
            g4Var.v((MenuItem) it.next());
        }
    }
}
