package com.tencent.mm.plugin.account.ui;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public class d0 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f69466d;

    public d0(BaseLoginVoiceUI baseLoginVoiceUI, List list) {
        this.f69466d = list;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        if (g4Var.size() == 0) {
            Iterator it = this.f69466d.iterator();
            while (it.hasNext()) {
                g4Var.v((tw4.h4) it.next());
            }
        }
    }
}
