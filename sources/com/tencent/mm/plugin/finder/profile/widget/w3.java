package com.tencent.mm.plugin.finder.profile.widget;

import java.util.ArrayList;
import java.util.Iterator;
import wq4.rv1;

/* loaded from: classes3.dex */
public final class w3 implements k75.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b4 f117936a;

    public w3(b4 b4Var) {
        this.f117936a = b4Var;
    }

    @Override // k75.c
    public void a(boolean z16) {
        rv1 rv1Var;
        b4 b4Var = this.f117936a;
        v2 v2Var = (v2) ph5.n0.X(b4Var.f117641n);
        int integer = (v2Var == null || (rv1Var = v2Var.f117910a) == null) ? 0 : rv1Var.getInteger(0);
        Iterator it = ((ArrayList) b4Var.f117641n).iterator();
        int iMin = integer;
        while (it.hasNext()) {
            iMin = Math.min(((v2) it.next()).f117910a.getInteger(0), iMin);
        }
        b4 b4Var2 = this.f117936a;
        b4.d(b4Var2, true, null, b4Var2.f117628a, iMin, 2, null);
    }

    @Override // k75.c
    public boolean onLoadMore() {
        rv1 rv1Var;
        b4 b4Var = this.f117936a;
        v2 v2Var = (v2) ph5.n0.X(b4Var.f117641n);
        int integer = (v2Var == null || (rv1Var = v2Var.f117910a) == null) ? 0 : rv1Var.getInteger(0);
        Iterator it = ((ArrayList) b4Var.f117641n).iterator();
        int iMax = integer;
        while (it.hasNext()) {
            iMax = Math.max(((v2) it.next()).f117910a.getInteger(0), iMax);
        }
        b4 b4Var2 = this.f117936a;
        b4.d(b4Var2, false, null, b4Var2.f117628a, iMax, 2, null);
        return true;
    }
}
