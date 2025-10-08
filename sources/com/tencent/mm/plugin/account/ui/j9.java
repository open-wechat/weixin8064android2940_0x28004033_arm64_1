package com.tencent.mm.plugin.account.ui;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public class j9 implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ List f69634d;

    public j9(o9 o9Var, List list) {
        this.f69634d = list;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        if (g4Var.size() == 0) {
            Iterator it = this.f69634d.iterator();
            while (it.hasNext()) {
                g4Var.v((tw4.h4) it.next());
            }
        }
    }
}
