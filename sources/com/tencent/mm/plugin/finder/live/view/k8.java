package com.tencent.mm.plugin.finder.live.view;

import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.LinkedList;
import wq4.rv1;

/* loaded from: classes.dex */
public final class k8 implements k75.c {

    /* renamed from: a */
    public final /* synthetic */ m8 f110073a;

    public k8(m8 m8Var) {
        this.f110073a = m8Var;
    }

    @Override // k75.c
    public void a(boolean z16) {
    }

    @Override // k75.c
    public boolean onLoadMore() {
        String username;
        LinkedList linkedList;
        rv1 rv1Var;
        m8 m8Var = this.f110073a;
        FinderContact finderContact = m8Var.f110126J;
        if (finderContact == null || (username = finderContact.getUsername()) == null) {
            username = "";
        }
        od2.p6 p6Var = this.f110073a.Q;
        m8.Q(m8Var, false, null, username, (p6Var == null || (linkedList = p6Var.f318465f) == null || (rv1Var = (rv1) ph5.n0.i0(linkedList)) == null) ? 0 : rv1Var.getInteger(0), 2, null);
        return true;
    }
}
