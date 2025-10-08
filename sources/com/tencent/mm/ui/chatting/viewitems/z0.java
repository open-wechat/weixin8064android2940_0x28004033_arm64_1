package com.tencent.mm.ui.chatting.viewitems;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class z0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f193158d;

    public z0(h1 h1Var) {
        this.f193158d = h1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        h1 h1Var = this.f193158d;
        if (h1Var.C == null) {
            h1Var.C = tw4.e1.O(h1Var.f191175t.g(), h1Var.f191175t.g().getString(R.string.f46545yv), 3, h1Var.f191175t.g().getString(R.string.f48468hd1), true, false, new y0(this));
        }
        h1Var.C.show();
    }
}
