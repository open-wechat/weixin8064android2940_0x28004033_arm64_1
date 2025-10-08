package com.tencent.mm.plugin.finder.storage;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.wc4;

/* loaded from: classes4.dex */
public final class y40 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f120688d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b50 f120689e;

    public y40(List list, b50 b50Var) {
        this.f120688d = list;
        this.f120689e = b50Var;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        LinkedList linkedList;
        rg0.j1.n().f345592b.s(3990, this);
        if (n1Var instanceof dv0.j0) {
            b50 b50Var = this.f120689e;
            if (i16 != 0 || i17 != 0) {
                Iterator it = this.f120688d.iterator();
                while (it.hasNext()) {
                    b50Var.p((String) it.next(), false);
                }
                return;
            }
            wq4.ff ffVarK = ((dv0.j0) n1Var).K();
            if (ffVarK == null || (linkedList = ffVarK.f399017e) == null) {
                return;
            }
            Iterator it5 = linkedList.iterator();
            while (it5.hasNext()) {
                String UserName = ((wc4) it5.next()).f413288e.f412404d;
                kotlin.jvm.internal.o.f(UserName, "UserName");
                b50Var.p(UserName, true);
            }
        }
    }
}
