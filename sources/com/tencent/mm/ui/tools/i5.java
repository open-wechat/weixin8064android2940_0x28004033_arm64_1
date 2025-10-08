package com.tencent.mm.ui.tools;

import android.view.MenuItem;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes10.dex */
public class i5 implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ j5 f197166d;

    public i5(j5 j5Var) {
        this.f197166d = j5Var;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        g4Var.clear();
        Iterator it = ((ArrayList) this.f197166d.f197178e.f197259m.f367632d).iterator();
        while (it.hasNext()) {
            g4Var.v((MenuItem) it.next());
        }
    }
}
