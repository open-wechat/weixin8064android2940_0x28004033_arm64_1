package com.tencent.mm.ui.tools;

import android.view.MenuItem;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes10.dex */
public class k5 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m5 f197206d;

    public k5(m5 m5Var) {
        this.f197206d = m5Var;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        g4Var.clear();
        Iterator it = ((ArrayList) this.f197206d.f197259m.f367632d).iterator();
        while (it.hasNext()) {
            g4Var.v((MenuItem) it.next());
        }
    }
}
