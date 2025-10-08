package com.tencent.mm.ui.chatting;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public class qb implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f190069d;

    public qb(List list) {
        this.f190069d = list;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        Iterator it = this.f190069d.iterator();
        while (it.hasNext()) {
            g4Var.add((String) it.next());
        }
    }
}
