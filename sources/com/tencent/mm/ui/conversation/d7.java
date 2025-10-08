package com.tencent.mm.ui.conversation;

import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes7.dex */
public class d7 implements com.tencent.mm.ui.e3 {

    /* renamed from: a */
    public final /* synthetic */ MainUI f194742a;

    public d7(MainUI mainUI) {
        this.f194742a = mainUI;
    }

    @Override // com.tencent.mm.ui.e3
    public void a(Object obj) {
        com.tencent.mm.plugin.report.service.f0.a(12);
    }

    @Override // com.tencent.mm.ui.e3
    public void b(Object obj) {
        HashSet hashSet;
        MainUI mainUI = this.f194742a;
        r3 r3Var = mainUI.f194440v;
        if (r3Var != null && r3Var.f195175y != null && (hashSet = r3Var.M) != null && !hashSet.isEmpty()) {
            if (r3Var.N) {
                r3Var.f195175y.clear();
                r3Var.N = false;
                hashSet.clear();
            } else {
                hashSet.size();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    r3Var.f195175y.remove(it.next());
                }
                hashSet.clear();
            }
        }
        ConversationListView conversationListView = mainUI.f194433o;
        if (conversationListView == null) {
            return;
        }
        conversationListView.post(new c7(this));
    }
}
