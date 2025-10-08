package com.tencent.mm.plugin.account.ui;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class ri implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ List f69808d;

    public ri(WelcomeActivity welcomeActivity, List list) {
        this.f69808d = list;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        if (g4Var.z()) {
            Iterator it = this.f69808d.iterator();
            while (it.hasNext()) {
                g4Var.v((tw4.h4) it.next());
            }
        }
    }
}
