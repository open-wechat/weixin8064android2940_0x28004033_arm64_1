package com.tencent.mm.ui.chatting.gallery;

import android.view.View;

/* loaded from: classes3.dex */
public abstract class e {

    /* renamed from: d */
    public n0 f188867d;

    public e(n0 n0Var) {
        this.f188867d = n0Var;
    }

    public boolean h(ga gaVar, com.tencent.mm.storage.i8 i8Var, int i16) {
        return i(gaVar, i8Var, i16, true);
    }

    public boolean i(ga gaVar, com.tencent.mm.storage.i8 i8Var, int i16, boolean z16) {
        return false;
    }

    public ga j(int i16) {
        View viewE;
        n0 n0Var = this.f188867d;
        if (n0Var == null || (viewE = n0Var.e(i16)) == null) {
            return null;
        }
        return (ga) viewE.getTag();
    }

    public void k(int i16) {
        View viewE;
        n0 n0Var = this.f188867d;
        if (n0Var == null || (viewE = n0Var.e(i16)) == null || viewE.getTag() == null) {
            return;
        }
        h((ga) viewE.getTag(), this.f188867d.y(i16), i16);
    }
}
